package com.turing.controller.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.turing.common.ApiUtil;
import com.turing.common.BookValidator;
import com.turing.controller.api.dto.ApiResponse;
import com.turing.controller.api.dto.SuccessCode;
import com.turing.controller.api.exception.BeanValidationException;
import com.turing.controller.api.exception.NotFoundException;
import com.turing.dto.BookDto;
import com.turing.service.BookService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController//if use with @RestController return types are auto convert to JSON
@RequestMapping("/api/books")
public class BookApiController {

	@Autowired
	BookService bookService;

	@Autowired
	ApiUtil util;
	
//	@Autowired
//	BookValidator validator;
//	
//	@InitBinder
//	private void initBinder(WebDataBinder binder) {
//		binder.setValidator(validator);
//	}
//	
	@GetMapping
	public ResponseEntity<ApiResponse<List<BookDto>>> getAllBook(){// store BookDto data with list when call /api/books @RestController return the data with JSON
		log.info("/api/books controller");
		List<BookDto> books = this.bookService.getAllBook();
		
		return util.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Book list ok", books);
	}

	@GetMapping(value = "/{bookId}")
	public ResponseEntity<ApiResponse<BookDto>> getBookById(@PathVariable Long bookId) throws NotFoundException{//ResponseEntity is used for HTTP custom status code
		log.info("Get Book By Id " + bookId);
		BookDto books = this.bookService.getBookById(bookId);
		return util.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Book get by id is ok", books);
	}
	
	
	@PostMapping
	public ResponseEntity<ApiResponse<BookDto>> saveBook(@Valid @RequestBody BookDto bookDto, BindingResult result) throws BeanValidationException{
		
		if(!result.hasErrors()) {
			this.bookService.saveBook(bookDto);
			log.info(" Book Create " + bookDto);
			return util.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Save book Success", bookDto);
		}
		else {
			log.info("Error in save ");
			throw new BeanValidationException(result.getAllErrors());
		}	
	}
	

	
	@PutMapping(value = "/{bookId}")
	public ResponseEntity<ApiResponse<BookDto>> updateBook(@PathVariable Long bookId,@Valid @RequestBody BookDto bookDto, BindingResult result) throws BeanValidationException,NotFoundException{
		
		if(!result.hasErrors()) {
			bookDto.setId(bookId);
			this.bookService.bookUpdate(bookDto);
			return util.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Update book Success", bookDto);
		}
		else {
			log.info("Error in update book ");
			throw new BeanValidationException(result.getAllErrors());
		}
		
	}
	

	@DeleteMapping(value = "/{bookId}")
	public  ResponseEntity<ApiResponse<BookDto>> DeleteBookById(@PathVariable Long bookId) throws NotFoundException{//ResponseEntity is used for HTTP custom status code
		log.info("Delete Book By Id " + bookId);
		this.bookService.bookDel(bookId);
		return util.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"deleteBookById sucess", null);
	}
}
