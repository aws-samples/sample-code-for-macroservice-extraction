------------------------------------------------------------------------
-- Index : TRANSACTION_TYPE_CATEGORY_X_TRAN_TYPE_CATG
------------------------------------------------------------------------
CREATE UNIQUE INDEX TRANSACTION_TYPE_CATEGORY_X_TRAN_TYPE_CATG
	ON CARDDEMO.TRANSACTION_TYPE_CATEGORY 	(TRC_TYPE_CODE ASC, TRC_TYPE_CATEGORY ASC);
