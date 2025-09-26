package com.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.book.model.Book;
import com.book.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
	private final BookService service;

	public BookController(BookService service) {
		this.service = service;
	}
	
	@GetMapping("/getString")
	public String getString() {
		return  "Book Service";
	}

	@GetMapping("/all")
	public List<Book> all() {
		return service.getAllBooks();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> get(@PathVariable Long id) {
		return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/createRequest")
	public ResponseEntity<Book> create(@RequestBody Book book) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(book));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
		Book b = service.update(id, book);
		return b != null ? ResponseEntity.ok(b) : ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}

	// used by order service
	@PostMapping("/{id}/decrease")
	public ResponseEntity<?> decrease(@PathVariable Long id, @RequestParam int qty) {
		try {
			return service.decreaseStock(id, qty).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		}
	}
}
