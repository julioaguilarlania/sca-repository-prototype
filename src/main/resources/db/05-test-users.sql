INSERT INTO user_access(uid_user,name,email,status,access_key,role_name) 
	VALUES(gen_random_uuid (),'test_sca','test_staff_member@sca.cofee','ACTIVE','HASH','SCA_STAFF');
INSERT INTO user_access(uid_user,name,email,status,access_key,role_name) 
	VALUES(gen_random_uuid (),'test_app','test_app@example.com','ACTIVE','HASH','APPLICATION');
INSERT INTO user_access(uid_user,name,email,status,access_key,role_name) 
	VALUES(gen_random_uuid (),'test_re','test_app@example.com','ACTIVE','HASH','APPLICATION');
