-- One database and one owner per service, so each can later move to its own server.
-- Local development credentials only.

CREATE USER identity_service WITH PASSWORD 'identity_service';
CREATE DATABASE identity_service OWNER identity_service;
ALTER DATABASE identity_service SET timezone TO 'UTC';

CREATE USER content_service WITH PASSWORD 'content_service';
CREATE DATABASE content_service OWNER content_service;
ALTER DATABASE content_service SET timezone TO 'UTC';
