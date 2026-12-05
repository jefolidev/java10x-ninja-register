-- Adiciona monitoramento de status de ativo no ninja

ALTER TABLE ninja_user
ADD COLUMN is_disabled BOOLEAN NOT NULL
DEFAULT TRUE CHECK(is_disabled = TRUE);