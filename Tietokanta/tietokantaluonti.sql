DROP DATABASE IF EXISTS `ohtu`;
CREATE DATABASE  IF NOT EXISTS `ohtu` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `ohtu`;
-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: ohtu
-- ------------------------------------------------------
-- Server version	8.4.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `asiakas`
--

DROP TABLE IF EXISTS `asiakas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `asiakas` (
  `asiakas_ID` int NOT NULL AUTO_INCREMENT,
  `nimi` varchar(100) NOT NULL,
  `osoite` varchar(100) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `puhelin_nro` varchar(20) NOT NULL,
  `postinro` varchar(10) NOT NULL,
  `postitoimipaikka` varchar(100) NOT NULL,
  PRIMARY KEY (`asiakas_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `asiakas`
--

LOCK TABLES `asiakas` WRITE;
/*!40000 ALTER TABLE `asiakas` DISABLE KEYS */;
INSERT INTO `asiakas` VALUES (1,'Atte','Aleksanterinkatu 20','toivaneatte@gmail.com','445440537','33100','Tampere');
/*!40000 ALTER TABLE `asiakas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lasku`
--

DROP TABLE IF EXISTS `lasku`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lasku` (
  `lasku_ID` int NOT NULL AUTO_INCREMENT,
  `summa` decimal(10,2) NOT NULL,
  `osoite` varchar(100) NOT NULL,
  `postinro` varchar(10) NOT NULL,
  `nimi` varchar(100) NOT NULL,
  `postitoimipaikka` varchar(100) NOT NULL,
  `alv` decimal(5,2) DEFAULT NULL,
  `asiakas_ID` int NOT NULL,
  PRIMARY KEY (`lasku_ID`),
  KEY `asiakas_ID` (`asiakas_ID`),
  CONSTRAINT `lasku_ibfk_1` FOREIGN KEY (`asiakas_ID`) REFERENCES `asiakas` (`asiakas_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lasku`
--

LOCK TABLES `lasku` WRITE;
/*!40000 ALTER TABLE `lasku` DISABLE KEYS */;
INSERT INTO `lasku` VALUES (3,69696.00,'Hämeenkatu 20','33100','janne','Helsinki',24.00,1);
/*!40000 ALTER TABLE `lasku` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `palvelu`
--

DROP TABLE IF EXISTS `palvelu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `palvelu` (
  `palvelu_ID` int NOT NULL AUTO_INCREMENT,
  `nimi` varchar(100) NOT NULL,
  `tyyppi` varchar(50) NOT NULL,
  `kuvaus` varchar(255) NOT NULL,
  `hinta` decimal(10,2) NOT NULL,
  `alv` decimal(5,2) NOT NULL,
  `toimipiste_ID` int NOT NULL,
  PRIMARY KEY (`palvelu_ID`),
  KEY `toimipiste_ID` (`toimipiste_ID`),
  CONSTRAINT `palvelu_ibfk_1` FOREIGN KEY (`toimipiste_ID`) REFERENCES `toimipiste` (`toimipiste_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `palvelu`
--

LOCK TABLES `palvelu` WRITE;
/*!40000 ALTER TABLE `palvelu` DISABLE KEYS */;
/*!40000 ALTER TABLE `palvelu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `toimipiste`
--

DROP TABLE IF EXISTS `toimipiste`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `toimipiste` (
  `toimipiste_ID` int NOT NULL AUTO_INCREMENT,
  `nimi` varchar(50) NOT NULL,
  `osoite` varchar(100) NOT NULL,
  `postinro` varchar(10) NOT NULL,
  `postitoimipaikka` varchar(100) NOT NULL,
  `puhelin` varchar(20) NOT NULL,
  PRIMARY KEY (`toimipiste_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `toimipiste`
--

LOCK TABLES `toimipiste` WRITE;
/*!40000 ALTER TABLE `toimipiste` DISABLE KEYS */;
/*!40000 ALTER TABLE `toimipiste` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `varaus`
--

DROP TABLE IF EXISTS `varaus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `varaus` (
  `varaus_ID` int NOT NULL AUTO_INCREMENT,
  `varattu_pvm` date NOT NULL,
  `varattu_loppu_pvm` date NOT NULL,
  `asiakas_ID` int NOT NULL,
  `lasku_ID` int DEFAULT NULL,
  `toimipiste_ID` int NOT NULL,
  PRIMARY KEY (`varaus_ID`),
  KEY `asiakas_ID` (`asiakas_ID`),
  KEY `lasku_ID` (`lasku_ID`),
  KEY `toimipiste_ID` (`toimipiste_ID`),
  CONSTRAINT `varaus_ibfk_1` FOREIGN KEY (`asiakas_ID`) REFERENCES `asiakas` (`asiakas_ID`),
  CONSTRAINT `varaus_ibfk_2` FOREIGN KEY (`lasku_ID`) REFERENCES `lasku` (`lasku_ID`),
  CONSTRAINT `varaus_ibfk_3` FOREIGN KEY (`toimipiste_ID`) REFERENCES `toimipiste` (`toimipiste_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `varaus`
--

LOCK TABLES `varaus` WRITE;
/*!40000 ALTER TABLE `varaus` DISABLE KEYS */;
/*!40000 ALTER TABLE `varaus` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-05-09 14:42:09
