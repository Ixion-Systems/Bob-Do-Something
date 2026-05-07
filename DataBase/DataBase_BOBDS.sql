CREATE DATABASE IF NOT EXISTS BOBDS;

USE BOBDS;

CREATE TABLE IF NOT EXISTS Estado(
	IDEstado INT PRIMARY KEY AUTO_INCREMENT,
	Nombre VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS Unidades(
	IDModelo INT primary key,
	Nombre VARCHAR(50),
	Descripcion VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS Ordenes(
	IDOrden INT PRIMARY KEY AUTO_INCREMENT,
	Orden VARCHAR(150),
	Anotaciones VARCHAR(250)
);

CREATE TABLE IF NOT EXISTS Usuario(
	IDUsuario INT PRIMARY KEY AUTO_INCREMENT,
	NombreUsuario VARCHAR(50),
	Contraseña VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS Logs(
	IDLog INT PRIMARY KEY AUTO_INCREMENT,
	Descripcion Varchar(100),
	NombreProcedure VARCHAR(100),
	fecha date
);

CREATE TABLE IF NOT EXISTS Gravedad(
	IDGravedad INT PRIMARY KEY AUTO_INCREMENT,
	Descripcion VARCHAR(150),
	Valor int
);

CREATE TABLE IF NOT EXISTS UsuarioUnidades(
	IDUsuario INT,
	IDModelo INT,
	PRIMARY KEY(IDUsuario, IDModelo),
	CONSTRAINT FK_UsuarioUnidades_Us FOREIGN KEY(IDUsuario) REFERENCES Usuario(IDUsuario),
	CONSTRAINT FK_UsuarioUnidades_Uni FOREIGN KEY(IDModelo) REFERENCES Unidades(IDModelo)
);

CREATE TABLE IF NOT EXISTS UnidadesEstado(
	IDModelo INT,
	IDEstado INT,
	PRIMARY KEY(IDEstado, IDModelo),
	CONSTRAINT FK_UnidadesEstado_Es FOREIGN KEY(IDEstado) REFERENCES Estado(IDEstado),
	CONSTRAINT FK_UnidadesEstado_Uni FOREIGN KEY(IDModelo) REFERENCES Unidades(IDModelo)
);

CREATE TABLE IF NOT EXISTS OrdenUnidad(
	IDModelo INT,
	IDOrden INT,
	PRIMARY KEY(IDOrden, IDModelo),
	CONSTRAINT FK_OrdenUnidad_Es FOREIGN KEY(IDOrden) REFERENCES Ordenes(IDOrden),
	CONSTRAINT FK_OrdenUnidad_Uni FOREIGN KEY(IDModelo) REFERENCES Unidades(IDModelo)
);

CREATE TABLE IF NOT EXISTS LogsGravedad(
	IDLog INT,
	IDGravedad INT,
	PRIMARY KEY(IDLog, IDGravedad),
	CONSTRAINT FK_LogsGravedad_Log FOREIGN KEY(IDLog) REFERENCES Logs(IDLog),
	CONSTRAINT FK_LogsGravedad_Grav FOREIGN KEY(IDGravedad) REFERENCES Gravedad(IDGravedad)
);

CREATE TABLE IF NOT EXISTS LogsUsuario(
	IDLog INT,
	IDUsuario INT,
	PRIMARY KEY(IDLog, IDUsuario),
	CONSTRAINT FK_LogsUsuario_Log FOREIGN KEY(IDLog) REFERENCES Logs(IDLog),
	CONSTRAINT FK_LogsUsuario_Grav FOREIGN KEY(IDUsuario) REFERENCES Usuario(IDUsuario)
);


insert into gravedad (Descripcion,Valor )
values("Insercion",2);

insert into gravedad (Descripcion,Valor )
values("Actualizacion",1);

insert into gravedad (Descripcion,Valor )
values("Inicio de sesion",1);

insert into gravedad (Descripcion,Valor )
values("Lectura/Select",1);

insert into gravedad (Descripcion,Valor )
values("Eliminacion",3);


insert into estado(Nombre)
values("Activo");

insert into estado(Nombre)
values("Inactivo");
