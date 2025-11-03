--cadastrando os perfis
INSERT INTO perfil(nome)
values(gen_random_uuid(),'Administrador');
INSERT INTO perfil(nome)
values(gen_random_uuid(),'Operador');
--consultar perfis cadastrados
select 
id, nome
from perfil
order by
  nome;
  