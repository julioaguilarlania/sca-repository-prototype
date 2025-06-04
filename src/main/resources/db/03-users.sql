INSERT INTO role(name,description) VALUES ('ADMIN','Technical Administrator');
INSERT INTO role(name,description) VALUES ('SCA_STAFF','SCA Personnel');
INSERT INTO role(name,description) VALUES ('APPLICATION','Cupping Application');
INSERT INTO role(name,description) VALUES ('RESEARCHER','Researcher in field related to the coffee community');
INSERT INTO role(name,description) VALUES ('ANONYMOUS', 'User associated with operations');
INSERT INTO role(name,description) VALUES ('SYSTEM','System operations');

INSERT INTO user_access(uid_user,name,email,status,access_key,role_name) 
	VALUES(gen_random_uuid(),'admin','admin_repository@sca.cofee','ACTIVE','HASH','ADMIN');


