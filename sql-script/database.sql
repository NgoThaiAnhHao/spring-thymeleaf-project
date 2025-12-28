DROP DATABASE IF EXISTS `managmentbooks`;
CREATE DATABASE `managmentbooks`;
USE `managmentbooks`;

CREATE TABLE `book` (
	`id` INT NOT NULL AUTO_INCREMENT,
    `title` VARCHAR(50) NOT NULL,
    `author` VARCHAR(50) DEFAULT NULL,
    `page` INT NOT NULL,
    `published_date` DATETIME DEFAULT NULL,
    PRIMARY KEY (`id`)
);

INSERT INTO `book` VALUES 
(1,'Eloquent JavaScript, Second Edition', 'Marijn Haverbeke', '472', '2014-12-14'),
(2,'Learning JavaScript Design Patterns', 'Addy Osmani', '254', '2012-07-01'),
(3,'Speaking JavaScript', 'Axel Rauschmayer', '460', '2014-02-01');