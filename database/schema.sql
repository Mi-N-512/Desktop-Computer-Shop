-- Minimal source-required Microsoft Access schema; inferred from Java SQL,
-- not an export of the original database. Create a NEW blank .accdb file,
-- then execute each statement separately in Access SQL View or UCanAccess.
-- Set COMPUTER_SHOP_DB to the new database path before launching the app.
-- The application uses positional INSERT INTO Users VALUES: retain this order.
-- No original accounts, passwords, personal records or historical prices included.
-- User passwords are stored as plaintext by this educational application.
-- Use synthetic local accounts only. Registration creates non-admin users.
CREATE TABLE [Users] (
    [Username] TEXT(255) PRIMARY KEY,
    [FirstName] TEXT(255),
    [LastName] TEXT(255),
    [Email] TEXT(255),
    [PhoneNum] TEXT(255),
    [Password] TEXT(255),
    [Admin] YESNO
);
CREATE TABLE [Computertbl] (
    [Type] TEXT(255) PRIMARY KEY,
    [StartPrice] LONG,
    [IncreaseFactor] LONG
);
CREATE TABLE [Salestbl] (
    [Username] TEXT(255),
    [DateOfSale] DATETIME,
    [Item] TEXT(255)
);
CREATE TABLE [SoldItemstbl] (
    [Username] TEXT(255),
    [DateofAction] DATETIME,
    [Item] TEXT(255),
    [Brand] TEXT(255)
);
-- Synthetic demonstration prices only; three exact type labels are required.
INSERT INTO [Computertbl] ([Type], [StartPrice], [IncreaseFactor]) VALUES ('School', 1000, 2);
INSERT INTO [Computertbl] ([Type], [StartPrice], [IncreaseFactor]) VALUES ('Work', 2000, 2);
INSERT INTO [Computertbl] ([Type], [StartPrice], [IncreaseFactor]) VALUES ('Leisure', 3000, 2);
