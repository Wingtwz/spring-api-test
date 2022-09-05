package com.ccarrera.gateway.handlers;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "email-ms", url = "localhost:8090/emails", decode404 = true)
public interface EmailClient {

	@PostMapping(consumes = "application/json")
	ResponseEntity<Object> createEmail(@RequestBody String json);

	@GetMapping("/{id}")
	ResponseEntity<Object> getEmail(@PathVariable(name = "id") int id);

	@PutMapping(consumes = "application/json")
	ResponseEntity<Object> updateEmail(@RequestBody String json);

	@DeleteMapping("/{id}")
	ResponseEntity deleteEmail(@PathVariable(name = "id") int id);

	@PostMapping(value = "/bulk", consumes = "application/json")
	ResponseEntity<Object> createEmails(@RequestBody String json);

	@GetMapping("/bulk/{ids}")
	ResponseEntity<Object> getEmails(@PathVariable(name = "ids") Integer[] ids);

	@DeleteMapping("/bulk/{ids}")
	ResponseEntity deleteEmails(@PathVariable(name = "ids") Integer[] ids);
}
