# Java Spring Boot Training

Ce projet contient un petit projet pour apprendre Spring Boot.

## application.properties 

spring.h2.console.enabled=true → active la console web (/h2-console).

spring.datasource.url=jdbc:h2:mem:testdb → crée une base en mémoire appelée testdb.

spring.jpa.hibernate.ddl-auto=update → crée automatiquement les tables à partir de tes entités (les classes @Entity).

## Spring Boot MVC :

Model – View – Controller and sometimes : Repository (DAO).

Model: Structure des données (ex: User.java)
Repository:	Communication avec la base (ex: UserRepository.java)
Controller:	Gère les routes et les requêtes HTTP (ex: UserController.java)