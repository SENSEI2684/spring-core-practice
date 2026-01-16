package com.turing.repository.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.turing.model.Book;
import com.turing.repository.BookRepository;

@Repository
@Primary
public class BookRepositoryJDBCImpl implements BookRepository{

	
	@Autowired
	JdbcTemplate jdbcTemplate; // this code take database data from application.properties
	
	@Override
	public List<Book> getAllBook() {
		 return jdbcTemplate.query(
			      "SELECT * FROM book;",
			      this::mapRowToBook);
	}

	private Book mapRowToBook(ResultSet row, int rowNum)throws SQLException// turn receive data row to OBJ
	{
		return new Book(row.getLong("id"), //In JDBC there is receive data with Column name and Index no, using name is best
						row.getString("title"),
						row.getString("author") ,
						row.getString("description"),
						row.getLong("price"));
	}

	@Override 
	public void saveBook(Book book) {
		this.jdbcTemplate.update("INSERT INTO book(title,author,description,price) "
									+"VALUES(?,?,?,?)",
				book.getTitle(),book.getAuthor(),book.getDescription(),book.getPrice());
	}

	@Override
	public Optional<Book> getBookById(Long id) {
		List<Book> book = jdbcTemplate.query(
			      "SELECT * FROM book WHERE id = ?",
			      this::mapRowToBook,id);
		if(book.size()>0) {
			return Optional.of(book.get(0));
		}
		else {
			return Optional.empty();
		}
		
	}

	@Override
	public void bookUpdate(Book book) {
		this.jdbcTemplate.update("UPDATE book "
				+"SET title=?, author =?, description=?,price=? WHERE ID=?",
				book.getTitle(),book.getAuthor(),
				book.getDescription(),book.getPrice(),book.getId());		
	}

	@Override
	public void bookDel(Long id) {
		this.jdbcTemplate.update("DELETE from book WHERE ID=?",id);
		
	}

}
