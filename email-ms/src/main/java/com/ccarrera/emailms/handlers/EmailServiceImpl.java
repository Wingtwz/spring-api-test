package com.ccarrera.emailms.handlers;

import com.ccarrera.emailms.entities.Address;
import com.ccarrera.emailms.entities.Email;
import com.ccarrera.emailms.entities.Emails;
import com.ccarrera.emailms.entities.State;
import com.ccarrera.emailms.repositories.AddressRepository;
import com.ccarrera.emailms.repositories.EmailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private EmailRepository emailRepository;
	@Autowired
	private AddressRepository addressRepository;

	@Override
	public Email createEmail(Email email) {
		if (email.getId() > 0) {
			// if id is set in json, emailRepository.save doesn't replace the id to the mapped object, I need to reset it first
			email.setId(0);
		}
		emailRepository.save(email);
		setAndSaveAddresses(email);

		return email;
	}

	@Override
	public Optional<Email> getEmail(int id) {
		Optional<Email> email = emailRepository.findById(id);
		if (email.isPresent()) {
			email.get().setTo(addressRepository.findByTypeAndEmailId(Address.TYPE_TO, email.get().getId()));
			email.get().setCc(addressRepository.findByTypeAndEmailId(Address.TYPE_CC, email.get().getId()));
		}

		return email;
	}

	@Override
	public Optional<Email> updateEmail(Email newEmail) {
		Optional<Email> oldEmail = emailRepository.findById(newEmail.getId());
		if (!oldEmail.isPresent()) {
			return oldEmail;
		}
		if (oldEmail.get().getState() != State.DRAFT) {
			return null;
		}

		// deletes addresses from "to" and "cc" in advance
		addressRepository.deleteByEmailId(newEmail.getId());

		emailRepository.save(newEmail);
		setAndSaveAddresses(newEmail);
		return Optional.of(newEmail);
	}

	@Override
	public void deleteEmail(int id) throws EmptyResultDataAccessException {
		addressRepository.deleteByEmailId(id);
		emailRepository.deleteById(id);
	}

	@Override
	public Emails createEmails(Emails emails) {
		List<Email> savedEmails = emailRepository.saveAll(emails.getEmails());
		savedEmails.stream().forEach(email -> setAndSaveAddresses(email));
		emails.setEmails(savedEmails);

		return emails;
	}

	@Override
	public Emails getEmails(Integer[] ids) {
		List<Email> emails = emailRepository.findAllById(Arrays.asList(ids));
		emails.stream().forEach(email -> {
			email.setTo(addressRepository.findByTypeAndEmailId(Address.TYPE_TO, email.getId()));
			email.setCc(addressRepository.findByTypeAndEmailId(Address.TYPE_CC, email.getId()));
		});
		return new Emails(emails);
	}

	@Override
	public void deleteEmails(Integer[] ids) {
		addressRepository.deleteAllByEmailIdInBatch(Arrays.asList(ids));
		emailRepository.deleteAllByIdInBatch(Arrays.asList(ids));
	}

	/**
	 * Mark every message containing the address (as sender, To or CC) "carl@gbtec.com" as spam.
	 * Runs every day at 10:00.
	 */
	@Scheduled(cron = "0 0 10 * * *")
	private void markSpam() {
		String spamEmail = "carl@gbtec.com";
		Integer[] ids = addressRepository.getIdsContainingMailAddress(spamEmail);
		emailRepository.updateStateAsSpamByIdOrEmail(ids, spamEmail);
	}

	/**
	 * Saves an email and the addresses (if set) of the CC and To fields.
	 * @param email
	 */
	private void setAndSaveAddresses(Email email) {
		if (email.getTo() != null) {
			email.getTo().stream().forEach((address -> {
				address.setEmailId(email.getId());
				address.setType(Address.TYPE_TO);
				addressRepository.save(address);
			}));
		}
		if (email.getCc() != null) {
			email.getCc().stream().forEach((address -> {
				address.setEmailId(email.getId());
				address.setType(Address.TYPE_CC);
				addressRepository.save(address);
			}));
		}
	}
}
