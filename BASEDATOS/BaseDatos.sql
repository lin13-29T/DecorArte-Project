--
-- PostgreSQL database dump
--

-- Started on 2026-06-21 18:26:59

SET client_encoding = 'UTF8';
SET standard_conforming_strings = off;
SET check_function_bodies = false;
SET client_min_messages = warning;
SET escape_string_warning = off;

--
-- TOC entry 373 (class 2612 OID 16386)
-- Name: plpgsql; Type: PROCEDURAL LANGUAGE; Schema: -; Owner: postgres
--

CREATE PROCEDURAL LANGUAGE plpgsql;


ALTER PROCEDURAL LANGUAGE plpgsql OWNER TO postgres;

SET search_path = public, pg_catalog;

--
-- TOC entry 31 (class 1255 OID 17650)
-- Dependencies: 3 373
-- Name: actualizar_servicioproducto(character varying, character varying, numeric, character varying, character varying, boolean); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION actualizar_servicioproducto(p_codigo character varying, p_nombre character varying, p_precio numeric, p_descripcion character varying, p_categoria character varying, p_estercero boolean) RETURNS void
    AS $$
BEGIN
    UPDATE servicioproducto
    SET nombre         =p_nombre,
        preciounitario = p_precio,
        descripcion   = p_descripcion,
        categoria     =p_categoria,
        estercero     =p_estercero  
    WHERE codigo = p_codigo;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.actualizar_servicioproducto(p_codigo character varying, p_nombre character varying, p_precio numeric, p_descripcion character varying, p_categoria character varying, p_estercero boolean) OWNER TO postgres;

--
-- TOC entry 55 (class 1255 OID 17839)
-- Dependencies: 373 3
-- Name: actualizar_servicioproducto(character varying, character varying, numeric, character varying, character varying, boolean, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION actualizar_servicioproducto(p_codigo character varying, p_nombre character varying, p_precio numeric, p_descripcion character varying, p_categoria character varying, p_estercero boolean, p_idproveedor character varying) RETURNS void
    AS $$
BEGIN
    -- Actualizar datos del servicio/producto
    UPDATE servicioproducto
    SET nombre         = p_nombre,
        preciounitario = p_precio,
        descripcion    = p_descripcion,
        categoria      = p_categoria,
        estercero      = p_estercero
    WHERE codigo = p_codigo;

    -- Manejo de proveedor externo
    IF p_estercero THEN
        IF p_idproveedor IS NULL THEN
            RAISE EXCEPTION 'Debe indicar el ID del proveedor cuando es tercero';
        END IF;

        -- Si ya existe relación, actualizar; si no, insertar
        IF EXISTS (SELECT 1 FROM serviproveedor WHERE codigoserv = p_codigo) THEN
            UPDATE serviproveedor
            SET idprove = p_idproveedor
            WHERE codigoserv = p_codigo;
        ELSE
            INSERT INTO serviproveedor(codigoserv, idprove)
            VALUES (p_codigo, p_idproveedor);
        END IF;
    ELSE
        -- Si no es tercero, eliminar relación con proveedor
        DELETE FROM serviproveedor WHERE codigoserv = p_codigo;
    END IF;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.actualizar_servicioproducto(p_codigo character varying, p_nombre character varying, p_precio numeric, p_descripcion character varying, p_categoria character varying, p_estercero boolean, p_idproveedor character varying) OWNER TO postgres;

--
-- TOC entry 49 (class 1255 OID 17804)
-- Dependencies: 3 373
-- Name: actualizarcontrato(character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION actualizarcontrato(p_numcontrato character varying, p_terminos character varying) RETURNS void
    AS $$
BEGIN
    UPDATE contrato
    SET terminos = p_terminos
    WHERE numContrato = p_numContrato;

    -- Si no se encontró el contrato, lanzar error
    IF NOT FOUND THEN
        RAISE EXCEPTION 'No existe el contrato con número %', p_numContrato;
    END IF;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.actualizarcontrato(p_numcontrato character varying, p_terminos character varying) OWNER TO postgres;

--
-- TOC entry 35 (class 1255 OID 17675)
-- Dependencies: 3 373
-- Name: agregar_serviciocontratado(character varying, character varying, integer, integer, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION agregar_serviciocontratado(a_codservicio character varying, a_numcontrato character varying, a_precio integer, a_cantidad integer, a_condiciones character varying) RETURNS void
    AS $$
BEGIN
INSERT INTO contrservi(codservicio,numcontrato,precionegociado,cantidad,condiciones)
VALUES(a_codservicio,a_numContrato,a_precio,a_cantidad,a_condiciones);
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.agregar_serviciocontratado(a_codservicio character varying, a_numcontrato character varying, a_precio integer, a_cantidad integer, a_condiciones character varying) OWNER TO postgres;

--
-- TOC entry 25 (class 1255 OID 17468)
-- Dependencies: 3 373
-- Name: consultar_contrato_con_modificaciones(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION consultar_contrato_con_modificaciones(p_numcontrato character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY  --para retornar esas columnas 
    SELECT c.numcontrato,
           c.codigoemp,
           c.idevento,
           c.fechacontrato,
           c.terminos,
           m.fecha,
           m.detalles
    FROM contrato c 
    LEFT JOIN modificaciones m ON c.numcontrato = m.numcontrato --uniendo datos de tablas
    WHERE c.numcontrato = p_numContrato
    ORDER BY m.fecha;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.consultar_contrato_con_modificaciones(p_numcontrato character varying) OWNER TO postgres;

--
-- TOC entry 56 (class 1255 OID 17677)
-- Dependencies: 3 373
-- Name: consultar_evento_detalles(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION consultar_evento_detalles(p_idevento character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY 
    SELECT 
           sc.codservicio AS codigo,
           s.nombre AS nombre,
           sc.cantidad AS cantidad,
           sc.precionegociado AS precioNegociado,
           sc.condiciones AS condiciones,
           sp.idprove  AS proveedor,
           p.nombre AS proveedorNombre
    FROM evento e
    JOIN contrato c ON e.idcontrato = c.numcontrato 
    JOIN contrservi sc ON sc.numcontrato = c.numcontrato
    JOIN servicioproducto s ON sc.codservicio = s.codigo
    LEFT JOIN serviproveedor sp ON s.codigo = sp.codigoserv
    LEFT JOIN proveedor p ON sp.idprove = p.idproveedor 
    WHERE e.idevento = p_idEvento;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.consultar_evento_detalles(p_idevento character varying) OWNER TO postgres;

--
-- TOC entry 53 (class 1255 OID 17826)
-- Dependencies: 3 373
-- Name: crear_cliente(character varying, character varying, character varying, character varying, character varying, character varying, boolean, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_cliente(c_numdocumento character varying, c_nombre character varying, c_apellido character varying, c_direccion character varying, c_telefono character varying, c_email character varying, c_tatropref boolean, c_tarifa character varying) RETURNS void
    AS $_$
BEGIN
    -- Validando q el ci tenga 11
    IF length(c_numdocumento) <> 11 OR c_numdocumento !~ '^[0-9]+$' THEN
        RAISE EXCEPTION 'El documento debe contener exactamente 11 dígitos numéricos';
    END IF;

    -- Validar sq existe cliente 
    IF EXISTS (SELECT 1 FROM cliente WHERE numdocumento = c_numdocumento) THEN
        RAISE EXCEPTION 'El cliente % ya está registrado', c_nombre;
    ELSE
         INSERT INTO cliente(codigo, numdocumento, nombre, apellido, direccion, telefono, email, tratopreferencial)
        VALUES ('empDec', c_numdocumento, c_nombre, c_apellido, c_direccion, c_telefono, c_email, c_tatroPref);

      IF c_tatroPref THEN 
         IF c_tarifa IS NULL THEN
            RAISE EXCEPTION 'Debe indicar la tarifa';
        END IF;  

     INSERT INTO tarifacliente(idtarifa, idcliente)
        VALUES (c_tarifa , c_numdocumento);
    END IF;
        
    END IF;
END;
$_$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_cliente(c_numdocumento character varying, c_nombre character varying, c_apellido character varying, c_direccion character varying, c_telefono character varying, c_email character varying, c_tatropref boolean, c_tarifa character varying) OWNER TO postgres;

--
-- TOC entry 50 (class 1255 OID 17453)
-- Dependencies: 3 373
-- Name: crear_contrato(date, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_contrato(p_fecha date, p_codigoemp character varying, p_idcliente character varying) RETURNS void
    AS $$
DECLARE
    p_numcontrato VARCHAR;
BEGIN
   
   --validar q fecha sea de hoy en adelante
    IF p_fecha < CURRENT_DATE THEN 
        RAISE EXCEPTION 'La fecha del contrato % no puede ser anterior a la fecha actual %',
            p_fecha, CURRENT_DATE;
    END IF;
   
    IF NOT EXISTS (SELECT 1 FROM cliente WHERE numDocumento = p_idcliente) THEN
        RAISE EXCEPTION 'El cliente con ID % no existe', p_idcliente;
    END IF;

    --para la secuencia
    p_numcontrato := LPAD(nextval('public.contrato_sec')::text, 2, '0');

  
    IF EXISTS (SELECT 1 FROM contrato WHERE numcontrato = p_numcontrato) THEN
        RAISE EXCEPTION 'El contrato % ya existe', p_numcontrato;
    END IF;

 
    INSERT INTO contrato(numcontrato, fechaContrato, codigoemp, idCliente, idevento, terminos)
    VALUES (p_numcontrato, p_fecha, p_codigoemp, p_idcliente, NULL, NULL);
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_contrato(p_fecha date, p_codigoemp character varying, p_idcliente character varying) OWNER TO postgres;

--
-- TOC entry 26 (class 1255 OID 17530)
-- Dependencies: 3 373
-- Name: crear_empleado(character varying, character varying, character varying, character varying, character varying, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_empleado(p_ci character varying, p_nombre character varying, p_apellido character varying, p_cargo character varying, p_iddepa character varying, p_direccion character varying, p_telefono character varying, p_email character varying) RETURNS void
    AS $_$
BEGIN
     --validando ci tenga 11
     IF length(p_ci) <> 11 OR p_ci !~ '^[0-9]+$' THEN
        RAISE EXCEPTION 'El documento debe contener exactamente 11 dígitos numéricos';
    END IF;

        IF EXISTS (SELECT 1 FROM empleado WHERE ci = nuevo_ci) THEN
        RAISE EXCEPTION 'El empleado con CI % ya existe', nuevo_ci;
    END IF;


    INSERT INTO empleado(codigo,ci, nombre, apellido,idcargo,iddepa, direccion, telefono,email)
    VALUES ('empDeco',p_ci, p_nombre,p_apellido, p_cargo,p_iddepa, p_direccion, p_telefono,p_email);
END;
$_$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_empleado(p_ci character varying, p_nombre character varying, p_apellido character varying, p_cargo character varying, p_iddepa character varying, p_direccion character varying, p_telefono character varying, p_email character varying) OWNER TO postgres;

--
-- TOC entry 34 (class 1255 OID 17522)
-- Dependencies: 373 3
-- Name: crear_evento(character varying, character varying, character varying, date, date, time without time zone, time without time zone, character varying, integer, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_evento(p_codigo character varying, p_nombre character varying, p_tipo character varying, p_fechainicio date, p_fechafin date, p_horainicio time without time zone, p_horafin time without time zone, p_ubicacion character varying, p_numinvitados integer, p_conceptos character varying, p_idcliente character varying) RETURNS void
    AS $$DECLARE
    nuevo_idevento        VARCHAR;
    contrato_con_evento   VARCHAR;
    contrato_cliente      VARCHAR;
    contrato_id           VARCHAR;
BEGIN
    -- idevento automático con secuencia
    nuevo_idevento := 'EV' || LPAD(nextval('public.evento_sec')::text, 2, '0');

    -- Validar quq no este duplicado
    IF EXISTS (SELECT 1 FROM evento WHERE idevento = nuevo_idevento OR nombre = p_nombre) THEN
        RAISE EXCEPTION 'El evento % ya está registrado', p_nombre;
    ELSE
        -- Buscar contrato del cliente
        SELECT numcontrato, idcliente
        INTO contrato_id, contrato_cliente
        FROM contrato
        WHERE idcliente = p_idcliente
        ORDER BY numcontrato DESC
        LIMIT 1;

        -- Validar que exista contrato
        IF contrato_id IS NULL THEN
            RAISE EXCEPTION 'Debe crear primero un contrato para el cliente %', p_idcliente;
        END IF;

        -- Validar si ya tiene evento
        SELECT idevento INTO contrato_con_evento
        FROM contrato
        WHERE numcontrato = contrato_id;

        IF contrato_con_evento IS NOT NULL THEN
            RAISE EXCEPTION 'Debe crear un contrato nuevo para este evento';
        END IF;

        -- Validar cliente
        IF contrato_cliente <> p_idcliente THEN
            RAISE EXCEPTION 'El cliente del evento no coincide con el contrato %', contrato_id;
        END IF;

        -- Insertar evento
  INSERT INTO evento(
    codigo, idevento, nombre, tipo, fechainicio, fechafin,
    horainicio, horafin, ubicacion, numinvitados, conceptos, idcliente, idContrato
)
VALUES (
    'empDec', nuevo_idevento, p_nombre, p_tipo, p_fechainicio, p_fechafin,
    p_horainicio, p_horafin, p_ubicacion, p_numinvitados, p_conceptos, p_idcliente, contrato_id
);


        -- Actualizar contrato
        UPDATE contrato
        SET idevento = nuevo_idevento
        WHERE numcontrato = contrato_id;
    END IF;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_evento(p_codigo character varying, p_nombre character varying, p_tipo character varying, p_fechainicio date, p_fechafin date, p_horainicio time without time zone, p_horafin time without time zone, p_ubicacion character varying, p_numinvitados integer, p_conceptos character varying, p_idcliente character varying) OWNER TO postgres;

--
-- TOC entry 38 (class 1255 OID 17687)
-- Dependencies: 373 3
-- Name: crear_proveedor(character varying, character varying, character varying, character varying, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_proveedor(p_nombre character varying, p_direccion character varying, p_telefono character varying, p_email character varying, p_tiposervicio character varying, p_nombreresponsable character varying, p_estado character varying) RETURNS void
    AS $$

DECLARE
    nuevo_id varchar;
BEGIN
    nuevo_id := 'P' || LPAD(nextval('public.proveedor_sec')::text, 3, '0');

  
    INSERT INTO proveedor(codigo, idproveedor, nombre, direccion, telefono, email, tiposervicio, nombreresponsable,estado)
    VALUES ('empDec', nuevo_id, p_nombre, p_direccion, p_telefono, p_email, p_tiposervicio, p_nombreResponsable,p_estado);
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_proveedor(p_nombre character varying, p_direccion character varying, p_telefono character varying, p_email character varying, p_tiposervicio character varying, p_nombreresponsable character varying, p_estado character varying) OWNER TO postgres;

--
-- TOC entry 32 (class 1255 OID 17654)
-- Dependencies: 3 373
-- Name: crear_responsabilidad(character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION crear_responsabilidad(c_idevento character varying, c_idempleado character varying, c_responsabilidad character varying) RETURNS void
    AS $$
BEGIN
    
    IF NOT EXISTS (SELECT 1 FROM evento WHERE idevento = c_idevento) THEN
        RAISE EXCEPTION 'El evento con id % no existe', c_idevento;
    END IF;


    IF NOT EXISTS (SELECT 1 FROM empleado WHERE ci = c_idempleado) THEN
        RAISE EXCEPTION 'El empleado con id % no existe', c_idempleado;
    END IF;

    
    INSERT INTO empleadEvento(idevento, idempleado, responsabilidad)
    VALUES (c_idevento, c_idempleado, c_responsabilidad);
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.crear_responsabilidad(c_idevento character varying, c_idempleado character varying, c_responsabilidad character varying) OWNER TO postgres;

--
-- TOC entry 33 (class 1255 OID 17655)
-- Dependencies: 3 373
-- Name: detalles_empleado(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION detalles_empleado(p_idempleado character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT ee.idempleado,
           ee.idevento,
           e.nombre AS nombre_evento,
           ee.responsabilidad
    FROM empleadEvento ee
    JOIN evento e ON ee.idevento = e.idevento
    WHERE ee.idempleado = p_idempleado;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.detalles_empleado(p_idempleado character varying) OWNER TO postgres;

--
-- TOC entry 28 (class 1255 OID 17514)
-- Dependencies: 3 373
-- Name: detalles_provedor(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION detalles_provedor(p_idproveedor character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT p.idproveedor,
           p.nombre AS proveedor,
           p.direccion,
           p.telefono,
           p.email,
           ts.nombre AS tipo_servicio,
           sp.codigo AS codigo_servicio,
           sp.nombre AS producto,
           sp.descripcion,
           sp.categoria,
           sp.preciounitario
    FROM proveedor p
    JOIN tiposervicio ts     ON p.tiposervicio = ts.id
    JOIN serviproveedor sv ON p.idproveedor = sv.idprove
    JOIN servicioproducto sp  ON sv.codigoserv = sp.codigo
    WHERE p.idproveedor = p_idproveedor;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.detalles_provedor(p_idproveedor character varying) OWNER TO postgres;

--
-- TOC entry 37 (class 1255 OID 17678)
-- Dependencies: 373 3
-- Name: detalles_servicios(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION detalles_servicios(p_numcontrato character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        cs.codservicio AS codigo,
        sp.nombre,
        cs.cantidad,
        cs.precionegociado AS precio,
        cs.condiciones
    FROM contrservi cs
    JOIN servicioproducto sp ON sp.codigo = cs.codservicio
    WHERE cs.numcontrato = p_numcontrato;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.detalles_servicios(p_numcontrato character varying) OWNER TO postgres;

--
-- TOC entry 22 (class 1255 OID 17463)
-- Dependencies: 3 373
-- Name: eliminar_cliente(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION eliminar_cliente(c_numdoc character varying) RETURNS void
    AS $$
BEGIN
 DELETE FROM tarifacliente
    WHERE idcliente=c_numdoc;
    BEGIN
    DELETE FROM cliente
    WHERE numdocumento=c_numdoc;
    END;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.eliminar_cliente(c_numdoc character varying) OWNER TO postgres;

--
-- TOC entry 20 (class 1255 OID 17458)
-- Dependencies: 373 3
-- Name: eliminar_contrato(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION eliminar_contrato(c_numcont character varying) RETURNS void
    AS $$
BEGIN
    DELETE FROM contrato
    WHERE numcontrato =  c_numCont ;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.eliminar_contrato(c_numcont character varying) OWNER TO postgres;

--
-- TOC entry 24 (class 1255 OID 17459)
-- Dependencies: 373 3
-- Name: eliminar_empleado(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION eliminar_empleado(e_ci character varying) RETURNS void
    AS $$
BEGIN

DELETE FROM empleadevento
    WHERE idempleado= e_ci;
     BEGIN
       DELETE FROM empleado
       WHERE ci = e_ci;
     END; 
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.eliminar_empleado(e_ci character varying) OWNER TO postgres;

--
-- TOC entry 23 (class 1255 OID 17460)
-- Dependencies: 3 373
-- Name: eliminar_evento(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION eliminar_evento(p_evento character varying) RETURNS void
    AS $$
BEGIN
    DELETE FROM empleadevento
    WHERE idevento= p_evento;
     BEGIN
       DELETE FROM evento
       WHERE idevento = p_evento;
     END; 
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.eliminar_evento(p_evento character varying) OWNER TO postgres;

--
-- TOC entry 21 (class 1255 OID 17462)
-- Dependencies: 3 373
-- Name: eliminar_servproduc(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION eliminar_servproduc(sp_cod character varying) RETURNS void
    AS $$
BEGIN
    DELETE FROM servicioproducto
    WHERE codigo= sp_cod;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.eliminar_servproduc(sp_cod character varying) OWNER TO postgres;

--
-- TOC entry 27 (class 1255 OID 17527)
-- Dependencies: 3 373
-- Name: insertar_empleado(character varying, character varying, character varying, character varying, character varying, character varying, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION insertar_empleado(p_codigo character varying, p_ci character varying, p_nombre character varying, p_apellido character varying, p_direccion character varying, p_telefono character varying, p_idcargo character varying, p_iddepa character varying, p_email character varying) RETURNS void
    AS $$
BEGIN
    -- ci unico
    IF EXISTS (SELECT 1 FROM empleado WHERE ci = p_ci) THEN
        RAISE EXCEPTION 'El empleado con CI % ya existe', p_ci;
    END IF;

    INSERT INTO empleado(codigo, ci, nombre, apellido, direccion, telefono, idcargo, iddepa, email)
    VALUES (p_codigo, p_ci, p_nombre, p_apellido, p_direccion, p_telefono, p_idcargo, p_iddepa, p_email);
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.insertar_empleado(p_codigo character varying, p_ci character varying, p_nombre character varying, p_apellido character varying, p_direccion character varying, p_telefono character varying, p_idcargo character varying, p_iddepa character varying, p_email character varying) OWNER TO postgres;

--
-- TOC entry 54 (class 1255 OID 17838)
-- Dependencies: 373 3
-- Name: modificar_cliente(character varying, character varying, character varying, character varying, character varying, character varying, boolean, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION modificar_cliente(c_numdocumento character varying, c_nombre character varying, c_apellido character varying, c_direccion character varying, c_telefono character varying, c_email character varying, c_tratopre boolean, c_tarifa character varying) RETURNS void
    AS $$
BEGIN
    UPDATE cliente
    SET 
        nombre            = c_nombre,
        apellido          = c_apellido,
        direccion         = c_direccion,
        telefono          = c_telefono,
        email             = c_email,
        tratopreferencial = c_tratoPre
    WHERE numDocumento = c_numDocumento;

    -- Manejo de tarifas
    IF c_tratoPre THEN
        -- Si es preferencial, actualizar o insertar tarifa
        IF EXISTS (SELECT 1 FROM tarifaCliente WHERE idcliente = c_numDocumento) THEN
            UPDATE tarifaCliente
            SET idtarifa = c_tarifa
            WHERE idcliente = c_numDocumento;
        ELSE
            INSERT INTO tarifaCliente(idtarifa,idcliente)
            VALUES (c_tarifa, c_numDocumento);
        END IF;
    ELSE
        -- Si ya no es preferencial, eliminar tarifa
        DELETE FROM tarifaCliente WHERE numDocumento = c_numDocumento;
    END IF;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.modificar_cliente(c_numdocumento character varying, c_nombre character varying, c_apellido character varying, c_direccion character varying, c_telefono character varying, c_email character varying, c_tratopre boolean, c_tarifa character varying) OWNER TO postgres;

--
-- TOC entry 30 (class 1255 OID 17629)
-- Dependencies: 3 373
-- Name: modificar_empleado(character varying, character varying, character varying, character varying, character varying, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION modificar_empleado(p_ci character varying, p_nombre character varying, p_apellido character varying, p_direccion character varying, p_telefono character varying, p_idcargo character varying, p_iddepa character varying, p_email character varying) RETURNS void
    AS $$
BEGIN
    UPDATE empleado
    SET 
        ci           = p_ci,
        nombre       = p_nombre,
        apellido     = p_apellido,
        direccion    = p_direccion,
        telefono     = p_telefono,
        idcargo      = p_idcargo,
        iddepa       = p_iddepa
    WHERE ci = p_ci;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.modificar_empleado(p_ci character varying, p_nombre character varying, p_apellido character varying, p_direccion character varying, p_telefono character varying, p_idcargo character varying, p_iddepa character varying, p_email character varying) OWNER TO postgres;

--
-- TOC entry 29 (class 1255 OID 17628)
-- Dependencies: 3 373
-- Name: modificar_evento(character varying, character varying, character varying, date, date, time without time zone, time without time zone, character varying, integer, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION modificar_evento(p_idevento character varying, p_nombre character varying, p_tipo character varying, p_fechainicio date, p_fechafin date, p_horainicio time without time zone, p_horafin time without time zone, p_ubicacion character varying, p_numinvitados integer, p_conceptos character varying, p_idcliente character varying, p_idcontrato character varying) RETURNS void
    AS $$
BEGIN
    UPDATE evento
    SET nombre       = p_nombre,
        tipo         = p_tipo,
        fechainicio  = p_fechainicio,
        fechafin     = p_fechafin,
        horainicio   = p_horainicio,
        horafin      = p_horaFin,
        ubicacion    = p_ubicacion,
        numinvitados = p_numinvitados,
        conceptos    = p_conceptos,
        idcliente    = p_idcliente,
        idcontrato   = p_idcontrato
    WHERE idevento = p_idevento;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.modificar_evento(p_idevento character varying, p_nombre character varying, p_tipo character varying, p_fechainicio date, p_fechafin date, p_horainicio time without time zone, p_horafin time without time zone, p_ubicacion character varying, p_numinvitados integer, p_conceptos character varying, p_idcliente character varying, p_idcontrato character varying) OWNER TO postgres;

--
-- TOC entry 39 (class 1255 OID 17688)
-- Dependencies: 373 3
-- Name: modificar_proveedor(character varying, character varying, character varying, character varying, character varying, character varying, character varying, character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION modificar_proveedor(p_idproveedor character varying, p_nombre character varying, p_direccion character varying, p_tiposervicio character varying, p_telefono character varying, p_email character varying, p_responsable character varying, p_estado character varying) RETURNS void
    AS $$
BEGIN
    UPDATE proveedor
    SET nombre = p_nombre,
        direccion = p_direccion,
        tiposervicio = p_tiposervicio,
        telefono = p_telefono,
        email = p_email,
        nombreresponsable = p_responsable,
        estado=p_estado
    WHERE idproveedor= p_idproveedor;  
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.modificar_proveedor(p_idproveedor character varying, p_nombre character varying, p_direccion character varying, p_tiposervicio character varying, p_telefono character varying, p_email character varying, p_responsable character varying, p_estado character varying) OWNER TO postgres;

--
-- TOC entry 51 (class 1255 OID 17800)
-- Dependencies: 373 3
-- Name: registrar_modificacion(); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION registrar_modificacion() RETURNS trigger
    AS $$
BEGIN
    -- Solo registrar si cambian los términos
    IF (OLD.terminos IS DISTINCT FROM NEW.terminos) THEN
        INSERT INTO modificaciones(numContrato, fechas, detalles)
        VALUES (NEW.numcontrato, CURRENT_DATE, NEW.terminos);
    END IF;

    RETURN NEW;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.registrar_modificacion() OWNER TO postgres;

--
-- TOC entry 45 (class 1255 OID 17695)
-- Dependencies: 373 3
-- Name: reporte_consolidado_servicios_anual(integer); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_consolidado_servicios_anual(p_anio integer) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        p_anio AS anio,
        sp.categoria AS categoria,
        SUM(cs.cantidad)::INT AS cantidad_utilizada, --aca es para asegurar q devuelva INT como el elemento
        SUM(cs.cantidad * sp.preciounitario)::INT AS monto_total --aca es para asegurar q devuelva INT como el elemento
    FROM contrato c
    JOIN evento e ON c.numcontrato = e.idcontrato
    JOIN contrservi cs ON cs.numcontrato = c.numcontrato
    JOIN servicioproducto sp ON cs.codservicio = sp.codigo
    WHERE EXTRACT(YEAR FROM e.fechainicio) = p_anio
    GROUP BY sp.categoria
    ORDER BY sp.categoria, p_anio;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_consolidado_servicios_anual(p_anio integer) OWNER TO postgres;

--
-- TOC entry 48 (class 1255 OID 17698)
-- Dependencies: 3 373
-- Name: reporte_contratos_cliente_periodo(character varying, date, date); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_contratos_cliente_periodo(p_idcliente character varying, p_inicio date, p_fin date) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        cl.nombre AS nombre_cliente,
        c.numcontrato AS numero_contrato,
        e.nombre AS nombre_evento,
        c.fechacontrato,
        sp.codigo AS cod_servicio,
        sp.nombre AS nombre_servicio,
        sp.descripcion AS descripcion_producto,
        sp.preciounitario,
        cs.precionegociado AS precio_negociado,
        p.fecha AS fecha_pago,
        p.montopago AS monto_pago,
        c.terminos AS terminos
    FROM contrato c
    JOIN cliente cl ON c.idcliente = cl.numdocumento
    JOIN evento e ON c.numcontrato = e.idcontrato
    LEFT JOIN contrservi cs ON cs.numcontrato = c.numcontrato
    LEFT JOIN servicioproducto sp ON cs.codservicio = sp.codigo
    LEFT JOIN pago p ON p.numcontrato = c.numcontrato
    WHERE c.idcliente = p_idcliente
      AND c.fechacontrato BETWEEN p_inicio AND p_fin
    ORDER BY c.fechacontrato, cl.nombre;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_contratos_cliente_periodo(p_idcliente character varying, p_inicio date, p_fin date) OWNER TO postgres;

--
-- TOC entry 42 (class 1255 OID 17690)
-- Dependencies: 373 3
-- Name: reporte_empleados_evento(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_empleados_evento(p_idevento character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        e.nombre AS evento,
        emp.nombre AS empleado,
        emp.idcargo AS cargo,
        emp.iddepa AS departamento,
        ev.responsabilidad
    FROM evento e
    JOIN empleadEvento ev ON e.idevento = ev.idEvento
    JOIN empleado emp ON ev.idEmpleado = emp.ci
    WHERE e.idevento = p_idEvento
    ORDER BY emp.idcargo, emp.nombre;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_empleados_evento(p_idevento character varying) OWNER TO postgres;

--
-- TOC entry 43 (class 1255 OID 17691)
-- Dependencies: 373 3
-- Name: reporte_estado_proveedores(); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_estado_proveedores() RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        p.nombre AS proveedor,
        ts.nombre AS tipo_servicio,
        sv.estado
    FROM proveedor p
    JOIN tiposervicio ts ON p.tiposervicio = ts.id
    JOIN serviproveedor sv ON p.idproveedor = sv.idprove
    ORDER BY ts.nombre, p.nombre;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_estado_proveedores() OWNER TO postgres;

--
-- TOC entry 44 (class 1255 OID 17686)
-- Dependencies: 3 373
-- Name: reporte_eventos_periodo(date, date); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_eventos_periodo(p_inicio date, p_fin date) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        e.idevento,
        e.nombre,
        te.nombre AS tipo_evento,
        e.conceptos,
        e.fechainicio,
        e.fechafin,
        e.horainicio,
        e.horafin,
        e.ubicacion,
        e.numinvitados,
        e.idcontrato
    FROM evento e
    JOIN tipoevento te ON e.tipo = te.id
    WHERE e.fechainicio BETWEEN p_inicio AND p_fin
    ORDER BY e.fechainicio, e.horainicio;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_eventos_periodo(p_inicio date, p_fin date) OWNER TO postgres;

--
-- TOC entry 46 (class 1255 OID 17696)
-- Dependencies: 3 373
-- Name: reporte_ficha_cliente(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_ficha_cliente(p_documento character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        c.nombre AS nombre,
        c.apellido AS apellido,
        c.numdocumento AS documento,
        c.direccion AS dirrecion,
        c.telefono AS telefono,
        c.email AS email,
        c.tratopreferencial AS tratoPreferencial,
        COALESCE(tc.idtarifa::TEXT, 'Tarifa normal') AS tarifa,
        e.idevento AS id,
        e.nombre AS nombre_evento,
        e.tipo AS tipo,
        e.fechainicio AS fechaInicio,
        e.fechafin AS fechaFin,
        e.ubicacion AS ubicacion,
        e.numinvitados AS cantInvitados,
        e.conceptos AS concepto
    FROM cliente c
    LEFT JOIN tarifaCliente tc ON tc.idcliente = c.numdocumento
    LEFT JOIN evento e ON e.idcliente = c.numdocumento
    WHERE c.numdocumento = p_documento
    ORDER BY e.fechainicio;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_ficha_cliente(p_documento character varying) OWNER TO postgres;

--
-- TOC entry 41 (class 1255 OID 17684)
-- Dependencies: 373 3
-- Name: reporte_ficha_empresa(); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_ficha_empresa() RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        nombre,
        direccionpostal,
        logotipo,
        telefono,
        directorgeneral,
        jeferecursoshumanos,
        responsablecontabilidad,
        secretariosindicato,
        email
    FROM empresa;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_ficha_empresa() OWNER TO postgres;

--
-- TOC entry 36 (class 1255 OID 17685)
-- Dependencies: 373 3
-- Name: reporte_ficha_proveedor(text); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_ficha_proveedor(p_idproveedor text) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        p.nombre,
        ts.nombre AS tipo_servicio,
        p.direccion,
        p.telefono,
        p.email,
        p.nombreresponsable
    FROM proveedor p
    JOIN tiposervicio ts ON p.tiposervicio = ts.id
    WHERE p.idproveedor = p_idproveedor;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_ficha_proveedor(p_idproveedor text) OWNER TO postgres;

--
-- TOC entry 47 (class 1255 OID 17693)
-- Dependencies: 373 3
-- Name: reporte_modificaciones_contratos(date, date); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_modificaciones_contratos(p_inicio date, p_fin date) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        c.numcontrato,
        cl.nombre AS cliente,
        e.nombre AS evento,
        m.detalles AS modificacion,
        m.fechas AS fecha_modificacion
    FROM contrato c
    JOIN cliente cl ON c.idcliente = cl.numdocumento
    JOIN evento e ON c.numcontrato = e.idcontrato
    JOIN modificaciones m ON c.numcontrato = m.numcontrato
    WHERE m.fechas BETWEEN p_inicio AND p_fin
    ORDER BY m.fechas, c.numcontrato;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_modificaciones_contratos(p_inicio date, p_fin date) OWNER TO postgres;

--
-- TOC entry 40 (class 1255 OID 17689)
-- Dependencies: 3 373
-- Name: reporte_servicios_evento(character varying); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION reporte_servicios_evento(p_idevento character varying) RETURNS SETOF record
    AS $$
BEGIN
    RETURN QUERY
    SELECT 
        e.nombre AS evento,
        sp.codigo AS cod_servicio,
        sp.nombre AS servicio,
        sp.descripcion,
        sp.categoria,
        sp.preciounitario,
        sc.cantidad,
        pr.nombre AS proveedor
    FROM evento e
    JOIN contrato c ON e.idcontrato = c.numcontrato
    JOIN contrservi sc ON sc.numcontrato = c.numcontrato
    JOIN servicioproducto sp ON sc.codservicio = sp.codigo
    JOIN serviproveedor sv ON sp.codigo = sv.codigoserv
    JOIN proveedor pr ON sv.idprove = pr.idproveedor
    WHERE e.idevento = p_idEvento
    ORDER BY sp.categoria, sp.nombre;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.reporte_servicios_evento(p_idevento character varying) OWNER TO postgres;

--
-- TOC entry 52 (class 1255 OID 17802)
-- Dependencies: 373 3
-- Name: validar_pago_contrato(); Type: FUNCTION; Schema: public; Owner: postgres
--

CREATE FUNCTION validar_pago_contrato() RETURNS trigger
    AS $$
DECLARE
    monto_total INT;
    monto_pagado INT;
    saldo_pendiente INT;
BEGIN
    -- Calcular el monto total del contrato desde contrServi
    SELECT COALESCE(SUM(cs.precioNegociado * cs.cantidad), 0)
    INTO monto_total
    FROM contrServi cs
    WHERE cs.numContrato = NEW.numContrato;

    -- Calcular lo ya pagado
    SELECT COALESCE(SUM(p.montoPago), 0)
    INTO monto_pagado
    FROM pago p
    WHERE p.numContrato = NEW.numContrato;

    -- Saldo pendiente
    saldo_pendiente := monto_total - monto_pagado;

    -- Validar que el nuevo pago no exceda el saldo
    IF NEW.montoPago > saldo_pendiente THEN
        RAISE EXCEPTION 'El pago excede el saldo pendiente del contrato';
    END IF;

    RETURN NEW;
END;
$$
    LANGUAGE plpgsql;


ALTER FUNCTION public.validar_pago_contrato() OWNER TO postgres;

SET default_tablespace = '';

SET default_with_oids = false;

--
-- TOC entry 1549 (class 1259 OID 17157)
-- Dependencies: 3
-- Name: cargo; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE cargo (
    id character varying(20) NOT NULL,
    nombre character varying(20) NOT NULL
);


ALTER TABLE public.cargo OWNER TO postgres;

--
-- TOC entry 1550 (class 1259 OID 17162)
-- Dependencies: 3
-- Name: categoria; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE categoria (
    id character varying(20) NOT NULL,
    nombre character varying(15) NOT NULL
);


ALTER TABLE public.categoria OWNER TO postgres;

--
-- TOC entry 1566 (class 1259 OID 17471)
-- Dependencies: 1841 3
-- Name: cliente; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE cliente (
    codigo character varying(10) NOT NULL,
    numdocumento character varying(11) NOT NULL,
    nombre character varying(30) NOT NULL,
    apellido character varying(50) NOT NULL,
    direccion character varying(100),
    telefono character varying(15),
    email character varying(50),
    tratopreferencial boolean DEFAULT false
);


ALTER TABLE public.cliente OWNER TO postgres;

--
-- TOC entry 1561 (class 1259 OID 17442)
-- Dependencies: 3
-- Name: cliente_sec; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE cliente_sec
    START WITH 1
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.cliente_sec OWNER TO postgres;

--
-- TOC entry 1928 (class 0 OID 0)
-- Dependencies: 1561
-- Name: cliente_sec; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('cliente_sec', 1, false);


--
-- TOC entry 1555 (class 1259 OID 17334)
-- Dependencies: 3
-- Name: contrato; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE contrato (
    numcontrato character varying(10) NOT NULL,
    codigoemp character varying(10) NOT NULL,
    fechacontrato date,
    terminos text,
    idevento character varying(10),
    idcliente character varying(20) NOT NULL
);


ALTER TABLE public.contrato OWNER TO postgres;

--
-- TOC entry 1567 (class 1259 OID 17520)
-- Dependencies: 3
-- Name: contrato_sec; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE contrato_sec
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.contrato_sec OWNER TO postgres;

--
-- TOC entry 1929 (class 0 OID 0)
-- Dependencies: 1567
-- Name: contrato_sec; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('contrato_sec', 3, true);


--
-- TOC entry 1557 (class 1259 OID 17372)
-- Dependencies: 3
-- Name: contrservi; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE contrservi (
    codservicio character varying(10) NOT NULL,
    numcontrato character varying(10) NOT NULL,
    precionegociado integer,
    cantidad integer,
    condiciones character varying(100)
);


ALTER TABLE public.contrservi OWNER TO postgres;

--
-- TOC entry 1552 (class 1259 OID 17187)
-- Dependencies: 3
-- Name: departamento; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE departamento (
    id character varying(35) NOT NULL,
    nombre character varying(20) NOT NULL
);


ALTER TABLE public.departamento OWNER TO postgres;

--
-- TOC entry 1558 (class 1259 OID 17387)
-- Dependencies: 3
-- Name: empleadevento; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE empleadevento (
    idevento character varying(10) NOT NULL,
    idempleado character varying(10) NOT NULL,
    responsabilidad character varying(30)
);


ALTER TABLE public.empleadevento OWNER TO postgres;

--
-- TOC entry 1553 (class 1259 OID 17203)
-- Dependencies: 3
-- Name: empleado; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE empleado (
    codigo character varying(20) NOT NULL,
    ci character varying(15) NOT NULL,
    nombre character varying(20) NOT NULL,
    apellido character varying(50) NOT NULL,
    direccion character varying(50) NOT NULL,
    telefono character varying(20) NOT NULL,
    idcargo character varying(30) NOT NULL,
    iddepa character varying(30) NOT NULL,
    email character varying(30)
);


ALTER TABLE public.empleado OWNER TO postgres;

--
-- TOC entry 1562 (class 1259 OID 17444)
-- Dependencies: 3
-- Name: empleado_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE empleado_seq
    START WITH 1
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.empleado_seq OWNER TO postgres;

--
-- TOC entry 1930 (class 0 OID 0)
-- Dependencies: 1562
-- Name: empleado_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('empleado_seq', 1, false);


--
-- TOC entry 1545 (class 1259 OID 17107)
-- Dependencies: 3
-- Name: empresa; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE empresa (
    codigo character varying(8) NOT NULL,
    nombre character varying(20),
    direccionpostal character varying(50),
    telefono character varying(20),
    directorgeneral character varying(20),
    jeferecursoshumanos character varying(20),
    secretariosindicato character varying(20),
    responsablecontabilidad character varying(20),
    logotipo character varying(80),
    email character varying(50)
);


ALTER TABLE public.empresa OWNER TO postgres;

--
-- TOC entry 1556 (class 1259 OID 17347)
-- Dependencies: 1838 1839 3
-- Name: evento; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE evento (
    idevento character varying(15) NOT NULL,
    codigo character varying(10) NOT NULL,
    idcliente character varying(15) NOT NULL,
    nombre character varying(50) NOT NULL,
    tipo character varying(30) NOT NULL,
    fechainicio date,
    fechafin date,
    ubicacion character varying(100) NOT NULL,
    numinvitados integer,
    conceptos character varying(100),
    idcontrato character varying(30),
    horainicio time without time zone NOT NULL,
    horafin time without time zone,
    CONSTRAINT chk_evento_fechas CHECK ((fechafin >= fechainicio)),
    CONSTRAINT chk_evento_invitados CHECK ((numinvitados > 0))
);


ALTER TABLE public.evento OWNER TO postgres;

--
-- TOC entry 1563 (class 1259 OID 17446)
-- Dependencies: 3
-- Name: evento_sec; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE evento_sec
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.evento_sec OWNER TO postgres;

--
-- TOC entry 1931 (class 0 OID 0)
-- Dependencies: 1563
-- Name: evento_sec; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('evento_sec', 3, true);


--
-- TOC entry 1559 (class 1259 OID 17402)
-- Dependencies: 3
-- Name: modificaciones; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE modificaciones (
    numcontrato character varying(13),
    fechas date,
    detalles character varying(100)
);


ALTER TABLE public.modificaciones OWNER TO postgres;

--
-- TOC entry 1560 (class 1259 OID 17412)
-- Dependencies: 1840 3
-- Name: pago; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE pago (
    numcontrato character varying(15) NOT NULL,
    fecha date,
    montopago integer,
    estado character varying(10),
    CONSTRAINT chk_pago_monto CHECK ((montopago > 0))
);


ALTER TABLE public.pago OWNER TO postgres;

--
-- TOC entry 1568 (class 1259 OID 17679)
-- Dependencies: 3
-- Name: pago_sec; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE pago_sec
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.pago_sec OWNER TO postgres;

--
-- TOC entry 1932 (class 0 OID 0)
-- Dependencies: 1568
-- Name: pago_sec; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('pago_sec', 1, true);


--
-- TOC entry 1547 (class 1259 OID 17132)
-- Dependencies: 3
-- Name: proveedor; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE proveedor (
    codigo character varying(10) NOT NULL,
    idproveedor character varying(10) NOT NULL,
    nombre character varying(20),
    direccion character varying(50),
    tiposervicio character varying(20),
    telefono character varying(20),
    email character varying(50),
    nombreresponsable character varying(20),
    estado character varying(50)
);


ALTER TABLE public.proveedor OWNER TO postgres;

--
-- TOC entry 1564 (class 1259 OID 17448)
-- Dependencies: 3
-- Name: proveedor_sec; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE proveedor_sec
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.proveedor_sec OWNER TO postgres;

--
-- TOC entry 1933 (class 0 OID 0)
-- Dependencies: 1564
-- Name: proveedor_sec; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('proveedor_sec', 12, true);


--
-- TOC entry 1551 (class 1259 OID 17172)
-- Dependencies: 1837 3
-- Name: servicioproducto; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE servicioproducto (
    codigo character varying(10) NOT NULL,
    codigoempresa character varying(10),
    nombre character varying(30),
    descripcion character varying(100),
    categoria character varying(30),
    preciounitario numeric,
    estercero boolean,
    idproveedor character varying(15),
    CONSTRAINT chk_servicioproducto_precio CHECK ((preciounitario > (0)::numeric))
);


ALTER TABLE public.servicioproducto OWNER TO postgres;

--
-- TOC entry 1565 (class 1259 OID 17450)
-- Dependencies: 3
-- Name: servicioproducto_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE servicioproducto_seq
    INCREMENT BY 1
    NO MAXVALUE
    NO MINVALUE
    CACHE 1;


ALTER TABLE public.servicioproducto_seq OWNER TO postgres;

--
-- TOC entry 1934 (class 0 OID 0)
-- Dependencies: 1565
-- Name: servicioproducto_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('servicioproducto_seq', 5, true);


--
-- TOC entry 1554 (class 1259 OID 17223)
-- Dependencies: 3
-- Name: serviproveedor; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE serviproveedor (
    codigoserv character varying(15) NOT NULL,
    idprove character varying(10) NOT NULL
);


ALTER TABLE public.serviproveedor OWNER TO postgres;

--
-- TOC entry 1569 (class 1259 OID 17806)
-- Dependencies: 3
-- Name: tarifa; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE tarifa (
    idtarifa character varying(30) NOT NULL,
    descripcion character varying(100)
);


ALTER TABLE public.tarifa OWNER TO postgres;

--
-- TOC entry 1570 (class 1259 OID 17811)
-- Dependencies: 3
-- Name: tarifacliente; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE tarifacliente (
    idtarifa character varying(30) NOT NULL,
    idcliente character varying(11) NOT NULL
);


ALTER TABLE public.tarifacliente OWNER TO postgres;

--
-- TOC entry 1548 (class 1259 OID 17147)
-- Dependencies: 3
-- Name: tipoevento; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE tipoevento (
    id character varying(20) NOT NULL,
    nombre character varying(20) NOT NULL
);


ALTER TABLE public.tipoevento OWNER TO postgres;

--
-- TOC entry 1546 (class 1259 OID 17127)
-- Dependencies: 3
-- Name: tiposervicio; Type: TABLE; Schema: public; Owner: postgres; Tablespace: 
--

CREATE TABLE tiposervicio (
    id character varying(20) NOT NULL,
    nombre character varying(30) NOT NULL
);


ALTER TABLE public.tiposervicio OWNER TO postgres;

--
-- TOC entry 1908 (class 0 OID 17157)
-- Dependencies: 1549
-- Data for Name: cargo; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY cargo (id, nombre) FROM stdin;
Director	director
Subdirector	viceDirector
Secretario	secretario
JefeEvento	JefeDeEvento
Personal	Personal
Organizador	organizador
\.


--
-- TOC entry 1909 (class 0 OID 17162)
-- Dependencies: 1550
-- Data for Name: categoria; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY categoria (id, nombre) FROM stdin;
catering	catering
entretenimiento	entretenimiento
floral	florar
limpieza	limpieza
mobiliaria	mobiliario
sonido	sonido
transporte	transporte
\.


--
-- TOC entry 1920 (class 0 OID 17471)
-- Dependencies: 1566
-- Data for Name: cliente; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY cliente (codigo, numdocumento, nombre, apellido, direccion, telefono, email, tratopreferencial) FROM stdin;
empDec	06061368091	Aylin	Vazquez Alvarez	valle Grande La lisa	56140582	aylin@gmail.com	t
empDec	23456789012	Carlos	Gómez	Ave. 10 de Octubre #789	55522222	carlos.gomez@mail.com	f
empDec	34567890123	María	López	Calle Línea #56, Vedado	55533333	maria.lopez@mail.com	t
empDec	45678901234	Pedro	Fernández	5ta Avenida #123, Miramar	55544444	pedro.fernandez@mail.com	f
empDec	67890123456	Luis	Pérez	Infanta #789, Habana	55566666	luis.perez@mail.com	f
empDec	89012345678	Jorge	Díaz	Monte #45, Habana	55588888	jorge.diaz@mail.com	f
empDec	90123456789	Isabel	Torres	Calle 17 #89, Vedado	55599999	isabel.torres@mail.com	t
empDec	98052378930	Anthony	Gerardo Mendez	MAarianao,Lalisa	56789432	mar@gmail.com	f
\.


--
-- TOC entry 1914 (class 0 OID 17334)
-- Dependencies: 1555
-- Data for Name: contrato; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY contrato (numcontrato, codigoemp, fechacontrato, terminos, idevento, idcliente) FROM stdin;
01	empDec	2026-06-21	sin terminos	EV01	06061368091
02	empDec	2026-06-21	Consultar antes todo	EV02	67890123456
03	empDec	2026-06-21	No	EV03	89012345678
\.


--
-- TOC entry 1916 (class 0 OID 17372)
-- Dependencies: 1557
-- Data for Name: contrservi; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY contrservi (codservicio, numcontrato, precionegociado, cantidad, condiciones) FROM stdin;
SP03	01	1	1000	Floresa blancas
SP05	01	1	500	Variada
SP05	02	1	500	Musica gamer
\.


--
-- TOC entry 1911 (class 0 OID 17187)
-- Dependencies: 1552
-- Data for Name: departamento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY departamento (id, nombre) FROM stdin;
Direccion_General	direccion_General
Recursos_humanos	recursos_humanos
Contabilidad	contabilidad
Sindicato	sindicato
Diseño	diseño
Logistica	logistica
AtencionCliente	atencion_al_cliente
Markketing	Marketing
PlanificacionOrganizacionrg	planifiYOrganizacion
\.


--
-- TOC entry 1917 (class 0 OID 17387)
-- Dependencies: 1558
-- Data for Name: empleadevento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY empleadevento (idevento, idempleado, responsabilidad) FROM stdin;
\.


--
-- TOC entry 1912 (class 0 OID 17203)
-- Dependencies: 1553
-- Data for Name: empleado; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY empleado (codigo, ci, nombre, apellido, direccion, telefono, idcargo, iddepa, email) FROM stdin;
empDec	06051290431	Ana	Jimenez Hernandez	Marianao; Lahabana	72551925	Organizador	Markketing	ana@gmail.com
\.


--
-- TOC entry 1904 (class 0 OID 17107)
-- Dependencies: 1545
-- Data for Name: empresa; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY empresa (codigo, nombre, direccionpostal, telefono, directorgeneral, jeferecursoshumanos, secretariosindicato, responsablecontabilidad, logotipo, email) FROM stdin;
empDec	DcorArte	lalisa,lahabana,cuba	56124332	Aylena	mauricio	Alejandro	Carlos	D:/EmpresaDecorar/src/imag/Logo.JPG	decorArte@gmail.com
\.


--
-- TOC entry 1915 (class 0 OID 17347)
-- Dependencies: 1556
-- Data for Name: evento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY evento (idevento, codigo, idcliente, nombre, tipo, fechainicio, fechafin, ubicacion, numinvitados, conceptos, idcontrato, horainicio, horafin) FROM stdin;
EV01	empDec	06061368091	Graduacion2026	graduacion	2026-07-22	2026-07-22	Playa	50	Blanco	01	10:00:00	12:00:00
EV02	empDec	67890123456	Torneo	fiesta	2026-06-26	2026-06-26	La lisa	10	VideoJuegos	02	10:00:00	18:00:00
EV03	empDec	89012345678	cena empresa	cena	2026-07-20	2026-07-20	vedado	30	formal	03	20:00:00	21:00:00
\.


--
-- TOC entry 1918 (class 0 OID 17402)
-- Dependencies: 1559
-- Data for Name: modificaciones; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY modificaciones (numcontrato, fechas, detalles) FROM stdin;
01	2026-06-21	sin terminos
02	2026-06-21	Consultar antes todo
03	2026-06-21	No
\.


--
-- TOC entry 1919 (class 0 OID 17412)
-- Dependencies: 1560
-- Data for Name: pago; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY pago (numcontrato, fecha, montopago, estado) FROM stdin;
\.


--
-- TOC entry 1906 (class 0 OID 17132)
-- Dependencies: 1547
-- Data for Name: proveedor; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY proveedor (codigo, idproveedor, nombre, direccion, tiposervicio, telefono, email, nombreresponsable, estado) FROM stdin;
empDec	P003	Floristería Habana	Calle 12 #34, Miramar	Floristeria	55511111	flores@habana.com	María López	Activo
empDec	P004	Sonido Pro	Calle Línea #56, Vedado	Sonido	55522222	sonido@pro.com	José Pérez	Activo
empDec	P005	Eventos Gourmet	Ave. 5ta #123, Playa	Catering	55533333	catering@gourmet.com	Ana Rodríguez	Activo
empDec	P006	Muebles Elegantes	San Lázaro #321, Centro Habana	Mobiliario	55544444	muebles@elegantes.com	Luis Fernández	Fuera-ServicioTemporal
empDec	P007	Iluminación Caribe	Calle 23 #456, Vedado	Entretenimiento	55555555	iluminacion@caribe.com	Sofía García	Activo
empDec	P008	Diseño Creativo	Obispo #12, Habana Vieja	Diseño	55566666	diseno@creativo.com	Carlos Díaz	Inactivo
empDec	P009	Transporte Express	Monte #45, Habana	Transporte	55577777	transporte@express.com	Isabel Torres	Activo
empDec	P010	Limpieza Total	Infanta #789, Habana	Limpieza	55588888	limpieza@total.com	Pedro Ramírez	Activo
empDec	P011	Animación Fiesta	Calle 17 #89, Vedado	Entretenimiento	55599999	animacion@fiesta.com	Claudia Martínez	Fuera-ServicioTemporal
empDec	P012	Tecnología Eventos	Ave. 31 #1205, Marianao	Sonido	55500000	tecnologia@eventos.com	Miguel Hernández	Activo
\.


--
-- TOC entry 1910 (class 0 OID 17172)
-- Dependencies: 1551
-- Data for Name: servicioproducto; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY servicioproducto (codigo, codigoempresa, nombre, descripcion, categoria, preciounitario, estercero, idproveedor) FROM stdin;
SP03	empDec	Decoración Floral	Decoracion con flores	floral	100.00	t	P003
SP04	empDec	EventosOrganizacion	OrganizarEventos	entretenimiento	1000.0	f	\N
SP05	empDec	Musica	Musica	sonido	50.0	t	P004
\.


--
-- TOC entry 1913 (class 0 OID 17223)
-- Dependencies: 1554
-- Data for Name: serviproveedor; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY serviproveedor (codigoserv, idprove) FROM stdin;
SP03	P003
SP05	P004
\.


--
-- TOC entry 1921 (class 0 OID 17806)
-- Dependencies: 1569
-- Data for Name: tarifa; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY tarifa (idtarifa, descripcion) FROM stdin;
por plazos	pago por plazos
catering +5servicios	el catering va por la casa
10%	descuento del 10%
15%	descuento del 10%
\.


--
-- TOC entry 1922 (class 0 OID 17811)
-- Dependencies: 1570
-- Data for Name: tarifacliente; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY tarifacliente (idtarifa, idcliente) FROM stdin;
\.


--
-- TOC entry 1907 (class 0 OID 17147)
-- Dependencies: 1548
-- Data for Name: tipoevento; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY tipoevento (id, nombre) FROM stdin;
cumpleaños	cumpleaños
boda	boda
corporativo	corporativo
cena	cenas
escolar	escolares
fiesta	fiestas
graduacion	graduacion
babyShower	Baby_Shower
\.


--
-- TOC entry 1905 (class 0 OID 17127)
-- Dependencies: 1546
-- Data for Name: tiposervicio; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY tiposervicio (id, nombre) FROM stdin;
Floristeria	Servicios de flores
Mobiliario	Alquiler de muebles
Catering	Comida y bebidas
Entretenimiento	Shows y musica
Diseño	Decoracion y diseño
Limpieza	Servicios de limpieza
Sonido	Audio profesional
Transporte	Logistica y transporte
\.


--
-- TOC entry 1852 (class 2606 OID 17161)
-- Dependencies: 1549 1549
-- Name: cargo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY cargo
    ADD CONSTRAINT cargo_pkey PRIMARY KEY (id);


--
-- TOC entry 1854 (class 2606 OID 17166)
-- Dependencies: 1550 1550
-- Name: categoria_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY categoria
    ADD CONSTRAINT categoria_pkey PRIMARY KEY (id);


--
-- TOC entry 1874 (class 2606 OID 17701)
-- Dependencies: 1566 1566
-- Name: cliente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY cliente
    ADD CONSTRAINT cliente_pkey PRIMARY KEY (numdocumento);


--
-- TOC entry 1864 (class 2606 OID 17341)
-- Dependencies: 1555 1555
-- Name: contrato_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY contrato
    ADD CONSTRAINT contrato_pkey PRIMARY KEY (numcontrato);


--
-- TOC entry 1870 (class 2606 OID 17376)
-- Dependencies: 1557 1557 1557
-- Name: contrservi_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY contrservi
    ADD CONSTRAINT contrservi_pkey PRIMARY KEY (codservicio, numcontrato);


--
-- TOC entry 1858 (class 2606 OID 17191)
-- Dependencies: 1552 1552
-- Name: departamento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY departamento
    ADD CONSTRAINT departamento_pkey PRIMARY KEY (id);


--
-- TOC entry 1872 (class 2606 OID 17391)
-- Dependencies: 1558 1558 1558
-- Name: empleadevento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY empleadevento
    ADD CONSTRAINT empleadevento_pkey PRIMARY KEY (idevento, idempleado);


--
-- TOC entry 1860 (class 2606 OID 17207)
-- Dependencies: 1553 1553
-- Name: empleado_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY empleado
    ADD CONSTRAINT empleado_pkey PRIMARY KEY (ci);


--
-- TOC entry 1843 (class 2606 OID 17111)
-- Dependencies: 1545 1545
-- Name: empresa_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY empresa
    ADD CONSTRAINT empresa_pkey PRIMARY KEY (codigo);


--
-- TOC entry 1867 (class 2606 OID 17579)
-- Dependencies: 1556 1556
-- Name: evento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY evento
    ADD CONSTRAINT evento_pkey PRIMARY KEY (idevento);


--
-- TOC entry 1848 (class 2606 OID 17136)
-- Dependencies: 1547 1547
-- Name: proveedor_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY proveedor
    ADD CONSTRAINT proveedor_pkey PRIMARY KEY (idproveedor);


--
-- TOC entry 1856 (class 2606 OID 17176)
-- Dependencies: 1551 1551
-- Name: servicioproducto_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY servicioproducto
    ADD CONSTRAINT servicioproducto_pkey PRIMARY KEY (codigo);


--
-- TOC entry 1862 (class 2606 OID 17663)
-- Dependencies: 1554 1554 1554
-- Name: serviproveedor_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY serviproveedor
    ADD CONSTRAINT serviproveedor_pkey PRIMARY KEY (codigoserv, idprove);


--
-- TOC entry 1876 (class 2606 OID 17810)
-- Dependencies: 1569 1569
-- Name: tarifa_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY tarifa
    ADD CONSTRAINT tarifa_pkey PRIMARY KEY (idtarifa);


--
-- TOC entry 1878 (class 2606 OID 17828)
-- Dependencies: 1570 1570 1570
-- Name: tarifacliente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY tarifacliente
    ADD CONSTRAINT tarifacliente_pkey PRIMARY KEY (idtarifa, idcliente);


--
-- TOC entry 1850 (class 2606 OID 17151)
-- Dependencies: 1548 1548
-- Name: tipoevento_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY tipoevento
    ADD CONSTRAINT tipoevento_pkey PRIMARY KEY (id);


--
-- TOC entry 1845 (class 2606 OID 17131)
-- Dependencies: 1546 1546
-- Name: tiposervicio_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres; Tablespace: 
--

ALTER TABLE ONLY tiposervicio
    ADD CONSTRAINT tiposervicio_pkey PRIMARY KEY (id);


--
-- TOC entry 1865 (class 1259 OID 17785)
-- Dependencies: 1555
-- Name: idx_contrato_fecha; Type: INDEX; Schema: public; Owner: postgres; Tablespace: 
--

CREATE INDEX idx_contrato_fecha ON contrato USING btree (fechacontrato);


--
-- TOC entry 1868 (class 1259 OID 17784)
-- Dependencies: 1556 1556
-- Name: idx_evento_fechas; Type: INDEX; Schema: public; Owner: postgres; Tablespace: 
--

CREATE INDEX idx_evento_fechas ON evento USING btree (fechainicio, fechafin);


--
-- TOC entry 1846 (class 1259 OID 17786)
-- Dependencies: 1547
-- Name: idx_provedor_tipo; Type: INDEX; Schema: public; Owner: postgres; Tablespace: 
--

CREATE INDEX idx_provedor_tipo ON proveedor USING btree (tiposervicio);


--
-- TOC entry 1902 (class 2620 OID 17805)
-- Dependencies: 51 1555
-- Name: trg_registrar_modificacion; Type: TRIGGER; Schema: public; Owner: postgres
--

CREATE TRIGGER trg_registrar_modificacion
    AFTER UPDATE ON contrato
    FOR EACH ROW
    EXECUTE PROCEDURE registrar_modificacion();


--
-- TOC entry 1903 (class 2620 OID 17803)
-- Dependencies: 1560 52
-- Name: trg_validar_pago_contrato; Type: TRIGGER; Schema: public; Owner: postgres
--

CREATE TRIGGER trg_validar_pago_contrato
    BEFORE INSERT OR UPDATE ON pago
    FOR EACH ROW
    EXECUTE PROCEDURE validar_pago_contrato();


--
-- TOC entry 1899 (class 2606 OID 17477)
-- Dependencies: 1566 1545 1842
-- Name: cliente_codigo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY cliente
    ADD CONSTRAINT cliente_codigo_fkey FOREIGN KEY (codigo) REFERENCES empresa(codigo);


--
-- TOC entry 1888 (class 2606 OID 17342)
-- Dependencies: 1555 1545 1842
-- Name: contrato_codigoemp_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY contrato
    ADD CONSTRAINT contrato_codigoemp_fkey FOREIGN KEY (codigoemp) REFERENCES empresa(codigo);


--
-- TOC entry 1893 (class 2606 OID 17377)
-- Dependencies: 1855 1557 1551
-- Name: contrservi_codservicio_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY contrservi
    ADD CONSTRAINT contrservi_codservicio_fkey FOREIGN KEY (codservicio) REFERENCES servicioproducto(codigo);


--
-- TOC entry 1894 (class 2606 OID 17382)
-- Dependencies: 1555 1557 1863
-- Name: contrservi_numcontrato_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY contrservi
    ADD CONSTRAINT contrservi_numcontrato_fkey FOREIGN KEY (numcontrato) REFERENCES contrato(numcontrato);


--
-- TOC entry 1895 (class 2606 OID 17397)
-- Dependencies: 1859 1558 1553
-- Name: empleadevento_idempleado_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY empleadevento
    ADD CONSTRAINT empleadevento_idempleado_fkey FOREIGN KEY (idempleado) REFERENCES empleado(ci);


--
-- TOC entry 1896 (class 2606 OID 17580)
-- Dependencies: 1558 1866 1556
-- Name: empleadevento_idevento_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY empleadevento
    ADD CONSTRAINT empleadevento_idevento_fkey FOREIGN KEY (idevento) REFERENCES evento(idevento);


--
-- TOC entry 1883 (class 2606 OID 17531)
-- Dependencies: 1553 1842 1545
-- Name: empleado_codigo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY empleado
    ADD CONSTRAINT empleado_codigo_fkey FOREIGN KEY (codigo) REFERENCES empresa(codigo);


--
-- TOC entry 1884 (class 2606 OID 17550)
-- Dependencies: 1553 1549 1851
-- Name: empleado_idcargo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY empleado
    ADD CONSTRAINT empleado_idcargo_fkey FOREIGN KEY (idcargo) REFERENCES cargo(id);


--
-- TOC entry 1885 (class 2606 OID 17562)
-- Dependencies: 1553 1552 1857
-- Name: empleado_iddepa_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY empleado
    ADD CONSTRAINT empleado_iddepa_fkey FOREIGN KEY (iddepa) REFERENCES departamento(id);


--
-- TOC entry 1890 (class 2606 OID 17352)
-- Dependencies: 1842 1545 1556
-- Name: evento_codigo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY evento
    ADD CONSTRAINT evento_codigo_fkey FOREIGN KEY (codigo) REFERENCES empresa(codigo);


--
-- TOC entry 1892 (class 2606 OID 17606)
-- Dependencies: 1863 1555 1556
-- Name: evento_idcontrato_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY evento
    ADD CONSTRAINT evento_idcontrato_fkey FOREIGN KEY (idcontrato) REFERENCES contrato(numcontrato);


--
-- TOC entry 1891 (class 2606 OID 17593)
-- Dependencies: 1556 1548 1849
-- Name: evento_tipo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY evento
    ADD CONSTRAINT evento_tipo_fkey FOREIGN KEY (tipo) REFERENCES tipoevento(id);


--
-- TOC entry 1889 (class 2606 OID 17702)
-- Dependencies: 1566 1555 1873
-- Name: fk_contrato_cliente; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY contrato
    ADD CONSTRAINT fk_contrato_cliente FOREIGN KEY (idcliente) REFERENCES cliente(numdocumento);


--
-- TOC entry 1897 (class 2606 OID 17407)
-- Dependencies: 1559 1863 1555
-- Name: modificaciones_numcontrato_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY modificaciones
    ADD CONSTRAINT modificaciones_numcontrato_fkey FOREIGN KEY (numcontrato) REFERENCES contrato(numcontrato);


--
-- TOC entry 1898 (class 2606 OID 17417)
-- Dependencies: 1555 1560 1863
-- Name: pago_numcontrato_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY pago
    ADD CONSTRAINT pago_numcontrato_fkey FOREIGN KEY (numcontrato) REFERENCES contrato(numcontrato);


--
-- TOC entry 1879 (class 2606 OID 17137)
-- Dependencies: 1842 1545 1547
-- Name: proveedor_codigo_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY proveedor
    ADD CONSTRAINT proveedor_codigo_fkey FOREIGN KEY (codigo) REFERENCES empresa(codigo);


--
-- TOC entry 1880 (class 2606 OID 17142)
-- Dependencies: 1547 1844 1546
-- Name: proveedor_tiposervicio_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY proveedor
    ADD CONSTRAINT proveedor_tiposervicio_fkey FOREIGN KEY (tiposervicio) REFERENCES tiposervicio(id);


--
-- TOC entry 1882 (class 2606 OID 17182)
-- Dependencies: 1853 1551 1550
-- Name: servicioproducto_categoria_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY servicioproducto
    ADD CONSTRAINT servicioproducto_categoria_fkey FOREIGN KEY (categoria) REFERENCES categoria(id);


--
-- TOC entry 1881 (class 2606 OID 17177)
-- Dependencies: 1842 1545 1551
-- Name: servicioproducto_codigoempresa_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY servicioproducto
    ADD CONSTRAINT servicioproducto_codigoempresa_fkey FOREIGN KEY (codigoempresa) REFERENCES empresa(codigo);


--
-- TOC entry 1887 (class 2606 OID 17664)
-- Dependencies: 1554 1855 1551
-- Name: serviproveedor_codigoserv_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY serviproveedor
    ADD CONSTRAINT serviproveedor_codigoserv_fkey FOREIGN KEY (codigoserv) REFERENCES servicioproducto(codigo);


--
-- TOC entry 1886 (class 2606 OID 17233)
-- Dependencies: 1847 1554 1547
-- Name: serviproveedor_idprove_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY serviproveedor
    ADD CONSTRAINT serviproveedor_idprove_fkey FOREIGN KEY (idprove) REFERENCES proveedor(idproveedor);


--
-- TOC entry 1901 (class 2606 OID 17829)
-- Dependencies: 1570 1566 1873
-- Name: tarifacliente_idcliente_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY tarifacliente
    ADD CONSTRAINT tarifacliente_idcliente_fkey FOREIGN KEY (idcliente) REFERENCES cliente(numdocumento);


--
-- TOC entry 1900 (class 2606 OID 17816)
-- Dependencies: 1875 1569 1570
-- Name: tarifacliente_idtarifa_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY tarifacliente
    ADD CONSTRAINT tarifacliente_idtarifa_fkey FOREIGN KEY (idtarifa) REFERENCES tarifa(idtarifa);


--
-- TOC entry 1927 (class 0 OID 0)
-- Dependencies: 3
-- Name: public; Type: ACL; Schema: -; Owner: postgres
--

REVOKE ALL ON SCHEMA public FROM PUBLIC;
REVOKE ALL ON SCHEMA public FROM postgres;
GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL ON SCHEMA public TO PUBLIC;


-- Completed on 2026-06-21 18:27:00

--
-- PostgreSQL database dump complete
--

