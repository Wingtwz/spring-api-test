package com.ccarrera.emailms.handlers;

import com.ccarrera.emailms.entities.Email;
import com.ccarrera.emailms.entities.Emails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/emails")
public class EmailController {

	@Autowired
	private EmailService service;

	/**
	 * Saves an email
	 * @param email
	 * @return response with the email
	 */
	@PostMapping(consumes = "application/json")
	public ResponseEntity<Object> createEmail(@RequestBody Email email) {
		return ResponseEntity.ok(service.createEmail(email));
	}

	/**
	 * Tries to get the email with the id from the DB.
	 * The response code is 200 if found or 404 if not found.
	 * @param id
	 * @return response with the email if found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Object> getEmail(@PathVariable int id) {
		Optional<Email> email = service.getEmail(id);
		if (email.isPresent()) {
			return ResponseEntity.ok(email.get());
		}
		return ResponseEntity.notFound().build();
	}

	/**
	 * Updates the email with the supplied id. Only possible if the email state is draft.
	 * The response code is 200 if done, 404 if not found or 403 if the email can't be updated.
	 * @param email
	 * @return response with the email if updated
	 */
	@PutMapping(consumes = "application/json")
	public ResponseEntity<Object> updateEmail(@RequestBody Email email) {
		Optional<Email> newEmail = service.updateEmail(email);
		if (newEmail == null) {
			return ResponseEntity.status(403).build();
		}
		if (!newEmail.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(newEmail);
	}

	/**
	 * Deletes the email (and associated addresses) with the supplied id.
	 * The response code is 204 if deleted or 404 if the email don't exist.
	 * @param id
	 * @return response
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity deleteEmail(@PathVariable int id) {
		try {
			service.deleteEmail(id);
		} catch (EmptyResultDataAccessException e) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.noContent().build();
	}

	/**
	 * Saves a list of emails in bulk (and associated addresses).
	 * @param emails
	 * @return emails that were saved
	 */
	@PostMapping(value = "/bulk", consumes = "application/json")
	public ResponseEntity<Object> createEmails(@RequestBody Emails emails) {
		return ResponseEntity.ok(service.createEmails(emails));
	}

	/**
	 * Gets a list of emails.
	 * @param ids
	 * @return emails that were found
	 */
	@GetMapping("/bulk/{ids}")
	public ResponseEntity<Object> getEmails(@PathVariable Integer[] ids) {
		return ResponseEntity.ok(service.getEmails(ids));
	}

	/**
	 * Delete a list of emails in bulk (and associated addresses).
	 * @param ids
	 * @return always a 204 response code
	 */
	@DeleteMapping("/bulk/{ids}")
	public ResponseEntity deleteEmails(@PathVariable Integer[] ids) {
		service.deleteEmails(ids);
		return ResponseEntity.noContent().build();
	}
}
