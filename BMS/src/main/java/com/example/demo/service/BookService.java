package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookInterface;

@Service
public class BookService {
	@Autowired
	private BookInterface bi;
	public List<Book> getAll(){
		return bi.findAll();
	}
	public Book insert(Book b) {
		return bi.save(b);
	}
	public Optional<Book> getById(Long id) {
		return bi.findById(id);
	}
	public String delete(Long id) {
		bi.deleteById(id);
		return "Data Deleted";
	}
	public Optional<Book> update(Book b){
		Optional<Book> book=bi.findById(b.getBookId());
		if(book.isPresent()) {
			Book bookData=book.get();
			bookData.setBookName(b.getBookName());
			bookData.setCategory(b.getCategory());
			bookData.setAuthor(b.getAuthor());
			bookData.setPrice(b.getPrice());
			return Optional.of(bi.save(bookData));
		}
		return Optional.empty();
	}

}
