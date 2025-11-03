package br.com.cotiinformatica.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.dtos.requests.AutenticarUsuarioRequest;
import br.com.cotiinformatica.dtos.requests.CriarUsuarioRequest;
import br.com.cotiinformatica.dtos.responses.AutenticarUsuarioResponse;
import br.com.cotiinformatica.dtos.responses.CriarUsuarioResponse;
import br.com.cotiinformatica.entities.Usuario;
import br.com.cotiinformatica.exceptions.AcessoNegadoException;
import br.com.cotiinformatica.exceptions.EmailJaCadastradoException;
import br.com.cotiinformatica.helpers.CryptoHelper;
import br.com.cotiinformatica.repositories.PerfilRepository;
import br.com.cotiinformatica.repositories.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired //autoinicializacao (injecao de dependencia)
	private UsuarioRepository usuarioRepository;
	
	@Autowired //auto-inicializacao (injecao de dependencia)
	private PerfilRepository perfilRepository;
	
	/*
	 * metodo para programar o servico para autenticar o usuário no sistema
	 */
	public AutenticarUsuarioResponse autenticarUsuario(AutenticarUsuarioRequest request) {
		
		//buscar o usuasrio no banco de dados atraves do email e da senha informada
		var usuario = usuarioRepository.find(request.getEmail(), CryptoHelper.encryptSHA256(request.getSenha()));
		
		//verificar se o usuario nao foi encontrado
		if(usuario == null) { 
			throw new AcessoNegadoException();
		}
        
		//retornar os dados do usuário
		var response = new AutenticarUsuarioResponse();
		response.setId(usuario.getId());
		response.setNome(usuario.getNome());
		response.setEmail(usuario.getEmail());
		response.setDataHoraAcesso(LocalDateTime.now());
		
    return  response;
	
	}
	
	
	/*
	 * metodo para programar o servico para cadastar
	 * um novo usuario no sistema.
	 */
	public CriarUsuarioResponse criarUsuario(CriarUsuarioRequest request) {

		//verificar se já existe um usuario cadastrado com o email informado
		if(usuarioRepository.find(request.getEmail()) != null)
			throw new EmailJaCadastradoException(); //retornando uma exceção / erro
		
		
		
		//criando um objeto da classe de entidade 'usuario'
		var usuario = new Usuario();
			
		//preenchendo os campos do usuasrio com os dados recebidos pelo request
		usuario.setNome(request.getNome());
		usuario.setEmail(request.getEmail());
		usuario.setSenha(CryptoHelper.encryptSHA256(request.getSenha()));
        usuario.setPerfil(perfilRepository.find("Operador"));
        
		//salvando o usuario no banco de dados
		usuarioRepository.save(usuario);

		//criando um objeto da classe CriarUsuarioResponse
		var response = new CriarUsuarioResponse();
		response.setId(usuario.getId());
		response.setNome(usuario.getNome());
		response.setEmail(usuario.getEmail());
		response.setDataHoraCriacao(LocalDateTime.now());
		response.setNomePerfil(usuario.getPerfil().getNome());
		
		
		return response;
	}
	

}
