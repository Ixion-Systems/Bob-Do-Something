DELIMITER $$

-- Procedure 1: TraerInfoOrden
create procedure TraerInfoOrden(in Uni_nombre varchar(50), in Us_Nombre Varchar(50))
begin
    DECLARE v_IDUsuario INT;
    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;
    
	select o.Orden, o.Anotaciones from Ordenes o
	join OrdenesUnidad ou on o.IDOrden = ou.IDOrden
	join Unidades u on ou.IDModelo = u.IDModelo
	where u.Nombre = Uni_nombre;
	CALL sp_RegistrarLog('el usuario desea ver la informacion de una orden', 'TraerInfoOrden', v_IDUsuario, 4  -- 4 = select
        );
END $$

-- Procedure 2: InicioSesion
CREATE PROCEDURE InicioSesion(IN Us_NombreUsuario VARCHAR(50), IN Us_Contraseña VARCHAR(30))
BEGIN
    DECLARE v_Count INT;
    DECLARE v_IDUsuario INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT
            'ERROR' AS Estado,
            'Ocurrió un error en la transacción' AS Mensaje;
    END;

    START TRANSACTION;

    SELECT COUNT(*) INTO v_Count
    FROM Usuario
    WHERE NombreUsuario = Us_NombreUsuario
      AND Contraseña = Us_Contraseña;

    IF v_Count > 0 THEN
        select IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_NombreUsuario;
    	select 
            'OK' AS Estado,
            'Inicio de sesión exitoso' AS Mensaje,
            IDUsuario,
            NombreUsuario
        FROM Usuario
        WHERE NombreUsuario = Us_NombreUsuario AND Contraseña = Us_Contraseña;
          CALL sp_RegistrarLog('Se inicio sesion', 'InicioSesion', v_IDUsuario, 3  -- 3 = inicio de sesion
        );
    ELSE
        SELECT
            'FAIL' AS Estado,
            'Usuario o contraseña incorrectos' AS Mensaje;
    END IF;

    COMMIT;
END $$

-- Procedure 3: ListadoOrdenes
create procedure ListadoOrdenes(Uni_Nombre VARCHAR(50), in Us_Nombre Varchar(50))

begin
    DECLARE v_IDUsuario INT;
    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;
    
	select o.IDOrden, o.Orden
	from Ordenes o
	join OrdenUnidad ou on o.IDOrden = ou.IDOrden
	join Unidades u on ou.IDModelo = u.IDModelo
	where u.Nombre = Uni_Nombre
	order by o.IDOrden asc;
	CALL sp_RegistrarLog('El usuario desea ver la lista de las ordenes', 'ListadoOrdenes', v_IDUsuario, 4  -- 4 = Select
        );
END $$

-- Procedure 4: ModificarUnidad
create procedure ModificarUnidad(in Uni_Nombre_Nuevo VARCHAR(50), in Uni_Descripcion_Nuevo VARCHAR(200), in Us_NombreUsuario VARCHAR(50), in Uni_id INT)
begin
	DECLARE v_IDUsuario INT;

	select IDUsuario into v_IDUsuario from usuario u where u.NombreUsuario = Us_NombreUsuario;
	
	if exists(select 1 from UsuarioUnidades where IDUsuario = v_IDUsuario and IDModelo = Uni_id)
	
	then
		update Unidades set Nombre = Uni_Nombre_Nuevo,
							Descripcion = Uni_Descripcion_Nuevo
							where IDModelo = Uni_id;
		SELECT 'OK' AS Estado, 'Unidad actualizada correctamente' AS Mensaje;
		CALL sp_RegistrarLog('El usuario desea modificar una unidad', 'ModificarUnidad', v_IDUsuario, 2  -- 2 = Actualizacion
        );
		commit;
    ELSE
        SELECT 'ERROR' AS Estado, 'No tienes permiso para modificar esta unidad o no existe' AS Mensaje;
		rollback;
    END IF;

END $$

-- Procedure 5: sp_RegistrarLog
CREATE PROCEDURE sp_RegistrarLog(IN p_Descripcion VARCHAR(100),IN p_NombreProcedure VARCHAR(100),IN p_IDUsuario INT,IN p_IDGravedad INT)
BEGIN
    DECLARE v_IDLog INT;

    INSERT INTO Logs (Descripcion, NombreProcedure, fecha)
    VALUES (p_Descripcion, p_NombreProcedure, CURDATE());

    SET v_IDLog = LAST_INSERT_ID();

    INSERT INTO LogsUsuario (IDLog, IDUsuario)
    VALUES (v_IDLog, p_IDUsuario);

    INSERT INTO LogsGravedad (IDLog, IDGravedad)
    VALUES (v_IDLog, p_IDGravedad);

    
END $$

-- Procedure 6: AgregarUnidad
create procedure AgregarUnidad(IN P_Uni_ID INT, IN Us_NombreUsuario VARCHAR(50), IN Uni_Nombre VARCHAR(50), IN Uni_Descripcion VARCHAR(200))
BEGIN
    DECLARE v_IDUsuario INT;
	DECLARE v_IDEstadoInactivo INT;

    -- Buscamos el ID del usuario
    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_NombreUsuario;

    SELECT IDEstado INTO v_IDEstadoInactivo FROM Estado WHERE Nombre = 'Inactivo' LIMIT 1;
    
    IF v_IDUsuario IS NOT NULL THEN
        -- Insertamos el ID manual y los datos
        INSERT INTO Unidades (IDModelo, Nombre, Descripcion) 
        VALUES (P_Uni_ID, Uni_Nombre, Uni_Descripcion);

        -- Relacionamos
        INSERT INTO UsuarioUnidades (IDUsuario, IDModelo) 
        VALUES (v_IDUsuario, P_Uni_ID);
        
        IF v_IDEstadoInactivo IS NOT NULL THEN
            INSERT INTO UnidadesEstado (IDModelo, IDEstado) 
            VALUES (P_Uni_ID, v_IDEstadoInactivo);
        end if;
        CALL sp_RegistrarLog('Se agrego una unidad', 'AgregarUnidad', v_IDUsuario, 1  -- 1 = insercion
        );

        SELECT 'OK' AS Estado, 'Unidad creada' AS Mensaje;
        commit;
    ELSE
        SELECT 'FAIL' AS Estado, 'Usuario no encontrado' AS Mensaje;
        rollback;
    END IF;
END $$

-- Procedure 7: AgregarOrden

CREATE PROCEDURE AgregarOrden(IN Uni_ID INT, IN O_Orden VARCHAR(250), IN O_Anotaciones VARCHAR(150), IN Us_Nombre VARCHAR(50))

BEGIN
    DECLARE v_idOrdenNueva INT;
    DECLARE v_idEstadoActual INT;
    DECLARE v_IDUsuario INT;

-- 1. Buscamos al usuario

    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre LIMIT 1;

    -- 2. Buscamos el estado (SI ESTO DA NULL, ES EL PROBLEMA)

    SELECT IDEstado INTO v_idEstadoActual FROM UnidadesEstado WHERE IDModelo = Uni_ID LIMIT 1;

    -- Validaciones de seguridad

    IF v_IDUsuario IS NULL THEN
        SELECT 'ERROR' AS Estado, 'Usuario no encontrado' AS Mensaje;
    
    ELSEIF v_idEstadoActual IS NULL THEN

        SELECT 'ERROR' AS Estado, 'La unidad no tiene estado asignado' AS Mensaje;

    ELSEIF v_idEstadoActual = 1 THEN

        SELECT 'ERROR' AS Estado, 'No se puede agregar orden: La unidad ya está Activa.' AS Mensaje;

    ELSE

        START TRANSACTION;

            INSERT INTO Ordenes (Orden, Anotaciones) VALUES (O_Orden, O_Anotaciones);

            SET v_idOrdenNueva = LAST_INSERT_ID();

            INSERT INTO OrdenUnidad (IDModelo, IDOrden) VALUES (Uni_ID, v_idOrdenNueva);

            CALL CambiarEstadoUnidad(Uni_ID, 1, Us_Nombre);

            CALL sp_RegistrarLog('Orden registrada', 'AgregarOrden', v_IDUsuario, 1);

        COMMIT;
        SELECT 'OK' AS Estado, 'Orden procesada' AS Mensaje;
    END IF;

END $$

-- Procedure 8: CambiarEstadoUnidad

CREATE PROCEDURE CambiarEstadoUnidad(IN p_idModelo INT,IN p_idEstado INT,IN Us_Nombre VARCHAR(50))
BEGIN
    DECLARE v_IDUsuario INT;
    DECLARE v_NombreEstadoLog VARCHAR(50);

    START TRANSACTION;

    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;
    
        IF EXISTS (SELECT 1 FROM UnidadesEstado WHERE IDModelo = p_idModelo) THEN
            UPDATE UnidadesEstado 
            SET IDEstado = p_idEstado 
            WHERE IDModelo = p_idModelo;

        	CALL sp_RegistrarLog('Cambio de estado', 'CambiarEstadoUnidad', v_IDUsuario, 2);
            COMMIT;
            SELECT 'OK' AS Estado, CONCAT('Unidad cambiada a: ', v_NombreEstadoLog) AS Mensaje;
        ELSE
            ROLLBACK;
            SELECT 'ERROR' AS Estado, 'El modelo de unidad no existe' AS Mensaje;
        END IF;
END $$

-- Procedure 9: TraerInfoUnidad

create procedure TraerInfoUnidad(in Uni_id int, in Us_Nombre Varchar(50))
begin
	DECLARE v_IDUsuario INT;
    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;
	select u.Descripcion, e.nombre as EstadoUnidad
	from unidades u 
	join UnidadesEstado ue on u.IDModelo = ue.IDModelo
    join Estado e on ue.IDEstado = e.IDEstado
    where u.IDModelo = p_idModelo;
	CALL sp_RegistrarLog('el usuario desea ver la informacion de una orden', 'TraerInfoOrden', v_IDUsuario, 4
        );
END $$


-- Procedure 10: ListarUnidades

CREATE PROCEDURE ListarUnidades(IN Us_NombreUsuario VARCHAR(50))
BEGIN
    DECLARE v_IDUsuario INT;
    
    IF EXISTS (SELECT 1 FROM Usuario WHERE NombreUsuario = Us_NombreUsuario) THEN
        SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_NombreUsuario;
        
        SELECT 
            un.IDModelo,
            un.Nombre
        FROM Unidades un
        INNER JOIN UsuarioUnidades uu ON un.IDModelo = uu.IDModelo
        INNER JOIN Usuario u ON uu.IDUsuario = u.IDUsuario
        WHERE u.NombreUsuario = Us_NombreUsuario
        limit 0,20;
        CALL sp_RegistrarLog('El usuario desea ver la lista de las unidades', 'ListarUnidades', v_IDUsuario, 4  -- 4 = Select
        );
    ELSE
        SELECT 'FAIL' AS Estado, 'Usuario no encontrado' AS Mensaje;
    END IF;
END$$

-- Procedure 11: RegistrarUsuario

CREATE PROCEDURE RegistrarUsuario(IN Us_NombreUsuario VARCHAR(50), IN Us_Contraseña VARCHAR(30))
BEGIN
    DECLARE v_Existe INT;

    -- Manejo de errores: Si algo falla, se hace Rollback
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT
            'ERROR' AS Estado,
            'Error interno al intentar registrar el usuario' AS Mensaje;
    END;

    START TRANSACTION;

    -- Verificar si el nombre de usuario ya está tomado
    SELECT COUNT(*) INTO v_Existe
    FROM Usuario
    WHERE NombreUsuario = Us_NombreUsuario;

    IF v_Existe = 0 THEN
        -- Si no existe, procedemos a insertar
        INSERT INTO Usuario (NombreUsuario, Contraseña)
        VALUES (Us_NombreUsuario, Us_Contraseña);

        COMMIT;

        -- Retornamos los datos del usuario recién creado
        SELECT 
            'OK' AS Estado,
            'Usuario registrado exitosamente' AS Mensaje;
    ELSE
        -- Si ya existe, cancelamos y avisamos
        ROLLBACK;
        SELECT
            'Error' AS Estado,
            'El nombre de usuario ya se encuentra en uso' AS Mensaje;
    END IF;

END $$

-- Procedure 12: EliminarOrden

CREATE PROCEDURE EliminarOrden(IN p_Uni_Nombre VARCHAR(50), IN p_Orden_Nombre VARCHAR(250), IN Us_Nombre VARCHAR(50))
BEGIN
    DECLARE v_IDUsuario INT;
    DECLARE v_IDOrden INT;
    DECLARE v_IDModelo INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT 'ERROR' AS Estado, 'Error al intentar eliminar la orden' AS Mensaje;
    END;

    START TRANSACTION;

    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;

   
    SELECT u.IDModelo, o.IDOrden INTO v_IDModelo, v_IDOrden
    FROM Unidades u
    JOIN OrdenUnidad ou ON u.IDModelo = ou.IDModelo
    JOIN Ordenes o ON ou.IDOrden = o.IDOrden
    WHERE u.Nombre = p_Uni_Nombre AND o.Orden = p_Orden_Nombre
    LIMIT 1;


    IF v_IDOrden IS NOT NULL THEN
       
        DELETE FROM OrdenUnidad WHERE IDOrden = v_IDOrden AND IDModelo = v_IDModelo;
       
        DELETE FROM Ordenes WHERE IDOrden = v_IDOrden;
CALL sp_RegistrarLog('Se elimino una orden', 'EliminarOrden', v_IDUsuario, 5  -- 5 = Eliminacion
        );

        COMMIT;
        SELECT 'OK' AS Estado, 'Orden eliminada correctamente' AS Mensaje;
   
    ELSE
        ROLLBACK;
        SELECT 'ERROR' AS Estado, 'No se encontró la orden especificada para esta unidad' AS Mensaje;
    END IF;

END $$

-- Procedure 13: EliminarUnidad

CREATE PROCEDURE EliminarUnidad(IN p_Uni_Nombre VARCHAR(50), IN Us_Nombre VARCHAR(50))

BEGIN
    DECLARE v_IDUsuario INT;
    DECLARE v_IDModelo INT;

    -- Manejador de errores

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT 'ERROR' AS Estado, 'Error crítico al intentar eliminar la unidad y sus relaciones' AS Mensaje;

    END;
    START TRANSACTION;

    SELECT IDUsuario INTO v_IDUsuario FROM Usuario WHERE NombreUsuario = Us_Nombre;
    SELECT IDModelo INTO v_IDModelo FROM Unidades WHERE Nombre = p_Uni_Nombre LIMIT 1;

    IF v_IDModelo IS NOT NULL THEN

        DELETE FROM UsuarioUnidades WHERE IDModelo = v_IDModelo;

        DELETE FROM UnidadesEstado WHERE IDModelo = v_IDModelo;


        DELETE FROM OrdenUnidad WHERE IDModelo = v_IDModelo;

        DELETE FROM Ordenes WHERE IDOrden IN (
            SELECT IDOrden FROM OrdenUnidad WHERE IDModelo = v_IDModelo

        );


        DELETE FROM Unidades WHERE IDModelo = v_IDModelo;


        CALL sp_RegistrarLog('Se eliminó la unidad y todas sus dependencias', 'EliminarUnidad', v_IDUsuario, 5);

        COMMIT;

        SELECT 'OK' AS Estado, 'Unidad y todos sus datos relacionados eliminados correctamente' AS Mensaje;

    ELSE

        ROLLBACK;
        SELECT 'ERROR' AS Estado, 'No se encontró la unidad especificada' AS Mensaje;
    END IF;

END $$

DELIMITER ;
