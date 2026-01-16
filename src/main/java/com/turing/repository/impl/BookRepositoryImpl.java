package com.turing.repository.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.turing.model.Book;
import com.turing.repository.BookRepository;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class BookRepositoryImpl implements BookRepository 
{
	
	List<Book> books = new ArrayList<>();
	Long startnumber = 3L;
	
	BookRepositoryImpl(){
		this.books.add(new Book(1L,"Book 1" , "Author1" , "Desc 1",2000L));
		this.books.add(new Book(2L,"Book 2" , "Author2" , "Desc 2",200L));
	
	}
	@Override
	public List<Book> getAllBook() {
		
		return books;
	}
	@Override
	public void saveBook(Book book) {
		book.setId(startnumber++);
		books.add(book);
	}
	@Override
	public Optional <Book> getBookById(Long id) {
		for(Book b  : books) {
			if(b.getId().longValue() == id) {
				return Optional.ofNullable(b);
			}
		}
		return Optional.empty();
	}
	@Override
	public void bookUpdate(Book book) {
		
		for(Book b  : books) {
			if(b.getId().longValue() == book.getId().longValue()) {
				b.setTitle(book.getTitle());
				b.setAuthor(book.getAuthor());
				b.setDescription(book.getDescription());
				b.setPrice(book.getPrice() );
				break;
			}
		}
		
	}
	
	@Override
	public void bookDel(Long id) {
		Optional <Book> b = this.getBookById(id);
		if(b.isPresent()) {
			this.books.remove(b.get());
		}
	}
}
