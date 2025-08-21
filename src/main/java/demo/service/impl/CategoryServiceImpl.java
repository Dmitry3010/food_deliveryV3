package demo.service.impl;

import demo.dao.CategoryDao;
import demo.dto.CategoryDishFilter;
import demo.exception.*;
import demo.model.Category;
import demo.model.Dish;
import demo.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryDao categoryDao;

    public CategoryServiceImpl(CategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @Override
    public List<Category> getAll() {
        List<Category> categoryList = categoryDao.findAll();
        return categoryList;
    }

    @Override
    public CategoryDishFilter getKeywordsById(int categoryId) {
        return categoryDao.findKeywordsById(categoryId)
                .orElseThrow(() -> new NotFoundException());
    }

    @Override
    public Category getById(int id) {
        return categoryDao.findById(id)
                .orElseThrow(() -> new NotFoundExceptionCategory());
    }

    @Override
    public Category create(Category category) {
        String categoryName = category.getName().toLowerCase();
        List<Category> currentCategoryList = categoryDao.findAll();
        Optional<Category> validName = currentCategoryList.stream()
                .filter(currentCategory -> currentCategory.getName().equals(categoryName))
                .findFirst();
        if (validName.isPresent()){
            throw new NotFoundExceptionCategoryExists();
        }
        return categoryDao.create(category);
    }

    @Override
    public Category update(Category category) {
        int categoryId = category.getId();
        String categoryName = category.getName().toLowerCase();
        List<Dish> categoryDishList = category.getDishList();
        CategoryDishFilter filter = categoryDao.findKeywordsById(categoryId)
                .orElseThrow(() -> new NotFoundException());
        if (filter.getCategoryName().equals(categoryName)) {
            Optional<Dish> filterCategoryDishList = categoryDishList.stream()
                    .filter(categoryDish -> !categoryDish.getName().toLowerCase().contains(filter.getDishName()))
                    .findFirst();
            if (filterCategoryDishList.isPresent()){
                throw new NotFoundExceptionMismatch();
            }
        }
        return categoryDao.update(category);
    }

    @Override
    public boolean deleteById(int id) {
        Category deleteCategory = categoryDao.findById(id)
                .orElseThrow(() -> new NotFoundExceptionCategory());
        int deleteCategoryId = deleteCategory.getId();
        return categoryDao.deleteById(deleteCategoryId);
    }

    @Override
    public Category addDishCategory(int categoryId) {
        return categoryDao.addDishCategory(categoryId);
    }

    @Override
    public List<Category> getKeywords() {
        List<Category> keyList = categoryDao.findKeywords();
        return categoryDao.findKeywords();
    }
}
