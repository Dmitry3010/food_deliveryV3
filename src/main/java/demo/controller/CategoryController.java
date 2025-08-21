package demo.controller;

import demo.dao.DishDao;
import demo.dto.CategoryDto;
import demo.dto.CategoryIdDto;
import demo.model.Category;
import demo.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/all")
    public List<Category> getAll(){
        List<Category> categoryList = categoryService.getAll();
        return categoryList;
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable("id") int id){
        return categoryService.getById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Category create(@RequestBody CategoryDto request){
        Category categoryCreate = new Category(request.getId(), request.getName());
        return categoryService.create(categoryCreate);
    }

    @PutMapping("/update")
    public Category update(@RequestBody Category category){
        return categoryService.update(category);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NON_AUTHORITATIVE_INFORMATION)
    public boolean deleteById(@PathVariable("id") int id){
        return categoryService.deleteById(id);
    }

    @PutMapping("/add")
    public Category addDishCategory(@RequestParam int categoryId) {
        return categoryService.addDishCategory(categoryId);
    }

    @GetMapping("/key")
    public List<Category> getkeywords() {
        return categoryService.getKeywords();
    }
}
