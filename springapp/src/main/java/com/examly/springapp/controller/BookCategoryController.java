package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<BookCategory> create(@RequestBody BookCategory bookCategory) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(bookCategory));
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAll() {
        List<BookCategory> list = service.findAll();
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        BookCategory category = service.findById(id);
        return category == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found") : ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> update(@PathVariable Long id, @RequestBody BookCategory bookCategory) {
        return ResponseEntity.ok(service.update(id, bookCategory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getAllPaginated(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.findAllPaginated(page, size));
    }
}
