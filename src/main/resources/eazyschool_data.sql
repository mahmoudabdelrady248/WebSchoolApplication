use eazyschool;

insert into holidays (day,reason,type,created_at,created_by) values(' Jan 1','New Year''s Day','FESTIVAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Oct 31','Halloween','FESTIVAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Nov 24','Thanksgiving Day','FESTIVAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Dec 25','Christmas','FESTIVAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Jan 17','Martin Luther Jr. King Day','FEDERAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' July 14','Independence Day','FEDERAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Sep 5','Labor Day','FEDERAL',NOW(),'DBA');
insert into holidays (day,reason,type,created_at,created_by) values(' Nov 11','Veterans Day','FEDERAL',NOW(),'DBA');

insert into roles (role_name,created_at,created_by) values('ADMIN',NOW(),'DBA');
insert into roles (role_name,created_at,created_by) values('STUDENT',NOW(),'DBA');

insert into person(created_at,created_by,email,name,mobile_number,pwd,role_id) values(NOW(),'DBA','admin@gmail.com','Admin','1208481740','$2a$12$OeyI9vfQUYkDxZPfC2bj0.M3940htZ.WVj1FKLCqcVBTERKPWg10y',1);

INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Adam','2176436587','zadam@gmail.com','Regarding a job','Wanted to join as teacher','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Zara','3412654387','zarabaig@hotmail.com','Course Admission','Wanted to join a course','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Marques','8547643673','kmarques@yahoo.com','Course Review','Review of Development course','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Shyam','4365328776','gshyam@gmail.com','Admission Query','Need to talk about admission','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('John','5465765453','doejohn@gmail.com','Holiday Query','Query on upcoming holidays','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Taniya Bell','3987463827','belltaniya@gmail.com','Child Scholarship','Can my child get scholarship?','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Willie Lara','4568764801','476lara@gmail.com','Need Admission','My son need an admission','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Jonathan Parsons','4321768902','jonathan.parsons@gmail.com','Course feedback','Music course is good','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Cloe Rubio','9854438719','rubio987@gmail.com','Correct Date of Birth','My Child DOB needs to be corrected','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Camilla Stein','6545433254','camillas@gmail.com','Transport Query','Is Transport provided?','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Lizeth Gross','4678783434','grossliz@yahoo.com','Progress report','Please send progress report','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Yael Howe','1243563254','howeyael@gmail.com','Certificate Query','Need Certificate hard copy','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Ian Moreno','2312231223','moreno.ian@gmail.com','Food feedback','Food quality can be improved','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Desirae Ibarra','3445235667','ibarrades@gmail.com','Traffic Complaint','Traffic around school can be controlled','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Oswaldo Jarvis','4556121265','jarvissmile@hotmail.com','Study Tour','Study tour details needed','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Miah Perkins','2367784512','perkinsmiah@hotmail.com','Vaccination Support','Vaccination center in the school','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Zion Bolton','8990678900','boltzion@gmail.com','Course fees','Pls share fees of music course','Open',NOW(),'DBA');
INSERT INTO contact_msg (name,mobile_num,email,subject,message,status,created_at, created_by)
  VALUES ('Dominik Tanner','4556127834','tannerdominik@gmail.com','Games schedule','Provide Summer games schedule','Open',NOW(),'DBA');