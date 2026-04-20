------------------------------------------------------------------------
-- Index : AUTHFRDS_XAUTHFRD
------------------------------------------------------------------------
CREATE UNIQUE INDEX AUTHFRDS_XAUTHFRD
	ON CARDDEMO.AUTHFRDS 	(CARD_NUM ASC, AUTH_TS DESC);
