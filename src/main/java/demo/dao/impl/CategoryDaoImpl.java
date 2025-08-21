package demo.dao.impl;

import demo.dao.CategoryDao;
import demo.dao.DishDao;
import demo.dto.CategoryDishFilter;
import demo.exception.NotFoundException;
import demo.exception.NotFoundExceptionCategory;
import demo.model.Category;
import demo.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CategoryDaoImpl implements CategoryDao {

    private final DishDao dishDao;

    private List<Category> categoryList = new ArrayList<>();
    private List<Dish> burgerList = new ArrayList<>();
    private List<Dish> saladList = new ArrayList<>();
    private List<Category> keywordList = new ArrayList<>();

    private int idCatgegory = 1;


    public CategoryDaoImpl(DishDao dishDao) {
        this.dishDao = dishDao;

        Dish beefBurger = new Dish(1, "Beef Burger", "Бургер с говядиной", 750, 1);
        Dish chickenBurger = new Dish(2, "Chicken Burger", "Бургер с курицей", 650, 1);
        burgerList.add(beefBurger);
        burgerList.add(chickenBurger);

        Dish greekSalad = new Dish(3, "Greek Salad", "Греческий салат", 300, 2);
        Dish caesarSalad = new Dish(4, "Caesar Salad", "Салат Цезарь", 400, 2);
        saladList.add(greekSalad);
        saladList.add(caesarSalad);

        create(new Category(0, "Burger", burgerList));
        create(new Category(0, "Salad", saladList));

        Category validateBurger = new Category(1,"Burger");
        Category validateSalad = new Category(2, "Salad");

        keywordList.add(validateBurger);
        keywordList.add(validateSalad);
    }

    @Override
    public List<Category> findKeywords() {
        return keywordList;
    }

    @Override
    public Optional <CategoryDishFilter> findKeywordsById(int categoryId) {
        return categoryList.stream()
                .filter(category -> category.getId() == categoryId)
                .findFirst()
                .map(category -> {
                    CategoryDishFilter categoryDishFilter = new CategoryDishFilter();
                    categoryDishFilter.setCategoryName(category.getName());
                    categoryDishFilter.setDishName(category.getName());
                    return categoryDishFilter;
                });
    }

    @Override
    public List<Category> findAll() {
        if (categoryList != null && categoryList.isEmpty()) {
            throw new IllegalStateException("Список категорий пуст!");
        }
        return categoryList;
    }

    @Override
    public Optional<Category> findById(int id) {
        if (categoryList != null && categoryList.isEmpty()) {
            throw new NotFoundException();
        }
        return categoryList.stream()
                .filter(category -> category.getId() == id)
                .findFirst();
    }

    @Override
    public Category create(Category category) {
        category.setId(idCatgegory++);
        categoryList.add(category);
        return category;
    }


    @Override
    public Category update(Category category) {
        int categoryId = category.getId();
        List<Dish> currentCategoryDishList = new ArrayList<>();
        categoryList.stream()
                .filter(currentCategory -> currentCategory.getId() == categoryId)
                .forEach(currentCategory -> {
                            currentCategory.setName(category.getName());
                            List<Dish> dishList = category.getDishList();
                            currentCategoryDishList.addAll(dishList);
                            currentCategory.setDishList(currentCategoryDishList);
                });
        return category;
    }

    @Override
    public boolean deleteById(int id) {
       return categoryList.stream()
                .filter(category -> category.getId() == id)
                .findFirst()
                .map(category -> {
                    dishDao.deleteByCategoryId(id);
                    return categoryList.remove(category);
                })
               .orElse(false);
    }

    @Override
    public Category addDishCategory(int categoryId) {
       return categoryList.stream()
                .filter(currentCategory -> currentCategory.getId() == categoryId)
                .findFirst()
                .map(category -> {
                    List<Dish> categoryDishList = category.getDishList();
                    List<Dish> categoryIdDishList = dishDao.findByCategoryId(categoryId);
                    categoryDishList.addAll(categoryIdDishList);
                    return category;
                })
                .orElseThrow(() -> new NotFoundException());
    }
}
