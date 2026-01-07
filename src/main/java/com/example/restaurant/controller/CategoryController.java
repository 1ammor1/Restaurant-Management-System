package com.example.restaurant.controller;

import com.example.restaurant.dto.CategoryDto;
import com.example.restaurant.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/all")
    public ResponseEntity<List<CategoryDto>> getCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @GetMapping("/one/{id}")
    public ResponseEntity<CategoryDto> getCategory(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.save(categoryDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@Valid @PathVariable Long id, @RequestBody CategoryDto categoryDto) {
        categoryDto.setId(id);
        return ResponseEntity.ok(categoryService.update(categoryDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/bulk-save")
    public ResponseEntity<List<CategoryDto>> addCategories(@RequestBody List<CategoryDto> categoryDtos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.bulkSave(categoryDtos));
    }

    @DeleteMapping("/bulk-delete")
    public ResponseEntity<Void> deleteCategories(@RequestBody List<CategoryDto> categoryDtos) {
        categoryService.bulkDelete(categoryDtos);
        return ResponseEntity.noContent().build();
    }


}
