### Pending

- Separate DTO-Entity logic.  
- Add db docker creation.  
- Add messaging queue.  

---

# Overview

The project is composed by two modules:

### gateway

Is the main API entry point.  
It doesn't have any specific logic other than exposing rest routes through Spring that calls to the microservice using OpenFeign.

### email-ms

The microservice that manages everything related to emails.  
Exposes another set of rest routes using Spring. Also contains all the logic, the Flyway management for table migration and DB access. Uses a MySQL DB.  
It has scheduled tasks to mark certain emails as spam as per the specification document.


The DB is composed by two tables, "emails" and "addresses".  
Addresses contains the specific email addresses that are associated with the "to" and "cc" fields of a email, as the number is unknown beforehand.

---

# Set up

Apart from having a JRE/JDK 11, to run the microservice a MySQL 8 DB is needed.  
It has been tested using the following docker image: https://hub.docker.com/_/mysql

Inside the apps folder there are two folders with each module already compiled and ready to use.

For email-ms is necessary to edit the application.yml file with the MySQL db url, user and password.  
The DB set in the file needs to be created beforehand.
The tables creation will be handled automatically with Flyway once the app is running.  
Its also possible to change the port for both gateway and email-ms inside the application.yml.

---

# Methods and routes

Gateway exposes the following paths and methods. The email-ms module also shares the same routes, even if it is inteded to use through the gateway project.

#### Single entity actions

* GET (host)/emails/{id}    → Get an email
* POST (host)/emails/       → Creates an email (from a JSON body)
* PUT (host)/emails/        → Edits an email (from a JSON body, using the supplied email id in the JSON)
* DELETE (host)/emails/{id} → Deletes an email

#### Batch entities actions

* GET (host)/emails/bulk/{ids}    → Get a list of emails
* POST (host)/emails/bulk/        → Creates a list of emails (from a JSON body)
* DELETE (host)/emails/bulk/{ids} → Deletes a list of emails

#### Json examples

The json for the single entity path follows the structure found in this example:

	{
		"emailId": 1,
		"emailFrom": "testmail@foo.com",
		"emailTo": [
			{
				"email": "roger@gbtec.es"
			}
		],
		"emailCC": [
			{
				"email": "michael@gbtec.es"
			},
			{
				"email": "carl@gbtec.es"
			}
		],
		"emailBody": "test mail",
		"state": 0
	}

As for the json for the bulk path is the same but contained inside an array:

	{
		"emails": [
			{
				"emailId": 11,
				"emailFrom": "testmail@foo.com",
				"emailTo": [],
				"emailCC": [],
				"emailBody": "test mail",
				"state": 3
			},
			{
				"emailId": 12,
				"emailFrom": "",
				"emailTo": [
					{
						"email": "roger@gbtec.es"
					}
				],
				"emailCC": [],
				"emailBody": "",
				"state": 0
			}
		]
	}
