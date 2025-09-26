package com.book.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.book.model.Book;
import com.book.repo.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookService {
	private final BookRepository repo;

	public BookService(BookRepository repo) {
		this.repo = repo;
	}

	public List<Book> getAllBooks() {
		return repo.findAll();
	}

	public Optional<Book> getById(Long id) {
		return repo.findById(id);
	}

	public Book create(Book book) {
		return repo.save(book);
	}

	@Transactional
	public Optional<Book> decreaseStock(Long id, int qty) {
		return repo.findById(id).map(b -> {
			if (b.getStock() < qty)
				throw new IllegalArgumentException("Insufficient stock");
			b.setStock(b.getStock() - qty);
			return repo.save(b);
		});
	}

	public Book update(Long id, Book updated) {
		return repo.findById(id).map(b -> {
			b.setTitle(updated.getTitle());
			b.setAuthor(updated.getAuthor());
			b.setPrice(updated.getPrice());
			b.setStock(updated.getStock());
			return repo.save(b);
		}).orElse(null);
	}

	public boolean delete(Long id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}
}
