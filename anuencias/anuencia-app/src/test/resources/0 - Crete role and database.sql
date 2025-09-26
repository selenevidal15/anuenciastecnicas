--Creacion de usuario y bd.
CREATE USER appanuencias WITH
  LOGIN
  SUPERUSER
  INHERIT
  CREATEDB
  CREATEROLE
  REPLICATION
  PASSWORD 'An3n3n7n8';
  
CREATE DATABASE anuencia_dev OWNER appanuencias;

CREATE EXTENSION dblink;