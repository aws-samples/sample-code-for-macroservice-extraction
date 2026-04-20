CREATE OR REPLACE FUNCTION begin_with(
	a bytea,
	b bytea)
    RETURNS boolean
    LANGUAGE 'sql'
    COST 100
    IMMUTABLE PARALLEL SAFE 
AS $BODY$
    SELECT A BETWEEN B AND (B || '\xFF'::bytea);
$BODY$;
