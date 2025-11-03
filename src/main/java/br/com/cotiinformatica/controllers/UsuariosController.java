package br.com.cotiinformatica.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.dtos.requests.AutenticarUsuarioRequest;
import br.com.cotiinformatica.dtos.requests.CriarUsuarioRequest;
import br.com.cotiinformatica.exceptions.AcessoNegadoException;
import br.com.cotiinformatica.exceptions.EmailJaCadastradoException;
import br.com.cotiinformatica.services.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuariosController {
	
	@Autowired //auto inicializacao (injecao de dependencia)
	private UsuarioService usuarioService;

	@PostMapping("autenticar")
	public ResponseEntity<?> autenticar(@RequestBody @Valid AutenticarUsuarioRequest request) {

		try {
			//enviando o objeto request para o metodo autencarusuario da classe de servico
			var response = usuarioService.autenticarUsuario(request);
			return ResponseEntity.ok().body(response);
		}
		catch(AcessoNegadoException e) {
			//retornar erro (HTTP 401 - Unauthorized)
			return ResponseEntity.status(401).body(e.getMessage());
			
			
			
			
		}
		catch(Exception e) {
			//retornar erro (HTTP 500 - INTERNAL SERVER ERROR)
			return ResponseEntity.internalServerError().build();
		}
	
	
	}

	@PostMapping("criar")
	public ResponseEntity<?> criar(@RequestBody @Valid CriarUsuarioRequest request) {

		try {
			
			//enviando o objeto request para o metodo 'criarUsuario' da classe de servico
			var response = usuarioService.criarUsuario(request);
			
			//retornar sucesso (HTTP 200 - ok)
			return ResponseEntity.ok().body(response);
			
		}
		catch(EmailJaCadastradoException e) {
			//retornar erro (HTTP 400 - BAD REQUEST)
			return ResponseEntity.badRequest().body(e.getMessage());
			
		}
		catch (Exception e) {
			//retornar erro (HTTP 500 - INTERNAL SERVER ERROR)
			return ResponseEntity.internalServerError().build();
			
			
		}
		
	}
}
 