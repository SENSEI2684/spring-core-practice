package com.turing.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;


@Data
@ToString
public class BookDto {
	private Long id;
	
	@NotNull
	@NotEmpty(message = "{required.book.title}")
	private String title;
	
	@NotNull
	@NotEmpty(message = "{required.book.author}")
	private String author;
	
	@NotNull
	@NotEmpty(message = "{required.book.description}")
	@Size(min = 1 , max = 100, message = "{size.book.description}")
	private String description;
	
	@NotNull(message = "{required.book.price}")
	@Min(value = 1 , message = "{length.book.price}" )
	private Long price;
	
//	private Long id;
//	private String title;
//	private String author;
//	private String description;
//	private Long price;
//	
}
