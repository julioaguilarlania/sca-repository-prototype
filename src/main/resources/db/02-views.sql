/* Create Views */

CREATE VIEW vw_affective_assessment AS
SELECT
   a.uid_assessment
  ,a.score 
  ,c.name as cupper_name
  ,a.has_defect_moldy
  ,a.has_defect_phenolic
  ,a.has_defect_potato
  ,COALESCE(z.num_defects_cups,0) as num_defects_cups
  ,COALESCE(z.num_non_uniforms_cups,0) as num_non_uniform_cups
  ,v.fragrance
  ,v.aroma
  ,v.flavor
  ,v.aftertaste
  ,v.acidity
  ,v.sweetness
  ,v.mouthfeel
  ,v.overall 
  ,w.sensory_description
FROM assessment_affective a 
	INNER JOIN cupper c on c.uid_cupper=a.uid_cupper	
	LEFT JOIN ( SELECT x.uid_assessment
					,COUNT (CASE WHEN x.has_defective  THEN 1 END) as  num_defects_cups
					,COUNT (CASE WHEN x.is_non_uniform THEN 1 END) as  num_non_uniforms_cups
				 FROM affective_defect x
				 GROUP BY x.uid_assessment ) as z ON z.uid_assessment=a.uid_assessment
	INNER JOIN ( SELECT y.uid_assessment,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Fragrance'), 0) AS Fragrance,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Aroma'), 0) AS Aroma,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Flavor'), 0) AS Flavor,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Aftertaste'), 0) AS Aftertaste,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Acidity'), 0) AS Acidity,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Sweetness'), 0) AS Sweetness,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Mouthfeel'), 0) AS Mouthfeel,
					  COALESCE(MAX(impression_of_quality) FILTER ( WHERE sensory_name = 'Overall'), 0) AS Overall
				FROM affective_values y
				GROUP BY y.uid_assessment) as v  on v.uid_assessment=a.uid_assessment
	LEFT JOIN (SELECT
  					aa.uid_assessment
  					,json_object_agg(distinct ss.sections, dd.comments) AS "sensory_description"
				FROM assessment_affective aa 
					INNER JOIN affective_values bb on aa.uid_assessment=bb.uid_assessment
					INNER JOIN sensory_attribute ss on ss.name=bb.sensory_name	
					LEFT JOIN affective_description dd on bb.description_id=dd.description_id
				WHERE 
					ss.is_affective=true	
					and dd.comments is not null
				GROUP BY aa.uid_assessment) as w ON w.uid_assessment=a.uid_assessment
ORDER BY a.uid_assessment, c.uid_cupper
;


CREATE VIEW vw_cata_descriptive AS
		SELECT
  			aa.uid_assessment
			,dd.category  					
			,string_agg(dd.descriptor, ', ' order by  dd.display_order asc) as CATA_descriptor
		FROM assessment_descriptive aa 
			INNER JOIN descriptive_cata bb on aa.uid_assessment=bb.uid_assessment					
			LEFT JOIN cata_descriptor dd on bb.cata_id=dd.cata_id		
			INNER JOIN sensory_attribute s ON s.name=dd.sensory_name	
		GROUP BY aa.uid_assessment,dd.category,s.display_order
		ORDER BY s.display_order
;


CREATE VIEW vw_descriptive_assessment AS
SELECT
   a.uid_assessment
  ,a.assessment_date
  ,a.assessment_type
  ,c.name as cupper_name
  ,a.purpose
  ,a.additional_info
  ,v.fragrance
  ,v.aroma
  ,v.flavor
  ,v.aftertaste
  ,v.acidity
  ,v.sweetness
  ,v.mouthfeel 
  ,w.elicited_descriptor
FROM assessment_descriptive a 
	INNER JOIN cupper c on c.uid_cupper=a.uid_cupper		
	INNER JOIN ( SELECT y.uid_assessment,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Fragrance'), 0) AS Fragrance,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Aroma'), 0) AS Aroma,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Flavor'), 0) AS Flavor,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Aftertaste'), 0) AS Aftertaste,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Acidity'), 0) AS Acidity,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Sweetness'), 0) AS Sweetness,
					  COALESCE(MAX(intensity) FILTER ( WHERE sensory_name = 'Mouthfeel'), 0) AS Mouthfeel					 
				FROM descriptive_values y
				GROUP BY y.uid_assessment) as v  on v.uid_assessment=a.uid_assessment
	LEFT JOIN (SELECT
  					aa.uid_assessment
  					,json_object_agg(distinct ss.sections, dd.descriptor) AS "elicited_descriptor"
				FROM assessment_descriptive aa 
					INNER JOIN descriptive_values bb on aa.uid_assessment=bb.uid_assessment
					INNER JOIN sensory_attribute ss on ss.name=bb.sensory_name	
					LEFT JOIN elicited_descriptor dd on bb.elicited_id=dd.elicited_id
				WHERE 
					ss.is_descriptive=true	
					and dd.descriptor is not null
				GROUP BY aa.uid_assessment) as w ON w.uid_assessment=a.uid_assessment
ORDER BY a.uid_assessment, c.uid_cupper;
;


