package demo.controller;


import demo.dto.CategoryDto;
import demo.dto.DishDto;
import demo.model.Category;
import demo.model.Dish;
import demo.service.DishService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dish")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/all")
    public List<Dish> getAll() {
        return dishService.getAll();
    }

    @GetMapping("/{id}")
    public Dish getById(@PathVariable("id") int id) {
        return dishService.getById(id);
    }

    @PostMapping("/create")
    public ResponseEntity<Dish> create(@RequestBody Dish dish) {
        Dish dishCreate = dishService.create(dish);
        return new ResponseEntity<Dish>(dishCreate, HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public Dish update(@RequestBody Dish dish) {
        return dishService.update(dish);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NON_AUTHORITATIVE_INFORMATION)
    public boolean deleteById(@PathVariable("id") int id) {
        return dishService.deleteById(id);
    }

    @DeleteMapping("/delete/categoryId/{id}")
    @ResponseStatus(HttpStatus.NON_AUTHORITATIVE_INFORMATION)
    public void deleteByCategoryId(@PathVariable("id") int id) {
        dishService.deleteByCategoryId(id);
    }

    @GetMapping("/categoryId/{categoryId}")
    public List<Dish> getByCategoryId(@PathVariable("categoryId") int categoryId) {
        return dishService.getByCategoryId(categoryId);
    }
}
