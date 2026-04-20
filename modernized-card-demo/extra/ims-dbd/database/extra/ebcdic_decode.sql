
CREATE OR REPLACE FUNCTION ebcdic_decode(
	byte_ebcdic bytea)
    RETURNS character varying
    LANGUAGE 'plpgsql'
    COST 100
    VOLATILE PARALLEL UNSAFE
AS $BODY$
DECLARE

	encode_dest1 char[];
	encode_dest2 char[];
	encode_dest3 char[];
    ret varchar; 
	counter Integer;
	idx Integer;
BEGIN
	counter :=0;
	idx :=0;
	encode_dest1 := ARRAY[' ','.','â','ä','à','á','ã','å','ç','ñ','¢','.','<','(','+','|',
						  '&','é','ê','ë','è','í','î','ï','ì','ß','!','$','*',')',';','¬',
						  '-','/','Â','Ä','À','Á','Ã','Å','Ç','Ñ','¦',',','%','_','>','?',
						  'ø','É','Ê','Ë','È','Í','Î','Ï','Ì','',':','#','@','''','=','"'];
						  
						  
	encode_dest2 := ARRAY['Ø','a','b','c','d','e','f','g','h','i','.','.','.','ý','.','.',
						  '.','j','k','l','m','n','o','p','q','r','.','.','.','.','.','.',
						  '.','~','s','t','u','v','w','x','y','z','.','.','.','Ý','.','®',
						  '^','£','¥','.','©','.','.','.','.','.','[',']','.','.','.','.'];
						  
						  
	encode_dest3 := ARRAY['{','A','B','C','D','E','F','G','H','I','.','ô','ö','ò','ó','õ',
						  '}','J','K','L','M','N','O','P','Q','R','.','û','ü','ù','ú','ÿ',
						  '\','.','S','T','U','V','W','X','Y','Z','.','Ô','Ö','Ò','Ó','Õ',
						  '0','1','2','3','4','5','6','7','8','9','.','Û','Ü','Ù','Ú','Ÿ'];
    ret :=''; 
	while counter < octet_length (byte_ebcdic) LOOP
 		idx =get_byte(byte_ebcdic,counter)+1;
			IF idx <=64 THEN
			ret := ret|| '.';
		ELSIF idx<=128 THEN
			idx := idx-64;
			ret := ret|| encode_dest1[idx];
			IF idx=1 THEN
						  ret:=ret||' ';
			END IF;
		ELSIF idx<=192 THEN
			idx = idx-128;
			ret := ret|| encode_dest2[idx];
		ELSE 
			idx := idx-192;
			ret := ret||encode_dest3[idx];
			
		End IF;
		counter:=counter+1;
	END LOOP;
    RETURN ret;
END;
$BODY$;