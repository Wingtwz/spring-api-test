package com.ccarrera.emailms.repositories;

import com.ccarrera.emailms.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {

	/**
	 * Retrieves all addresses with the supplied type and emailId.
	 * @param type
	 * @param emailId
	 * @return emails found
	 */
	List<Address> findByTypeAndEmailId(int type, int emailId);

	/**
	 * Deletes the addresses with the supplied email id.
	 * @param emailId
	 */
	@Transactional
	void deleteByEmailId(int emailId);

	/**
	 * Deletes in batch the addresses with the supplied email ids.
	 * @param emailIds
	 */
	@Transactional
	@Modifying
	@Query("DELETE FROM Address WHERE emailId IN ?1")
	void deleteAllByEmailIdInBatch(List<Integer> emailIds);

	/**
	 * Get the ids of emails containing the address in the CC or To fields.
	 * @param emailAddress
	 * @return ids found
	 */
	@Query("SELECT DISTINCT(emailId) FROM Address WHERE address = ?1")
	Integer[] getIdsContainingMailAddress(String emailAddress);
}
