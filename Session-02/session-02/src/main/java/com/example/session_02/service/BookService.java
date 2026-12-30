package com.example.session_02.service;

import com.example.session_02.dto.BookRequest;
import com.example.session_02.model.Author;
import com.example.session_02.model.Book;
import com.example.session_02.repository.AuthorRepository;
import com.example.session_02.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService {

  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;

  public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
    this.bookRepository = bookRepository;
    this.authorRepository = authorRepository;
  }

  public Book createBook(BookRequest request) {
    Author author = authorRepository.findById(request.getAuthorId()).orElse(null);
    if (author == null) {
      throw new IllegalArgumentException("Tác giả không tồn tại");
    }

    Book book = new Book();
    book.setTitle(request.getTitle());
    book.setPrice(request.getPrice());
    book.setAuthor(author);

    return bookRepository.save(book);
  }

  public List<Book> getAllBooks() {
    return bookRepository.findAll();
  }

  public Book getBookById(Long id) {
    return bookRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sách có ID = " + id));
  }

  public Book updateBook(Long id, BookRequest request) {
    Book existingBook = bookRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sách có ID = " + id));

    if (request.getAuthorId() != null) {
      Author author = authorRepository.findById(request.getAuthorId())
          .orElseThrow(() -> new IllegalArgumentException("Tác giả không tồn tại"));
      existingBook.setAuthor(author);
    }

    existingBook.setTitle(request.getTitle());
    existingBook.setPrice(request.getPrice());

    return bookRepository.save(existingBook);
  }

  public void deleteBook(Long id) {
    if (!bookRepository.existsById(id)) {
      throw new NoSuchElementException("Không tìm thấy sách có ID = " + id + " để xóa");
    }
    bookRepository.deleteById(id);
  }
}
