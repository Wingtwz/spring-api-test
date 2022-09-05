package com.ccarrera.emailms.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonPropertyOrder({ "emailId", "emailFrom", "emailTo", "emailCC", "emailBody", "state" })
@Entity
@Table(name = "emails")
public class Email {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty("emailId")
	private int id;

	@JsonProperty("emailFrom")
	private String sender;

	@JsonProperty("emailTo")
	@Transient
	private List<Address> to;

	@JsonProperty("emailCC")
	@Transient
	private List<Address> cc;

	@JsonProperty("emailBody")
	private String body;

	private State state = State.DRAFT;
}
