package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo repo;

    @Override
    public BookCategory save(BookCategory bookCategory) {
        return repo.save(bookCategory);
    }

    @Override
    public List<BookCategory> findAll() {
        return repo.findAll();
    }

    @Override
    public BookCategory findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public BookCategory update(Long id, BookCategory bookCategory) {
        bookCategory.setCategoryId(id);
        return repo.save(bookCategory);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<BookCategory> findAllPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
