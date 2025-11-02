package miHexagonal.db_driven_adapter.domain;
import miHexagonal.core.domain.Book;

import javax.persistence.Id;
import javax.persistence.GenerationType;
import javax.persistence.GeneratedValue;
import javax.persistence.Entity;
import javax.persistence.Column;

@Entity
public class BookEntity {
	
	/**
	 * @param id
	 * @param name
	 */
	public BookEntity(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	private Long id;
	
	@Column(name = "name")
	
	private String name;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public Book toBook() {
		return new Book(this.id, this.name);
	}
}
