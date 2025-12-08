CREATE DATABASE  IF NOT EXISTS `db_totalcontrol` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `db_totalcontrol`;
-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: db_totalcontrol
-- ------------------------------------------------------
-- Server version	8.0.43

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
-- Table structure for table `horometro_kilometraje`
--

DROP TABLE IF EXISTS `horometro_kilometraje`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `horometro_kilometraje` (
  `idhorometro_kilometraje` int NOT NULL AUTO_INCREMENT,
  `id_vehiculo` varchar(6) NOT NULL,
  `horometro` double NOT NULL,
  `kilomtraje` double NOT NULL,
  `fecha` date NOT NULL,
  PRIMARY KEY (`idhorometro_kilometraje`),
  UNIQUE KEY `id_vehiculo_UNIQUE` (`id_vehiculo`),
  UNIQUE KEY `kilomtraje_UNIQUE` (`kilomtraje`),
  UNIQUE KEY `horometro_UNIQUE` (`horometro`),
  CONSTRAINT `fk_idvehiculo` FOREIGN KEY (`id_vehiculo`) REFERENCES `vehiculos` (`id_vehiculos`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `horometro_kilometraje`
--

LOCK TABLES `horometro_kilometraje` WRITE;
/*!40000 ALTER TABLE `horometro_kilometraje` DISABLE KEYS */;
INSERT INTO `horometro_kilometraje` VALUES (1,'TBD902',5000.1,5000.12,'2025-12-07');
/*!40000 ALTER TABLE `horometro_kilometraje` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehiculos`
--

DROP TABLE IF EXISTS `vehiculos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vehiculos` (
  `id_vehiculos` varchar(6) NOT NULL,
  `cod_interno` varchar(10) DEFAULT NULL,
  `codigo` varchar(6) DEFAULT NULL,
  `marca` varchar(20) NOT NULL,
  `modelo` varchar(45) NOT NULL,
  `clase` varchar(45) NOT NULL,
  `año_fabricacion` int NOT NULL,
  `nro_motor` varchar(45) NOT NULL,
  `nro_chasis` varchar(45) NOT NULL,
  PRIMARY KEY (`id_vehiculos`),
  UNIQUE KEY `id_Vehiculos_UNIQUE` (`id_vehiculos`),
  UNIQUE KEY `Nro_Chasis_UNIQUE` (`nro_chasis`),
  UNIQUE KEY `Nro_Motor_UNIQUE` (`nro_motor`),
  UNIQUE KEY `Cod_Interno_UNIQUE` (`cod_interno`),
  UNIQUE KEY `Codigo_UNIQUE` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehiculos`
--

LOCK TABLES `vehiculos` WRITE;
/*!40000 ALTER TABLE `vehiculos` DISABLE KEYS */;
INSERT INTO `vehiculos` VALUES ('TBD902','12234','LU07','KYC','V3PANEL','PANEL',2025,'','C33333'),('TCW815','45455-444','LU323','VOLVO','FMX 8X4','VOLQUETE',2024,'L555555','N4444'),('TSC815','5555-666','LU01','TOYOYA','HILUX','CAMIONETA',2023,'CH448833','M666777');
/*!40000 ALTER TABLE `vehiculos` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-07 23:49:04
