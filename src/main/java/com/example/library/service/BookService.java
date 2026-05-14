package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Objects;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    public long countAll() {
        return bookRepository.count();
    }

    public Book getById(Long id) {
        Objects.requireNonNull(id, "id 不能为 null");
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
    }

    public Book create(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException("ISBN 已存在");
        }
        if (book.getStatus() == null) {
            book.setStatus(0);
        }
        return bookRepository.save(book);
    }

    public Book update(Long id, Book book) {
        Book existing = getById(id);
        if (bookRepository.existsByIsbnAndIdNot(book.getIsbn(), id)) {
            throw new IllegalArgumentException("ISBN 已存在");
        }
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        if (book.getStatus() != null) {
            existing.setStatus(book.getStatus());
        }
        return bookRepository.save(existing);
    }

    public void delete(Long id) {
        Book existing = getById(id);
        // 关键业务逻辑：借出状态的图书禁止删除
        if (Objects.equals(existing.getStatus(), 1)) {
            throw new IllegalStateException("借出状态的图书不能删除");
        }
        bookRepository.delete(existing);
    }
}
