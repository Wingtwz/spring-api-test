package com.ccarrera.emailms.repositories;

import com.ccarrera.emailms.entities.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

@Repository
public interface EmailRepository extends JpaRepository<Email, Integer> {

	/**
	 * Set the state as Spam of emails containing the supplied address as sender or with certain Ids
	 * @param ids
	 * @param email
	 */
	@Transactional
	@Modifying
	@Query("UPDATE Email e SET e.state = com.ccarrera.emailms.entities.State.SPAM WHERE id IN ?1 OR sender = ?2")
	void updateStateAsSpamByIdOrEmail(Integer[] ids, String email);
}
