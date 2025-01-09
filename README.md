# Dillinger
## 1. Technology used
	a. Spring Boot 3.3.7
	b. Spring Data JPA
	c. MySQL 8
	d. Swagger for API testing
## 2. To run this application (in dev)
	b. Build application with mvn clean install
	c. Run application with spring-boot:run -Dspring-boot.run.profiles=dev
	d. Access h2-database using: http://ip-address:8080/h2-console, enter JDBC URL: jdbc:h2:mem:easyfly_db, enter username: sa, enter password: sa
## 3. To run this application (in prod)
	a. Go to MySQL and create database with name easyfly_db
	b. Build application with mvn clean install
	c. Run application with spring-boot:run -Dspring-boot.run.profiles=prod