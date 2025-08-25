package com.example.demo.registration;

import com.example.demo.event.EventRepository;
import com.example.demo.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {
	private final RegistrationRepository registrationRepository;
	private final EventRepository eventRepository;
	private final UserRepository userRepository;

	public RegistrationController(RegistrationRepository registrationRepository, EventRepository eventRepository, UserRepository userRepository) {
		this.registrationRepository = registrationRepository;
		this.eventRepository = eventRepository;
		this.userRepository = userRepository;
	}

	@PostMapping("/{eventId}")
	public ResponseEntity<Registration> register(@PathVariable Long eventId, @RequestParam Long userId) {
		var user = userRepository.findById(userId).orElse(null);
		var event = eventRepository.findById(eventId).orElse(null);
		if (user == null || event == null) return ResponseEntity.notFound().build();
		Registration r = new Registration();
		r.setUser(user);
		r.setEvent(event);
		return ResponseEntity.ok(registrationRepository.save(r));
	}

	@DeleteMapping("/{registrationId}")
	public ResponseEntity<Void> unregister(@PathVariable Long registrationId) {
		if (!registrationRepository.existsById(registrationId)) return ResponseEntity.notFound().build();
		registrationRepository.deleteById(registrationId);
		return ResponseEntity.noContent().build();
	}
} 