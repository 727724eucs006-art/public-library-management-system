package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;
import java.util.List;

public interface BookCategoryService {
    BookCategory save(BookCategory bookCategory);
    List<BookCategory> findAll();
    BookCategory findById(Long id);
    BookCategory update(Long id, BookCategory bookCategory);
    void delete(Long id);
    Page<BookCategory> findAllPaginated(int page, int size);
}
