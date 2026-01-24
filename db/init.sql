--
-- PostgreSQL database dump
--

\restrict hfsg5JqdGozXihjG2fZME4t1C9Bt4dEgMWyz4WHuUnSI8IhARWPk1pSoT5NxerW

-- Dumped from database version 18.0
-- Dumped by pg_dump version 18.1

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: Classroom; Type: TABLE; Schema: public; Owner: classtrack
--

CREATE TABLE public."Classroom" (
    "Classroom_id" character varying NOT NULL,
    "Facilities" text,
    "Location" text NOT NULL,
    "Description" text,
    "Type" text NOT NULL,
    "Capacity" bigint NOT NULL
);


ALTER TABLE public."Classroom" OWNER TO classtrack;

--
-- Name: Departments; Type: TABLE; Schema: public; Owner: AkioA
--

CREATE TABLE public."Departments" (
    "Dpt_id" character varying NOT NULL,
    "Class" text NOT NULL,
    "Division" text NOT NULL,
    "Subject" text NOT NULL,
    "Staff_id" character varying NOT NULL,
    "Dpt_name" text NOT NULL
);


ALTER TABLE public."Departments" OWNER TO "AkioA";

--
-- Name: Establishments; Type: TABLE; Schema: public; Owner: AkioA
--

CREATE TABLE public."Establishments" (
    "Type" text NOT NULL
);


ALTER TABLE public."Establishments" OWNER TO "AkioA";

--
-- Name: Schedule; Type: TABLE; Schema: public; Owner: AkioA
--

CREATE TABLE public."Schedule" (
    "Staff_id" character varying NOT NULL,
    "Date" date NOT NULL,
    "Start_Time" time without time zone NOT NULL,
    "End_Time" time without time zone NOT NULL,
    "Subject" character varying NOT NULL,
    "Description" text,
    "Classroom_id" character varying NOT NULL,
    "Division" text NOT NULL,
    "Class" text NOT NULL
);


ALTER TABLE public."Schedule" OWNER TO "AkioA";

--
-- Name: Staff_Member; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Staff_Member" (
    "Staff_id" character varying NOT NULL,
    "Name" text NOT NULL,
    "Password" text NOT NULL,
    "Role" text NOT NULL,
    "Date_of_Birth" date NOT NULL,
    "Address" text NOT NULL,
    "Salary" money NOT NULL,
    "Date_of_Joining" date NOT NULL,
    "Education" text NOT NULL,
    "Gender" "char" NOT NULL,
    "Mail" text NOT NULL,
    "Contact" numeric NOT NULL,
    CONSTRAINT "Staff_Member_Gender_check" CHECK (("Gender" = ANY (ARRAY['m'::"char", 'f'::"char", 'o'::"char"])))
);


ALTER TABLE public."Staff_Member" OWNER TO postgres;

--
-- Name: Staff_Roles; Type: TABLE; Schema: public; Owner: AkioA
--

CREATE TABLE public."Staff_Roles" (
    "Role" text NOT NULL
);


ALTER TABLE public."Staff_Roles" OWNER TO "AkioA";

--
-- Name: TimeTable; Type: TABLE; Schema: public; Owner: AkioA
--

CREATE TABLE public."TimeTable" (
    "Staff_id" character varying NOT NULL,
    "Day" text NOT NULL,
    "Start_Time" time without time zone NOT NULL,
    "End_Time" time without time zone NOT NULL,
    "Subject" text NOT NULL,
    "Classroom_id" character varying NOT NULL,
    CONSTRAINT "TimeTable_Day_check" CHECK (("Day" = ANY (ARRAY['Monday'::text, 'Tuesday'::text, 'Wednesday'::text, 'Thursday'::text, 'Friday'::text, 'Saturday'::text])))
);


ALTER TABLE public."TimeTable" OWNER TO "AkioA";

--
-- Data for Name: Classroom; Type: TABLE DATA; Schema: public; Owner: classtrack
--

COPY public."Classroom" ("Classroom_id", "Facilities", "Location", "Description", "Type", "Capacity") FROM stdin;
A4	Black Board	Ground Floor	Updated	Classroom	50
A3	Black Board	Ground Floor	Updated	Classroom	50
A11	Black Board	Ground Floor	Updated	Classroom	50
A2	Black Board	Ground Floor	Fan not working	Classroom	50
A1	Black Board,Projector	Ground Floor	Projector not working	Classroom	60
A5	Black Board	Ground Floor		Classroom	50
A7	Black Board	Ground Floor		Classroom	50
A8	Black Board	Ground Floor		Classroom	50
A9	Black Board	Ground Floor		Classroom	50
A10	Black Board	Ground Floor		Classroom	50
A6	Black Board	Ground Floor	Working on Projector	Classroom	50
L1	Projector, Black Board	Ground Floor		Laboratory	30
L2	Projector, Black Board	1st Floor		Laboratory	30
H1	Mikes, Speakers, Projector, Smart Screen	Ground Floor		Hall	250
\.


--
-- Data for Name: Departments; Type: TABLE DATA; Schema: public; Owner: AkioA
--

COPY public."Departments" ("Dpt_id", "Class", "Division", "Subject", "Staff_id", "Dpt_name") FROM stdin;
\.


--
-- Data for Name: Establishments; Type: TABLE DATA; Schema: public; Owner: AkioA
--

COPY public."Establishments" ("Type") FROM stdin;
Classroom
Hall
Laboratory
\.


--
-- Data for Name: Schedule; Type: TABLE DATA; Schema: public; Owner: AkioA
--

COPY public."Schedule" ("Staff_id", "Date", "Start_Time", "End_Time", "Subject", "Description", "Classroom_id", "Division", "Class") FROM stdin;
01	2025-01-13	19:19:29.64347	19:19:29.64347	Maths		A1	A	FY
01	2025-01-14	21:51:16.933826	22:51:16.933826	Computer	Testing	A1	A	TYBCA
01	2025-01-14	11:55:43.280003	12:55:43.280003	Computer	Testing	A1	A	TYBCA
01	2025-01-15	12:01:19.188618	13:01:19.188618	Computer	Testing	A1	A	TYBCA
01	2025-01-15	12:02:00.53639	13:02:00.53639	Networking	Testing	A1	A	TYBCA
01	2025-01-20	13:36:44	13:36:44			A4		
01	2025-01-20	16:41:01	16:41:01			A4		
01	2025-01-20	16:46:02	17:46:02	eafw	cvz	A4	wfw	D
01	2025-01-20	18:18:49	19:18:49	Cloud Computing	Chapter 1	A3	A	TYBCA
01	2025-01-20	19:18:49	18:18:49	fjdkls	dfjaklsf	A5	ajdsk;lf	jadskl
01	2025-01-20	20:37:00	20:37:00	Social Studies	Nothing imp	A7	B	TYBCA
01	2025-01-20	20:37:00	21:37:00	jfadsl	jadkls;f	A7	jadsk;l	ajsld
01	2025-01-20	20:37:00	20:37:00	asdf	adf	A7	fads	das
01	2025-01-20	21:30:00	21:30:00	jdklfas	jdklasf	A7	jfkla;ds	jdfla
01	2025-01-20	21:39:00	21:39:00	Cloud Computing	Chapter 2 Finished	A1	A	TYBCA
01	2025-01-20	21:39:00	21:39:00	fdas	fadf	A1	fads	fasf
01	2025-01-20	21:39:00	22:39:00	fdas	fadf	A1	fads	fasf
01	2025-01-20	21:39:00	22:39:00	fdas	fadf	A1	fads	fasf
01	2025-01-20	21:39:00	22:39:00	fdas	fadf	A1	fads	fasf
01	2025-01-20	21:39:00	22:39:00	fdas	fadf	A1	fads	fasf
01	2025-01-20	21:39:00	21:39:00	fdas	feawe	A1	fdsa	fas
01	2025-01-20	21:39:00	21:39:00	cvxzv	erqw	A1	fasvzcvz	dfa
01	2025-01-20	21:43:00	22:43:00	vcx	efaw	A10	fas	fasf
01	2025-01-20	21:43:00	22:43:00	vcx	efaw	A10	fas	fasf
01	2025-01-20	21:43:00	21:43:00	daf	dfa	A10	fdsaf	fa
01	2025-01-20	22:47:00	23:47:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-20	22:47:00	22:57:00	f	f	A10	f	f
01	2025-01-21	15:27:00	15:27:00	why 	do it	A3	world	hello
01	2025-01-21	15:27:00	16:27:00	why 	do it	A3	world	hello
01	2025-01-21	16:37:00	16:37:00	jdksla;f	jdfkls;a	A3	jkldafs	jkdsla
01	2025-01-21	22:43:00	22:45:00	cvmlzn	askjfl;	A3	ewoji	jkldfas
01	2025-01-22	20:12:00	20:30:00	CS	DEMONSTRASTION	A11	A	TYBCA
01	2025-01-22	21:12:00	22:12:00	CS	PRESENTATION	A4	A	TYBCA
01	2025-01-26	22:07:00	23:07:00	svrs	,ih.kjgfhmf	H1	hgmjhm	hnh
01	2025-01-28	12:45:00	13:45:00	DBMS	Chapter 4 finished	A3	A	TYBCA
02	2025-02-14	22:34:00	23:34:00	jdlk;sa	jklsdf	A4	JDKLA	jfds
02	2025-02-15	10:58:00	11:58:00	jdskla	djfskl	A3	jdsfl	jfdlas;j
02	2025-02-28	14:03:00	15:03:00	Maths	Chapter 1 finish	A10	A	TYBCA
02	2025-03-01	12:22:00	12:22:00	jfseld	jwfioef	A10	A	BCA 
02	2025-03-01	13:22:00	14:22:00	fjkdlsa	jklj	A11	fkjle	jjfdskl
02	2025-03-03	14:08:00	15:08:00	Maths	Chapter 3 complete	A1	A	BCA(SCI)
02	2025-03-03	16:17:00	17:17:00	dskl	kjdslf	A1	dskjl	jdsl
02	2025-03-05	10:03:00	11:03:00	Cloud Computing	Chapter 5 finish	A1	A	TYBCA
02	2025-03-05	10:16:00	11:16:00	Android	Chapter 5 Finished	A3	A	TYBCA
02	2025-03-18	20:30:00	21:30:00	Cloud Computing	Chapter 4 Finished	A2	A	TY BCA
02	2025-03-18	09:30:00	10:30:00	Maths	Chapter 3 Finished	A2	A	FY BCA
02	2025-03-18	08:30:00	09:30:00	Cloud Computing	Chapter 4 Finished	A2	A	TY BCA
02	2025-03-18	11:30:00	12:30:00	Maths	Chapter 3 Finished	A2	B	FY BCA
02	2025-03-17	23:03:00	23:30:00	Project Presentation	Please pass me Maam	A6	Mix	TY BCA
02	2027-03-11	00:06:00	13:06:00	Don't know	Don't Know	A6	Don't know	Don't know
02	2025-03-18	12:30:00	14:00:00	Project Presentation	Project Submitted	A1	A	TY BCA
01	2025-03-18	12:13:00	13:13:00	Php	Chapter 4 finished	A1	A	SY BCA
02	2025-03-18	13:15:00	13:18:00	Cloud Computing		A2	A	SY BCA
01	2025-10-06	00:01:00	01:01:00	FEM	Chapter 1 complete	A1	D4A	EXTC
\.


--
-- Data for Name: Staff_Member; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Staff_Member" ("Staff_id", "Name", "Password", "Role", "Date_of_Birth", "Address", "Salary", "Date_of_Joining", "Education", "Gender", "Mail", "Contact") FROM stdin;
\.


--
-- Data for Name: Staff_Roles; Type: TABLE DATA; Schema: public; Owner: AkioA
--

COPY public."Staff_Roles" ("Role") FROM stdin;
Admin
Teacher
\.


--
-- Data for Name: TimeTable; Type: TABLE DATA; Schema: public; Owner: AkioA
--

COPY public."TimeTable" ("Staff_id", "Day", "Start_Time", "End_Time", "Subject", "Classroom_id") FROM stdin;
02	Wednesday	08:30:00	09:30:00	Maths	A1
02	Wednesday	10:30:00	11:30:00	Cloud Computing	A1
02	Monday	09:30:00	10:30:00	BlockChain Technology	A5
02	Monday	10:30:00	11:30:00	BlockChain Technology	A6
02	Monday	11:30:00	12:30:00	Cloud Computing	A2
02	Tuesday	08:30:00	09:30:00	Cloud Computing	A2
02	Tuesday	09:30:00	10:30:00	Maths	A2
02	Tuesday	11:30:00	12:30:00	Maths	A2
02	Wednesday	08:30:00	09:30:00	Maths	A3
02	Wednesday	09:30:00	10:30:00	Cloud Computing	A6
02	Wednesday	11:30:00	12:30:00	BlockChain Technology	A9
02	Thursday	09:30:00	10:30:00	BlockChain Technology	A1
02	Thursday	10:30:00	11:30:00	Cloud Computing	A3
02	Thursday	11:30:00	12:30:00	Maths	A5
02	Friday	09:30:00	10:30:00	Maths	A5
02	Friday	10:30:00	11:30:00	BlockChain Technology	A6
02	Friday	11:30:00	12:30:00	Cloud Computing	A7
02	Saturday	08:30:00	09:30:00	Cloud Computing	A3
02	Saturday	09:30:00	10:30:00	Cloud Computing	A1
02	Saturday	10:30:00	11:30:00	BlockChain Technology	A10
02	Saturday	11:30:00	12:30:00	Maths	A5
01	Monday	08:30:00	09:30:00	Android Development	A2
02	Monday	08:30:00	09:30:00	Maths	A3
\.


--
-- Name: Departments Departments_pkey; Type: CONSTRAINT; Schema: public; Owner: AkioA
--

ALTER TABLE ONLY public."Departments"
    ADD CONSTRAINT "Departments_pkey" PRIMARY KEY ("Dpt_id");


--
-- Name: Establishments Establishments_Type_key; Type: CONSTRAINT; Schema: public; Owner: AkioA
--

ALTER TABLE ONLY public."Establishments"
    ADD CONSTRAINT "Establishments_Type_key" UNIQUE ("Type");


--
-- Name: Staff_Member Staff_Member_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Staff_Member"
    ADD CONSTRAINT "Staff_Member_pkey" PRIMARY KEY ("Staff_id");


--
-- Name: Staff_Roles Staff_Roles_roles_key; Type: CONSTRAINT; Schema: public; Owner: AkioA
--

ALTER TABLE ONLY public."Staff_Roles"
    ADD CONSTRAINT "Staff_Roles_roles_key" UNIQUE ("Role");


--
-- Name: Classroom classroom_pkey; Type: CONSTRAINT; Schema: public; Owner: classtrack
--

ALTER TABLE ONLY public."Classroom"
    ADD CONSTRAINT classroom_pkey PRIMARY KEY ("Classroom_id");


--
-- Name: Departments Departments_Staff_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: AkioA
--

ALTER TABLE ONLY public."Departments"
    ADD CONSTRAINT "Departments_Staff_id_fkey" FOREIGN KEY ("Staff_id") REFERENCES public."Staff_Member"("Staff_id") ON UPDATE CASCADE ON DELETE CASCADE;


--
-- Name: Classroom Establishments_reference; Type: FK CONSTRAINT; Schema: public; Owner: classtrack
--

ALTER TABLE ONLY public."Classroom"
    ADD CONSTRAINT "Establishments_reference" FOREIGN KEY ("Type") REFERENCES public."Establishments"("Type") ON UPDATE CASCADE ON DELETE CASCADE;


--
-- Name: Staff_Member Role_reference; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Staff_Member"
    ADD CONSTRAINT "Role_reference" FOREIGN KEY ("Role") REFERENCES public."Staff_Roles"("Role") ON UPDATE CASCADE ON DELETE CASCADE;


--
-- Name: TimeTable TimeTable_Classroom_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: AkioA
--

ALTER TABLE ONLY public."TimeTable"
    ADD CONSTRAINT "TimeTable_Classroom_id_fkey" FOREIGN KEY ("Classroom_id") REFERENCES public."Classroom"("Classroom_id");


--
-- PostgreSQL database dump complete
--

\unrestrict hfsg5JqdGozXihjG2fZME4t1C9Bt4dEgMWyz4WHuUnSI8IhARWPk1pSoT5NxerW

