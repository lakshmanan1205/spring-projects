-- -- DEPOSITS
USE library_management;

--  CREATE TABLE deposits(
-- 	 id INTEGER PRIMARY KEY AUTO_INCREMENT,
-- 	 user_id INTEGER NOT NULL,
--     deposited_amount DECIMAL(13,2) NOT NULL,
--     deposited_date DATE NOT NULL,
--     deposited_type VARCHAR(255) NOT NULL,
--     reverses_deposit_id INTEGER NULL UNIQUE,
--     reason VARCHAR(40) NULL,
--     created_at TIMESTAMP NOT NULL,
--     created_by INTEGER NOT NULL,
--     CONSTRAINT fk_deposits_user_id
-- 	FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE RESTRICT,
--     CONSTRAINT fk_reverses_deposit_id
-- 	FOREIGN KEY(reverses_deposit_id) REFERENCES deposits(id) ON DELETE RESTRICT,
--     CONSTRAINT chk_deposits_deposit_type
-- 	CHECK (
-- 		deposited_type IN (
-- 			'REGISTRATION_FEE',
-- 			'RECHARGE',
-- 			'INITIAL_DEPOSIT',
--            'REVERSAL'
-- 		)
-- 	)
--  );
 
--  INSERT INTO deposits(
-- 	 id,
--     user_id,
--     deposited_amount,
--     deposited_date,
--     deposited_type,
--     created_at,
--     created_by
--  )
--  VALUES (
-- 	 1,
--     1,
--     300,
--     CURDATE(),
--     "INITIAL_DEPOSIT",
--     NOW(),
--     1
--  );

 INSERT INTO deposits(
	 id,
    user_id,
    deposited_amount,
    deposited_date,
    deposited_type,
    created_at,
    created_by,
    reverses_deposit_id,
    reason
 )
 VALUES (
	 3,
    1,
    200,
    CURDATE(),
    "REVERSAL",
    NOW(),
    1,
    2,
    "i put 300 instead of 200"
 );
--
-- SELECT *
-- FROM deposits
-- JOIN users
-- WHERE users.id = deposits.user_id