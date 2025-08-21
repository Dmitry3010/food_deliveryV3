package demo.service.impl;

import demo.dao.DishDao;
import demo.dto.CategoryDishFilter;
import demo.exception.*;
import demo.model.Category;
import demo.model.Dish;
import demo.service.CategoryService;
import demo.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DishServiceImpl implements DishService {

    private final DishDao dishDao;
    private final CategoryService categoryService;

    public DishServiceImpl(DishDao dishDao, CategoryService categoryService) {
        this.dishDao = dishDao;
        this.categoryService = categoryService;
    }

    @Override
    public List<Dish> getAll() {
        return dishDao.findAll();
    }

    @Override
    public Dish getById(int id) {
            return dishDao.findById(id)
                    .orElseThrow(() -> new NotFoundExceptionDish());
    }

    @Override
    public Dish create(Dish dish) {
        String dishName = dish.getName().trim().toLowerCase();
        List<Dish> dishList = dishDao.findAll();
        Optional<Dish> dishOpt = dishList.stream()
                .filter(dishItem -> dishItem.getName().toLowerCase().equals(dishName))
                .findFirst();
        if (dishOpt.isPresent()){
            throw new NotFoundExceptionDishExists();
        }
        int idCategory = dish.getIdCategory();
        Category currentCategory = categoryService.getById(idCategory);
        CategoryDishFilter filter = categoryService.getKeywordsById(idCategory);
        if (!dishName.contains(filter.getDishName().toLowerCase())){
            throw new NotFoundExceptionDishMatchCategory();
        }
        Dish dishCreate = dishDao.create(dish);
        List<Dish> categoryDishList = currentCategory.getDishList();
        List<Dish> categoryIdDishList = dishDao.findByCategoryId(idCategory);
        categoryDishList.addAll(categoryIdDishList);
        return dishCreate;
    }

    @Override
    public Dish update(Dish dish) {
        int dishId = dish.getId();
        String name = dishDao.findById(dishId)
                .map(Dish::getName)
                .orElseThrow(() -> new NotFoundExceptionDish());
        String currentDishName = name.toLowerCase();
        int dishCategoryId = dish.getIdCategory();
        Category dishCategory = categoryService.getById(dishCategoryId);
        String dishCategoryName = dishCategory.getName().toLowerCase();
        CategoryDishFilter filter = categoryService.getKeywordsById(dishCategoryId);
        if (dishCategoryName.contains(filter.getCategoryName().toLowerCase())){
            Dish dishUpdate = dishDao.update(dish);
            return dishUpdate;
        }
        throw new NotFoundExceptionMismatch();
    }

    @Override
    public boolean deleteById(int id) {
        Dish dish = dishDao.findById(id)
                .orElseThrow(() -> new NotFoundExceptionDish());
        return dishDao.deleteById(dish.getId());
    }

    @Override
    public void deleteByCategoryId(int id) {
        Dish dish = dishDao.findById(id)
                .orElseThrow(() -> new NotFoundExceptionDish());
        dishDao.deleteByCategoryId(dish.getIdCategory());
    }

    @Override
    public List<Dish> getByCategoryId(int categoryId) {
        List<Dish> dishCategoryList = dishDao.findByCategoryId(categoryId);
        if (dishCategoryList != null && dishCategoryList.isEmpty()) {
            throw new NotFoundException();
        }
        return dishCategoryList;
    }
}
