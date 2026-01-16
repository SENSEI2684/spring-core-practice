package com.turing.controller;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.turing.common.BookValidator;
import com.turing.controller.api.exception.NotFoundException;
import com.turing.dto.BookDto;
import com.turing.service.BookService;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequestMapping("/books")
public class BookController {

	@Autowired
	BookService bookService;
	
	@Autowired
	BookValidator validator;
	
	@InitBinder
	private void initBinder(WebDataBinder binder) {
		binder.setValidator(validator);
	}
	
	
	
	
	@GetMapping
	String index(Model model) {	
		List<BookDto> books = bookService.getAllBook();
		model.addAttribute("books", books);
//		for(BookDto book : books) {
//			log.info("Title " + book.getTitle() );
//		}
		return "books/index";
	}
	
	@GetMapping("/new")
	String newbook(Model model) {
		BookDto book = new BookDto();
//		book.setAuthor("aung");
		model.addAttribute("book", book);
		return "books/new";
	}
	
//	@PostMapping("/new")
//	String saveNewBook(@ModelAttribute("book") @Valid BookDto book,BindingResult result)
//	{
//		if(result.hasErrors())
//		{
//			log.info("Validation Error");
//		}
//		else
//		{
//			log.info("Book save " + book);
//		}
//		
//		return "books/new";
//	}
	
	@PostMapping("/new")
	String saveNewBook(@ModelAttribute("book") @Validated BookDto book,BindingResult result)
	{
		if(result.hasErrors())
		{
			log.info("Validation Error");
		}
		else
		{
			log.info("Book save " + book);
			bookService.saveBook(book);
			return "redirect:/books";
		}
		
		return "books/new";
	}
	
	@GetMapping("/edit/{id}")
	String editpathVariable( @PathVariable("id") Long id,Model model) {
		
		try {
			BookDto book = this.bookService.getBookById(id);
			model.addAttribute("book", book);
			model.addAttribute("edit",true);
			log.info("Edit Book Controller for " + id);
			return "books/new";
		}
		catch(Exception e) {
			e.printStackTrace();
			return "redirect:books/index";
		}
		
	}
	@PostMapping("/edit")
	String updateBook( @ModelAttribute("book") @Validated BookDto book,BindingResult result,Model model) {
		
			try {
				if(result.hasErrors())
				{
					log.info("Validation Error");
				}
				else
				{
					log.info("Book Update OK " + book);
					bookService.bookUpdate(book);
					model.addAttribute("edit",true);// this code is for to know edit 
					return "books/new";
				}
			} catch (NotFoundException e) {
				e.printStackTrace();
			}
			return "redirect:/books/index";
		}
		
	
//	@GetMapping("/delete")
//	String requestParameter(Model model, @RequestParam("id") Long id) {
//		BookDto book = new BookDto();
//		model.addAttribute("book", book);
//		log.info("Delete Book Controller for " + id);
//		return  "books/new";	
//	}
	
	@GetMapping("/delete/{id}")
	String delpathVariable( @PathVariable("id") Long id,RedirectAttributes redirectAttributes) {
		
		try {
			 this.bookService.bookDel(id);
				
			 redirectAttributes.addFlashAttribute(
				        "message", "Book deleted successfully");
			log.info("Edit Book Controller for " + id);
			return "redirect:/books";
		}
		catch(Exception e) {
			return "redirect:books/index";
		}
		
	}
}
