DROP VIEW IF EXISTS DBPAUTP0_PAUTSUM0_view;
CREATE OR REPLACE VIEW DBPAUTP0_PAUTSUM0_view AS SELECT _id, _parent,
       ebcdic_decode(_concatkey) AS _concatKey,
       packed_decimal_to_decimal(ACCNTID) AS ACCNTID,
       ebcdic_decode(_UNNAMED_1) AS _UNNAMED_1
FROM DBPAUTP0_PAUTSUM0 ORDER BY _id;

DROP VIEW IF EXISTS DBPAUTP0_PAUTDTL1_view;
CREATE OR REPLACE VIEW DBPAUTP0_PAUTDTL1_view AS SELECT _id, _parent,
       ebcdic_decode(_concatkey) AS _concatKey,
       ebcdic_decode(PAUT9CTS) AS PAUT9CTS,
       ebcdic_decode(_UNNAMED_1) AS _UNNAMED_1
FROM DBPAUTP0_PAUTDTL1 ORDER BY _id;

