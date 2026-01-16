package com.turing.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Validator;

import com.turing.common.Mapper;
import com.turing.controller.api.exception.BeanValidationException;
import com.turing.controller.api.exception.NotFoundException;
import com.turing.dto.BookDto;
import com.turing.model.Book;
import com.turing.repository.BookRepository;
import com.turing.repository.impl.BookRepositoryImpl;
import com.turing.repository.impl.BookRepositoryJDBCImpl;
import com.turing.service.BookService;

import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BookServiceImpl implements BookService{

	@Autowired
	BookRepositoryJDBCImpl bookRepo;
	
	@Autowired
	Mapper mapper;
	

	
	 
	@Override
	public List<BookDto> getAllBook() {
		
		List<Book> books = this.bookRepo.getAllBook();
		
//		List<BookDto> bookDtos = new ArrayList<>();
//		for(Book book : books) {
//			BookDto bookDto = new BookDto(book.getTitle(), book.getAuthor(), book.getDescription());
//			bookDtos.add(bookDto);
//		}
//		return bookDtos;
		
		return mapper.mapList(books, BookDto.class);
	}

	@Override
	public void saveBook(BookDto dto) {
		Book book = mapper.map(dto, Book.class);
		this.bookRepo.saveBook(book);
		
	}

	@Override
	public BookDto getBookById(Long id) throws NotFoundException {
		
		Optional <Book> book = bookRepo.getBookById(id);
		
		if(book.isPresent()) {
			return mapper.map(book.get(), BookDto.class);
			
		}
		else {
			throw new NotFoundException("Book id " + id + " is not found");	
		}
	}

	@Override
	public void bookUpdate(BookDto dto) throws NotFoundException {
		Book book = mapper.map(dto, Book.class);
	
		Optional <Book> bookResult = bookRepo.getBookById(book.getId());
		
		if(bookResult.isPresent()) {		
			this.bookRepo.bookUpdate(book);
			
		}
		else {
			throw new NotFoundException("Book id " + dto.getId() + " is not found");	
		}
		
		
	}

	@Override
	public void bookDel(Long id)  throws NotFoundException {
		Optional <Book> book = bookRepo.getBookById(id);
		
		if(book.isPresent()) {		
			bookRepo.bookDel(id);
			
		}
		else {
			throw new NotFoundException("Book id " + id + " is not found");	
		}
		
	}

}
