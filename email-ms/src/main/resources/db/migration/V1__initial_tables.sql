CREATE TABLE emails (
	id INT AUTO_INCREMENT PRIMARY KEY,
	sender VARCHAR(319),    # Maximum standard length according to https://www.rfc-editor.org/rfc/rfc5321.html
	body VARCHAR(255),
	state TINYINT NOT NULL,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	updated_at TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=INNODB;

CREATE TABLE addresses (
	id INT AUTO_INCREMENT PRIMARY KEY,
	email_id INT NOT NULL,
	type TINYINT NOT NULL,
	address VARCHAR(319),

	FOREIGN KEY (email_id) REFERENCES emails(id)
) ENGINE=INNODB;
