package demo.service;

import demo.model.Category;
import demo.model.Dish;

import java.util.List;
import java.util.Optional;

public interface DishService {

    List<Dish> getAll();

    Dish create(Dish dish);

    Dish getById(int id);

    Dish update(Dish dish);

    boolean deleteById(int id);

    void deleteByCategoryId(int id);

    List<Dish> getByCategoryId(int categoryId);
}
