package com.turing.repository;

import java.util.List;
import java.util.Optional;

import com.turing.dto.BookDto;
import com.turing.model.Book;

public interface BookRepository {

	List<Book> getAllBook();
	void saveBook(Book book);
	Optional <Book> getBookById(Long id);
	void bookUpdate(Book book);
	void bookDel(Long id);
}
