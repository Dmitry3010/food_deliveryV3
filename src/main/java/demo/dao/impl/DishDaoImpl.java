package demo.dao.impl;

import demo.dao.DishDao;
import demo.model.Category;
import demo.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DishDaoImpl implements DishDao {

    private List<Dish> dishList = new ArrayList<>();

    private int dishId = 1;

    public DishDaoImpl() {
        create(new Dish(0, "Beef Burger", "Бургер с говядиной", 750, 1));
        create(new Dish(0, "Chicken Burger", "Бургер с курицей", 650, 1));
        create(new Dish(0, "Greek Salad", "Греческий салат", 300, 2));
        create(new Dish(0, "Caesar Salad", "Салат Цезарь", 400, 2));
    }

    @Override
    public List<Dish> findAll() {
        if (dishList != null && dishList.isEmpty()) {
            throw new IllegalStateException("Список блюд пуст!");
        }
        return dishList;
    }

    @Override
    public Optional<Dish> findById(int id) {
        return dishList.stream()
                .filter(dish -> dish.getId() == id)
                .findFirst();
    }

    @Override
    public Dish create(Dish dish) {
        dish.setId(dishId++);
        dishList.add(dish);
        return dish;
    }

    @Override
    public Dish update(Dish dish) {
        int dishId = dish.getId();
        int dishCategoryId = dish.getIdCategory();
        dishList.stream()
                .filter(dishItem -> dishItem.getId() == dishId)
                .forEach(dishItem -> {
                    dishItem.setIdCategory(dishCategoryId);
                    dishItem.setName(dish.getName());
                });
        return dish;
    }

    @Override
    public boolean deleteById(int id) {
        return dishList.removeIf(dish -> dish.getId() == id);
    }

    @Override
    public void deleteByCategoryId(int id) {
        dishList.removeIf(dish -> dish.getIdCategory() == id);
    }

    @Override
    public List<Dish> findByCategoryId(int categoryId) {
        return dishList.stream()
                .filter(dish -> dish.getIdCategory() == categoryId)
                .toList();
    }
}

