package com.example.demo.event;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class Event {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private LocalDateTime dateTime;

	@Column(nullable = false)
	private String location;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public LocalDateTime getDateTime() { return dateTime; }
	public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
} 