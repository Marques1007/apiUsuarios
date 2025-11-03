package br.com.cotiinformatica.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.entities.Perfil;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, UUID> {
	
	/*
	 * metodo para consultar 1 perfil no banco de dados
	 * atraves do nome
	 */
	@Query("""
			SELECT p from Perfil p
			where p.nome = :pNome
			""")
	Perfil find(
			@Param("pNome") String nome
			);

}
