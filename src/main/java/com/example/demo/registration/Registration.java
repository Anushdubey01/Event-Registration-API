package com.example.demo.registration;

import com.example.demo.event.Event;
import com.example.demo.user.User;
import jakarta.persistence.*;

@Entity
@Table(name = "registrations")
public class Registration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	private User user;

	@ManyToOne(optional = false)
	private Event event;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }
	public Event getEvent() { return event; }
	public void setEvent(Event event) { this.event = event; }
} 