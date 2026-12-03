-- Migrations para adicionar a coluan de RANK na tabela de cadastros

ALTER TABLE ninja_user
ADD COLUMN rank VARCHAR(255);