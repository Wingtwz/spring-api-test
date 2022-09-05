package com.ccarrera.emailms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name = "addresses")
public class Address {

	// Indicates that the address is set to the To field of Email
	public static final int TYPE_TO = 1;

	// Indicates that the address is set to the CC field of Email
	public static final int TYPE_CC = 2;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonIgnore
	private int id;
	@Column(name = "email_id")
	@JsonIgnore
	private int emailId;
	@JsonIgnore
	private int type;
	@JsonProperty("email")
	private String address;
}
