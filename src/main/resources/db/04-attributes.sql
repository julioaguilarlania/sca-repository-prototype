-- Sensory attributes
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Fragrance',1,true,true,'Fragrance/Aroma');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Aroma',2,true,true,'Fragrance/Aroma');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Flavor',3,true,true,'Flavor/Aftertaste');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Aftertaste',4,true,true,'Flavor/Aftertaste');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Acidity',5,true,true,'Acidity');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Sweetness',6,true,true,'Sweetness');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Mouthfeel',7,true,true,'Mouthfeel');
INSERT INTO sensory_attribute(name,display_order,is_affective,is_descriptive,sections)
	VALUES('Overall',8,true,true,'Overall');

-- CATA (Check ALl That Apply) descriptors
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(1,'Fragrance/Aroma','Floral',1,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(2,'Fragrance/Aroma','Fruity',2,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(3,'Fragrance/Aroma','Berry',3,2);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(4,'Fragrance/Aroma','Dried Fruit',4,2);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(5,'Fragrance/Aroma','Citrus Fruit',5,2);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(6,'Fragrance/Aroma','Sour/Fermented',6,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(7,'Fragrance/Aroma','Sour',7,6);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(8,'Fragrance/Aroma','Fermented',8,6);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(9,'Fragrance/Aroma','Green/Vegetative',9,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(10,'Fragrance/Aroma','Other',10,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(11,'Fragrance/Aroma','Chemical',11,10);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(12,'Fragrance/Aroma','Musty/Earthy',12,10);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(13,'Fragrance/Aroma','Papery',13,10);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(14,'Fragrance/Aroma','Roasted',14,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(15,'Fragrance/Aroma','Nutty/Cocoa',15,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(16,'Fragrance/Aroma','Nutty',16,15);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(17,'Fragrance/Aroma','Cocoa',17,15);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(18,'Fragrance/Aroma','Spicy',18,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(19,'Fragrance/Aroma','Sweet',19,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(20,'Fragrance/Aroma','Vanilla/Vanillin',20,19);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(21,'Fragrance/Aroma','Brown Sugar',21,19);
--
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(22,'Flavor/Aftertaste','Floral',1,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(23,'Flavor/Aftertaste','Fruity',2,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(24,'Flavor/Aftertaste','Berry',3,23);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(25,'Flavor/Aftertaste','Dried Fruit',4,23);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(26,'Flavor/Aftertaste','Citrus Fruit',5,23);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(27,'Flavor/Aftertaste','Sour/Fermented',6,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(28,'Flavor/Aftertaste','Sour',7,27);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(29,'Flavor/Aftertaste','Fermented',8,27);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(30,'Flavor/Aftertaste','Green/Vegetative',9,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(31,'Flavor/Aftertaste','Other',10,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(32,'Flavor/Aftertaste','Chemical',11,31);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(33,'Flavor/Aftertaste','Musty/Earthy',12,31);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(34,'Flavor/Aftertaste','Papery',13,31);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(35,'Flavor/Aftertaste','Roasted',14,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(36,'Flavor/Aftertaste','Nutty/Cocoa',15,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(37,'Flavor/Aftertaste','Nutty',16,36);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(38,'Flavor/Aftertaste','Cocoa',17,36);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(39,'Flavor/Aftertaste','Spicy',18,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(40,'Flavor/Aftertaste','Sweet',19,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(41,'Flavor/Aftertaste','Vanilla/Vanillin',20,40);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(42,'Flavor/Aftertaste','Brown Sugar',21,40);
--
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(43,'Flavor/Aftertaste/Main Tastes','Salty',22,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(44,'Flavor/Aftertaste/Main Tastes','Sour',22,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(45,'Flavor/Aftertaste/Main Tastes','Sweet',22,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(46,'Flavor/Aftertaste/Main Tastes','Bitter',22,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(47,'Flavor/Aftertaste/Main Tastes','Umami',22,NULL);
--
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(48,'Acidity','Dry Acidity(Herby, Grassy, Tart)',1,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(49,'Acidity','Sweet Acidity(Juicy,Fruit-like,Bright)',2,NULL);
--
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(50,'Mouthfeel','Rough(Gritty,Chalky,Sandy)',1,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(51,'Mouthfeel','Oily',2,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(52,'Mouthfeel','Smooth(Velvety,Silky,Syrupy)',3,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(53,'Mouthfeel','Mouth-drying',4,NULL);
INSERT INTO cata_descriptor(cata_id, category, descriptor, display_order,variant_of)
	VALUES(54,'Mouthfeel','Metallic',5,NULL);