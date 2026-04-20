CREATE OR REPLACE FUNCTION packed_decimal_to_decimal(
	string bytea)
    RETURNS text
    LANGUAGE 'plpgsql'
    COST 100
    VOLATILE PARALLEL UNSAFE
AS $BODY$
begin
	return trim(trailing 'c' from trim(leading '0' from encode(string,'hex')));
end;
$BODY$;