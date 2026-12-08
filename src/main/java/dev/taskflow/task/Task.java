package dev.taskflow.task;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Represents a task entity for persistence using JPA.
 * <p>
 * This class is implemented as a Java class, which means it is immutable and 
 * automatically provides implementations for equals, hashCode, and toString.
 * <p>
 * Note: Using classes as JPA entities may have limitations, such as lack of 
 * support for mutable fields and default constructors required by some JPA providers.
 */
@Entity
public class Task {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(length = 200, nullable = false)
	private String title;
	private boolean done;
	@ManyToOne(fetch = FetchType.LAZY) 
	private Project project;

	protected Task() { // for JPA only
	}

    public Task(String title) {
        this.title = title;
    }

	public void assignTo(Project project) {
		this.project = project;
	}

	public long id() {
		return id;
	}

	public String title() {
		return title;
	}

	public void rename(String title) {
		this.title = title;
	}

	public boolean done() {
		return done;
	}

	public void setDone(boolean done) {
		this.done = done;
	}
}