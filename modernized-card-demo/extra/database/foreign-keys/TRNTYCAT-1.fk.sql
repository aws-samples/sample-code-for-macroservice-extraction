------------------------------------------------------------------------
-- Foreign key : TRANSACTION_TYPE_CATEGORY_TRC_TYPE_CODE
------------------------------------------------------------------------
ALTER TABLE CARDDEMO.TRANSACTION_TYPE_CATEGORY
ADD CONSTRAINT TRANSACTION_TYPE_CATEGORY_TRC_TYPE_CODE
FOREIGN KEY (TRC_TYPE_CODE)
REFERENCES CARDDEMO.TRANSACTION_TYPE (TR_TYPE);
