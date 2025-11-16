package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
@CrossOrigin("*")
@RestController
@RequestMapping("/books")
public class BookController {
	@Autowired
	private BookService bs;
	@GetMapping("/getBooks")
	public List<Book> getAllBooks(){
		return bs.getAll();
	}
	@PostMapping("/create")
	public Book insertBooks(@RequestBody Book b) {
		return bs.insert(b);
	}
	@GetMapping("/getBooksById")
	public Optional<Book> getBookById(@Param("id")Long id) {
		return bs.getById(id);	
	}
	@DeleteMapping("/deleteBook")
	public String deleteById(@Param("id") Long id) {
		return bs.delete(id);
	}
	@PutMapping("/updateBook")
	public Optional<Book> updateBook(@RequestBody Book book){
		return bs.update(book);
		
	}

}
