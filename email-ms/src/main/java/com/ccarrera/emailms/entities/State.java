package com.ccarrera.emailms.entities;

import com.fasterxml.jackson.annotation.JsonValue;

public enum State {
	DRAFT, SENT, DELETED, SPAM;

	@JsonValue
	public int toValue() {
		return ordinal();
	}
}
