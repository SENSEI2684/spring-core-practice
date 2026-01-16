package com.turing.service;

import java.util.List;


import com.turing.controller.api.exception.NotFoundException;
import com.turing.dto.BookDto;

public interface BookService {

	List<BookDto> getAllBook();
	void saveBook(BookDto dto);
	BookDto getBookById(Long id) throws NotFoundException;
	void bookUpdate(BookDto dto) throws NotFoundException;
	void bookDel(Long id) throws NotFoundException;
}
