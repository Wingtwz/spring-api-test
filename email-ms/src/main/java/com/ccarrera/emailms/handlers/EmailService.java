package com.ccarrera.emailms.handlers;

import com.ccarrera.emailms.entities.Email;
import com.ccarrera.emailms.entities.Emails;
import org.springframework.dao.EmptyResultDataAccessException;

import java.util.Optional;

public interface EmailService {

	/**
	 * @param email
	 * @return email with the generated id
	 */
	Email createEmail(Email email);

	/**
	 * @param id
	 * @return email
	 */
	Optional<Email> getEmail(int id);

	/**
	 * @param email
	 * @return modified email
	 */
	Optional<Email> updateEmail(Email email);

	/**
	 * @param id
	 * @throws EmptyResultDataAccessException if the email with that id is not found
	 */
	void deleteEmail(int id) throws EmptyResultDataAccessException;

	/**
	 * @param emails
	 * @return emails with the generated ids
	 */
	Emails createEmails(Emails emails);

	/**
	 * @param ids
	 * @return emails
	 */
	Emails getEmails(Integer[] ids);

	/**
	 * @param ids
	 */
	void deleteEmails(Integer[] ids);
}
