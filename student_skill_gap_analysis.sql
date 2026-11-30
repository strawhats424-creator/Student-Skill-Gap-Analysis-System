-- MySQL dump 10.13  Distrib 5.5.16, for Win64 (x86)
--
-- Host: localhost    Database: uu
-- ------------------------------------------------------
-- Server version	5.5.16

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `btech_cse`
--

DROP TABLE IF EXISTS `btech_cse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `btech_cse` (
  `student_id` int(11) NOT NULL,
  `student_name` varchar(50) DEFAULT NULL,
  `city` varchar(50) DEFAULT NULL,
  `marks` int(11) DEFAULT NULL,
  `course` varchar(50) DEFAULT NULL,
  `branch` varchar(50) DEFAULT NULL,
  `Sub1_marks` varchar(50) DEFAULT NULL,
  `Sub2_marks` varchar(50) DEFAULT NULL,
  `Sub3_marks` varchar(50) DEFAULT NULL,
  `Sub4_marks` varchar(50) DEFAULT NULL,
  `Sub5_marks` varchar(50) DEFAULT NULL,
  `Percentage` int(11) DEFAULT NULL,
  PRIMARY KEY (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `btech_cse`
--

LOCK TABLES `btech_cse` WRITE;
/*!40000 ALTER TABLE `btech_cse` DISABLE KEYS */;
INSERT INTO `btech_cse` VALUES (1,'Aarav Sharma','Delhi',423,'B.Tech','CSE1','85','88','78','82','90',85),(2,'Ananya Verma','Mumbai',460,'B.Tech','CSE2','92','90','94','89','95',92),(3,'Rohan Mehta','Bangalore',388,'B.Tech','CSE1','78','81','75','70','84',78),(4,'Isha Gupta','Chandigarh',441,'B.Tech','CSE2','88','85','90','87','91',88),(5,'Aditya Singh','Lucknow',337,'B.Tech','CSE1','65','70','68','62','72',67),(6,'Priya Nair','Kochi',475,'B.Tech','CSE2','95','92','96','94','98',95),(7,'Kunal Patel','Ahmedabad',361,'B.Tech','CSE1','72','75','70','68','76',72),(8,'Diya Roy','Kolkata',407,'B.Tech','CSE2','81','84','79','83','80',81),(9,'Siddharth Rao','Hyderabad',444,'B.Tech','CSE1','89','91','87','85','92',89),(10,'Sneha Joshi','Pune',383,'B.Tech','CSE2','76','78','80','74','75',77),(11,'Varun Reddy','Hyderabad',420,'B.Tech','CSE1','84','86','82','88','80',84),(12,'Kavya Sen','Kolkata',457,'B.Tech','CSE2','91','89','93','90','94',91),(13,'Rahul Kapoor','Jaipur',342,'B.Tech','CSE1','68','65','72','70','67',68),(14,'Meera Iyer','Chennai',470,'B.Tech','CSE2','94','96','92','95','93',94),(15,'Yash Agarwal','Indore',396,'B.Tech','CSE1','79','82','77','80','78',79),(16,'Pooja Bhatia','Dehradun',419,'B.Tech','CSE2','83','85','81','84','86',84),(17,'Aman Mishra','Varanasi',357,'B.Tech','CSE1','71','74','69','73','70',71),(18,'Riya Saxena','Noida',439,'B.Tech','CSE2','87','89','85','88','90',88),(19,'Karan Malhotra','Gurugram',330,'B.Tech','CSE1','64','68','62','66','70',66),(20,'Neha Pandey','Patna',392,'B.Tech','CSE2','77','80','75','79','81',78),(21,'Dhruv Kumar','Ranchi',414,'B.Tech','CSE1','82','84','80','83','85',83),(22,'Tanya Das','Guwahati',450,'B.Tech','CSE2','90','92','88','91','89',90),(23,'Abhishek Pillai','Thiruvananthapuram',367,'B.Tech','CSE1','73','76','71','75','72',73),(24,'Shruti Kulkarni','Nagpur',434,'B.Tech','CSE2','86','88','84','87','89',87),(25,'Gaurav Deshmukh','Nashik',346,'B.Tech','CSE1','69','72','67','70','68',69),(26,'Anushka Hegde','Mangalore',465,'B.Tech','CSE2','93','95','91','94','92',93),(27,'Harsh Vardhan','Bhopal',376,'B.Tech','CSE1','75','78','73','76','74',75),(28,'Simran Kaur','Amritsar',404,'B.Tech','CSE2','80','82','78','81','83',81),(29,'Nikhil Yadav','Agra',317,'B.Tech','CSE1','62','65','60','64','66',63),(30,'Kirti Chauhan','Shimla',445,'B.Tech','CSE2','89','91','87','90','88',89),(31,'Devansh Tripathi','Kanpur',409,'B.Tech','CSE1','81','83','79','82','84',82),(32,'Avani Menaria','Udaipur',440,'B.Tech','CSE2','87','89','86','88','90',88),(33,'Pranav Shetty','Udupi',371,'B.Tech','CSE1','74','77','72','75','73',74),(34,'Sanya Jain','Ludhiana',480,'B.Tech','CSE2','96','94','97','95','98',96),(35,'Manish Choudhary','Jodhpur',332,'B.Tech','CSE1','66','69','64','68','65',66),(36,'Bhavya Bansal','Faridabad',429,'B.Tech','CSE2','85','87','83','86','88',86),(37,'Aakash Tiwari','Prayagraj',351,'B.Tech','CSE1','70','73','68','71','69',70),(38,'Ritu Sen','Siliguri',394,'B.Tech','CSE2','78','80','76','79','81',79),(39,'Sanket Shinde','Thane',415,'B.Tech','CSE1','83','85','81','84','82',83),(40,'Ishita Garg','Ghaziabad',460,'B.Tech','CSE2','92','94','90','93','91',92),(41,'Tarun Bhat','Srinagar',336,'B.Tech','CSE1','67','70','65','68','66',67),(42,'Mansi Parikh','Vadodara',440,'B.Tech','CSE2','88','90','86','89','87',88),(43,'Kartik Swaminathan','Coimbatore',455,'B.Tech','CSE1','91','93','89','92','90',91),(44,'Deepika Prasad','Jamshedpur',381,'B.Tech','CSE2','76','79','74','77','75',76),(45,'Rishabh Nanda','Jammu',420,'B.Tech','CSE1','84','86','82','85','83',84),(46,'Palak Dubey','Gwalior',361,'B.Tech','CSE2','72','75','70','73','71',72),(47,'Siddhesh Gaikwad','Aurangabad',341,'B.Tech','CSE1','68','71','66','69','67',68),(48,'Swati Menon','Kozhikode',475,'B.Tech','CSE2','95','97','93','96','94',95),(49,'Chirag Sethi','Jalandhar',400,'B.Tech','CSE1','80','82','78','81','79',80),(50,'Nisha Rawat','Haridwar',395,'B.Tech','CSE2','79','81','77','80','78',79),(51,'Arjun Dutt','Delhi',435,'B.Tech','CSE1','87','89','85','88','86',87),(52,'Aditi Somani','Jaipur',465,'B.Tech','CSE2','93','95','91','94','92',93),(53,'Mohit Suri','Surat',319,'B.Tech','CSE1','63','66','61','65','64',64),(54,'Sujata Mohanty','Bhubaneswar',430,'B.Tech','CSE2','86','88','84','87','85',86),(55,'Gautam Bishnoi','Bikaner',356,'B.Tech','CSE1','71','74','69','72','70',71),(56,'Preeti Mukherjee','Howrah',445,'B.Tech','CSE2','89','91','87','90','88',89),(57,'Vivek Chawla','Panipat',376,'B.Tech','CSE1','75','78','73','76','74',75),(58,'Garima Solanki','Kota',470,'B.Tech','CSE2','94','96','92','95','93',94),(59,'Alok Bhatt','Nainital',346,'B.Tech','CSE1','69','72','67','70','68',69),(60,'Tanvi Prabhakar','Vijayawada',410,'B.Tech','CSE2','82','84','80','83','81',82),(61,'Rajat Sinha','Dhanbad',386,'B.Tech','CSE1','77','80','75','78','76',77),(62,'Charu Rastogi','Bareilly',420,'B.Tech','CSE2','84','86','82','85','83',84),(63,'Jayesh Dave','Rajkot',351,'B.Tech','CSE1','70','73','68','71','69',70),(64,'Shreya Gowda','Mysore',450,'B.Tech','CSE2','90','92','88','91','89',90),(65,'Mayank Biswas','Asansol',326,'B.Tech','CSE1','65','68','63','66','64',65),(66,'Nidhi Bhardwaj','Meerut',440,'B.Tech','CSE2','88','90','86','89','87',88),(67,'Parth Sarathi','Cuttack',405,'B.Tech','CSE1','81','83','79','82','80',81),(68,'Komal Saluja','Rohtak',381,'B.Tech','CSE2','76','79','74','77','75',76),(69,'Rohit Negi','Dehradun',415,'B.Tech','CSE1','83','85','81','84','82',83),(70,'Divya Subhash','Madurai',460,'B.Tech','CSE2','92','94','90','93','91',92),(71,'Ashish Saxena','Moradabad',336,'B.Tech','CSE1','67','70','65','68','66',67),(72,'Meghna Naidu','Visakhapatnam',445,'B.Tech','CSE2','89','91','87','90','88',89),(73,'Saurabh Shukla','Gorakhpur',366,'B.Tech','CSE1','73','76','71','74','72',73),(74,'Urvi Patel','Gandhinagar',475,'B.Tech','CSE2','95','97','93','96','94',95),(75,'Tushar Ahuja','Sonipat',390,'B.Tech','CSE1','78','80','76','79','77',78),(76,'Bhumika Thapa','Gangtok',425,'B.Tech','CSE2','85','87','83','86','84',85),(77,'Sagar Kashyap','Muzaffarpur',321,'B.Tech','CSE1','64','67','62','65','63',64),(78,'Anjali Sonawane','Solapur',410,'B.Tech','CSE2','82','84','80','83','81',82),(79,'Hemant Bisht','Haldwani',385,'B.Tech','CSE1','77','79','75','78','76',77),(80,'Ruchika Varma','Raipur',450,'B.Tech','CSE2','90','92','88','91','89',90);
/*!40000 ALTER TABLE `btech_cse` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `career_skills`
--

DROP TABLE IF EXISTS `career_skills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `career_skills` (
  `career_skill_id` int(11) NOT NULL AUTO_INCREMENT,
  `career_id` int(11) NOT NULL,
  `skill_id` int(11) NOT NULL,
  `required_level` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`career_skill_id`),
  KEY `career_id` (`career_id`),
  KEY `skill_id` (`skill_id`),
  CONSTRAINT `career_skills_ibfk_1` FOREIGN KEY (`career_id`) REFERENCES `careers` (`career_id`),
  CONSTRAINT `career_skills_ibfk_2` FOREIGN KEY (`skill_id`) REFERENCES `skills` (`skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `career_skills`
--

LOCK TABLES `career_skills` WRITE;
/*!40000 ALTER TABLE `career_skills` DISABLE KEYS */;
INSERT INTO `career_skills` VALUES (1,1,2,'Intermediate'),(2,1,3,'Intermediate'),(3,1,4,'Intermediate'),(4,3,4,'Intermediate'),(5,4,4,'Intermediate'),(6,6,4,'Intermediate'),(7,2,5,'Intermediate'),(8,2,7,'Intermediate'),(9,2,8,'Intermediate'),(10,2,9,'Intermediate'),(11,2,10,'Intermediate'),(12,5,12,'Intermediate'),(13,3,13,'Intermediate'),(14,5,13,'Intermediate'),(15,5,15,'Intermediate'),(16,1,16,'Intermediate'),(17,4,16,'Intermediate'),(18,1,17,'Intermediate'),(19,1,18,'Intermediate'),(20,5,19,'Intermediate'),(21,6,20,'Intermediate'),(22,6,21,'Intermediate'),(23,1,22,'Intermediate'),(24,2,22,'Intermediate'),(25,5,24,'Intermediate'),(26,6,24,'Intermediate'),(27,4,25,'Intermediate'),(28,3,27,'Intermediate'),(29,3,28,'Intermediate'),(30,3,29,'Intermediate'),(31,4,29,'Intermediate'),(32,4,30,'Intermediate');
/*!40000 ALTER TABLE `career_skills` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `careers`
--

DROP TABLE IF EXISTS `careers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `careers` (
  `career_id` int(11) NOT NULL AUTO_INCREMENT,
  `career_name` varchar(100) NOT NULL,
  `career_description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`career_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `careers`
--

LOCK TABLES `careers` WRITE;
/*!40000 ALTER TABLE `careers` DISABLE KEYS */;
INSERT INTO `careers` VALUES (1,'Software Developer','Develops software applications using programming languages and algorithms'),(2,'Web Developer','Creates and maintains websites and web applications'),(3,'Data Analyst','Analyzes data to generate useful insights and reports'),(4,'AI/ML Engineer','Develops artificial intelligence and machine learning solutions'),(5,'Database Administrator','Manages, maintains and secures database systems'),(6,'Cybersecurity Analyst','Protects computer systems and networks from cyber threats');
/*!40000 ALTER TABLE `careers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `recommendations`
--

DROP TABLE IF EXISTS `recommendations`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `recommendations` (
  `recommendation_id` int(11) NOT NULL AUTO_INCREMENT,
  `student_id` int(11) NOT NULL,
  `skill_id` int(11) NOT NULL,
  `recommendation_text` varchar(255) DEFAULT NULL,
  `status` varchar(30) DEFAULT 'Pending',
  `career_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`recommendation_id`),
  KEY `student_id` (`student_id`),
  KEY `skill_id` (`skill_id`),
  CONSTRAINT `recommendations_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `btech_cse` (`student_id`),
  CONSTRAINT `recommendations_ibfk_2` FOREIGN KEY (`skill_id`) REFERENCES `skills` (`skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `recommendations`
--

LOCK TABLES `recommendations` WRITE;
/*!40000 ALTER TABLE `recommendations` DISABLE KEYS */;
INSERT INTO `recommendations` VALUES (1,1,2,'Learn C++ to prepare for a Software Developer career','Completed',NULL),(2,1,16,'Learn Data Structures to prepare for a Software Developer career','Completed',NULL),(3,1,17,'Learn Algorithms to prepare for a Software Developer career','Pending',NULL),(4,1,18,'Learn OOP to prepare for a Software Developer career','Pending',NULL),(5,1,22,'Learn Git to prepare for a Software Developer career','Pending',NULL),(8,2,2,'Learn C++ for your selected career','Pending',NULL),(9,2,3,'Learn Java for your selected career','Pending',NULL),(10,2,4,'Learn Python for your selected career','Pending',NULL),(11,2,16,'Learn Data Structures for your selected career','Pending',NULL),(12,2,17,'Learn Algorithms for your selected career','Pending',NULL),(13,2,18,'Learn OOP for your selected career','Pending',NULL),(14,2,22,'Learn Git for your selected career','Pending',NULL),(15,1,13,'Learn SQL for your selected career','Pending',NULL),(16,1,27,'Learn Excel for your selected career','Pending',NULL),(17,1,28,'Learn Power BI for your selected career','Pending',NULL),(18,1,29,'Learn Statistics for your selected career','Pending',NULL),(22,23,2,'Learn C++ for your selected career','Pending',NULL),(23,23,3,'Learn Java for your selected career','Pending',NULL),(24,23,4,'Learn Python for your selected career','Pending',NULL),(25,23,16,'Learn Data Structures for your selected career','Pending',NULL),(26,23,17,'Learn Algorithms for your selected career','Pending',NULL),(27,23,18,'Learn OOP for your selected career','Pending',NULL),(28,23,22,'Learn Git for your selected career','Pending',NULL),(29,4,2,'Learn or improve C++ to meet the requirements for Software Developer','Pending',NULL),(30,4,3,'Learn or improve Java to meet the requirements for Software Developer','Pending',NULL),(31,4,4,'Learn or improve Python to meet the requirements for Software Developer','Pending',NULL),(32,4,16,'Learn or improve Data Structures to meet the requirements for Software Developer','Pending',NULL),(33,4,17,'Learn or improve Algorithms to meet the requirements for Software Developer','Completed',NULL),(34,4,18,'Learn or improve OOP to meet the requirements for Software Developer','Pending',NULL),(35,4,22,'Learn or improve Git to meet the requirements for Software Developer','Pending',NULL);
/*!40000 ALTER TABLE `recommendations` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `skills`
--

DROP TABLE IF EXISTS `skills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `skills` (
  `skill_id` int(11) NOT NULL AUTO_INCREMENT,
  `skill_name` varchar(100) NOT NULL,
  `skill_category` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `skills`
--

LOCK TABLES `skills` WRITE;
/*!40000 ALTER TABLE `skills` DISABLE KEYS */;
INSERT INTO `skills` VALUES (1,'C','Programming'),(2,'C++','Programming'),(3,'Java','Programming'),(4,'Python','Programming'),(5,'JavaScript','Programming'),(6,'PHP','Programming'),(7,'HTML','Web Development'),(8,'CSS','Web Development'),(9,'React','Web Development'),(10,'Node.js','Web Development'),(11,'Flask','Web Development'),(12,'MySQL','Database'),(13,'SQL','Database'),(14,'MongoDB','Database'),(15,'PostgreSQL','Database'),(16,'Data Structures','Computer Science'),(17,'Algorithms','Computer Science'),(18,'OOP','Computer Science'),(19,'DBMS','Computer Science'),(20,'Operating Systems','Computer Science'),(21,'Computer Networks','Computer Science'),(22,'Git','Tools'),(23,'GitHub','Tools'),(24,'Linux','Tools'),(25,'Machine Learning','Data Science'),(26,'Data Analysis','Data Science'),(27,'Excel','Data Analytics'),(28,'Power BI','Data Analytics'),(29,'Statistics','Data Science'),(30,'Mathematics','Fundamentals');
/*!40000 ALTER TABLE `skills` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student_skills`
--

DROP TABLE IF EXISTS `student_skills`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `student_skills` (
  `student_skill_id` int(11) NOT NULL AUTO_INCREMENT,
  `student_id` int(11) NOT NULL,
  `skill_id` int(11) NOT NULL,
  `proficiency` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`student_skill_id`),
  KEY `student_id` (`student_id`),
  KEY `skill_id` (`skill_id`),
  CONSTRAINT `student_skills_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `btech_cse` (`student_id`),
  CONSTRAINT `student_skills_ibfk_2` FOREIGN KEY (`skill_id`) REFERENCES `skills` (`skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student_skills`
--

LOCK TABLES `student_skills` WRITE;
/*!40000 ALTER TABLE `student_skills` DISABLE KEYS */;
INSERT INTO `student_skills` VALUES (1,1,3,'Intermediate'),(2,1,4,'Intermediate'),(3,1,12,'Intermediate');
/*!40000 ALTER TABLE `student_skills` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-30 21:32:13
