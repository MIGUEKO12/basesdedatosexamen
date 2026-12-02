USE master;
GO
CREATE LOGIN apimoneda WITH PASSWORD = 'Moneda123*', CHECK_POLICY = OFF;
GO
USE Monedas;
GO
CREATE USER apimoneda FOR LOGIN apimoneda;
ALTER ROLE db_owner ADD MEMBER apimoneda;
GO
