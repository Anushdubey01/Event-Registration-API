package com.example.demo.event;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
	private final EventRepository eventRepository;
	public EventController(EventRepository eventRepository) { this.eventRepository = eventRepository; }

	@GetMapping
	public List<Event> list() { return eventRepository.findAll(); }

	@GetMapping("/{id}")
	public ResponseEntity<Event> get(@PathVariable Long id) {
		return eventRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Event create(@RequestBody Event e) { return eventRepository.save(e); }

	@PutMapping("/{id}")
	public ResponseEntity<Event> update(@PathVariable Long id, @RequestBody Event e) {
		return eventRepository.findById(id)
			.map(existing -> {
				existing.setName(e.getName());
				existing.setDateTime(e.getDateTime());
				existing.setLocation(e.getLocation());
				return ResponseEntity.ok(eventRepository.save(existing));
			})
			.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		if (!eventRepository.existsById(id)) return ResponseEntity.notFound().build();
		eventRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
} 