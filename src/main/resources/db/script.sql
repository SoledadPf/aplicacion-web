CREATE DATABASE solicitudesdb;
GO
USE solicitudesdb;
GO

CREATE TABLE Usuarios (
    id INT IDENTITY PRIMARY KEY,
    username NVARCHAR(100) UNIQUE NOT NULL,
    password NVARCHAR(100) NOT NULL
);
GO

CREATE TABLE Solicitudes (
    id INT IDENTITY PRIMARY KEY,
    codigo NVARCHAR(50),
    detalle NVARCHAR(255),
    fechaRegistro DATETIME DEFAULT GETDATE(),
    modificada BIT DEFAULT 0,
    usuario_id INT FOREIGN KEY REFERENCES Usuarios(id)
);
GO

CREATE TABLE SolicitudesEliminadas (
    id INT IDENTITY PRIMARY KEY,
    codigo NVARCHAR(50),
    detalle NVARCHAR(255),
    motivo NVARCHAR(255),
    fechaEliminacion DATETIME DEFAULT GETDATE(),
    usuarioElimina_id INT FOREIGN KEY REFERENCES Usuarios(id)
);
GO

-- Registrar solicitud
CREATE PROCEDURE sp_registrar_solicitud
    @codigo NVARCHAR(50),
    @detalle NVARCHAR(255),
    @usuario_id INT
AS
BEGIN
    INSERT INTO Solicitudes (codigo, detalle, usuario_id)
    VALUES (@codigo, @detalle, @usuario_id)
END
GO

-- Eliminar solicitud
CREATE PROCEDURE sp_eliminar_solicitud
    @id INT,
    @motivo NVARCHAR(255),
    @usuarioElimina_id INT
AS
BEGIN
    DECLARE @codigo NVARCHAR(50), @detalle NVARCHAR(255)
    SELECT @codigo = codigo, @detalle = detalle FROM Solicitudes WHERE id=@id

    INSERT INTO SolicitudesEliminadas (codigo, detalle, motivo, usuarioElimina_id)
    VALUES (@codigo, @detalle, @motivo, @usuarioElimina_id)

    DELETE FROM Solicitudes WHERE id=@id
END
GO
