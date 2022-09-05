package com.ccarrera.gateway.handlers;

import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emails")
public class EmailController {

	@Autowired
	private EmailClient emailClient;

	/**
	 * @param json representation of the email
	 * @return response with email as json
	 */
	@PostMapping
	public ResponseEntity<Object> createEmail(@RequestBody String json) {
		return emailClient.createEmail(json);
	}

	/**
	 * @param id
	 * @return response with email as json if found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Object> getEmail(@PathVariable int id) {
		return emailClient.getEmail(id);
	}

	/**
	 * @param json representation of the email
	 * @return response with modified email as json if modified
	 */
	@PutMapping(consumes = "application/json")
	public ResponseEntity<Object> updateEmail(@RequestBody String json) {
		return emailClient.updateEmail(json);
	}

	/**
	 * @param id
	 * @return response
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity deleteEmail(@PathVariable int id) {
		return emailClient.deleteEmail(id);
	}

	/**
	 * @param json representation of an array of emails
	 * @return response with an array of created emails as json
	 */
	@PostMapping(value = "/bulk", consumes = "application/json")
	public ResponseEntity<Object> createEmails(@RequestBody String json) {
		return emailClient.createEmails(json);
	}

	/**
	 * @param ids
	 * @return response with an array of found emails as json
	 */
	@GetMapping("/bulk/{ids}")
	public ResponseEntity<Object> getEmails(@PathVariable Integer[] ids) {
		return emailClient.getEmails(ids);
	}

	/**
	 * @param ids
	 * @return response
	 */
	@DeleteMapping("/bulk/{ids}")
	public ResponseEntity deleteEmails(@PathVariable Integer[] ids) {
		return emailClient.deleteEmails(ids);
	}

	/**
	 * Pass the same http response code that it receives from the feign call.
	 * @param ex
	 * @return response
	 */
	@ExceptionHandler(value = FeignException.class)
	public ResponseEntity handleFeignException(FeignException ex) {
		return ResponseEntity.status(ex.status()).build();
	}
}
