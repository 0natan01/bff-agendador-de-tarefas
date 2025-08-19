package com.example.bff_agendador_de_tarefas.controller;


import com.example.bff_agendador_de_tarefas.business.UsuarioService;
import com.example.bff_agendador_de_tarefas.business.dto.in.EnderecoDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.in.LoginRequestDTO;
import com.example.bff_agendador_de_tarefas.business.dto.in.TelefoneDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.in.UsuarioDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.out.EnderecoDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.TelefoneDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.UsuarioDtoResponse;
import com.example.bff_agendador_de_tarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@RestController
@RequestMapping("/usuario")
@Tag(name = "Usuario" , description = "Cadastro e login de Usuario")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class UsuarioController {
    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Salvar Usuários" , description = "cria novos usuarios")
    @ApiResponse(responseCode = "200" , description = "Usuario cadastrado com sucesso!")
    @ApiResponse(responseCode = "400" , description = "Usuario ja cadastrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<UsuarioDtoResponse> salvaUsuario(@RequestBody UsuarioDtoRequest dto){
        return ResponseEntity.ok(usuarioService.salvaUsuario(dto));
    }


    @PostMapping("/login")
    @Operation(summary = "Login Usuários" , description = "login de usuarios")
    @ApiResponse(responseCode = "200" , description = "Login enfetuado com sucesso!")
    @ApiResponse(responseCode = "401" , description = "Credenciais inválidas!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public String login(@RequestBody LoginRequestDTO login){
        return usuarioService.loginUsuario(login);
    }


    @GetMapping
    @Operation(summary = "Busca Usuários por email" ,
            description = "Busca dados de usuários por email")
    @ApiResponse(responseCode = "200" , description = "Busca enfetuado com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<UsuarioDtoResponse> buscaUsuarioPorEmail(@RequestParam String email ,
                                                           @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email , token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deleta Usuários por email" ,
            description = "Deleta dados de usuários por email")
    @ApiResponse(responseCode = "200" , description = "Usuario deletado com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<Void> deletarUsuarioPorEmail(@PathVariable String email ,
                                                       @RequestHeader("Authorization") String token){
        usuarioService.deletarUsuarioPorEmail(email , token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "Atualiza dados Usuários " ,
            description = "Atualiza dados de usuários ")
    @ApiResponse(responseCode = "200" , description = "Dados de Usuario atualizados com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<UsuarioDtoResponse> atualizaDadosUsuario(@RequestBody UsuarioDtoRequest dto ,
                                                           @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaDadosUsuario(dto , token));
    }

    @PutMapping("/endereco")
    @Operation(summary = "Atualiza dados de Endereço de usuario " ,
            description = "Atualiza dados de endereço de usuario ")
    @ApiResponse(responseCode = "200" , description = "Dados de Endereço atualizados com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<EnderecoDtoResponse> atualizaEndereco(@RequestBody EnderecoDtoRequest dto,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaEndereco(id, dto , token));
    }


    @PutMapping("/telefone")
    @Operation(summary = "Atualiza dados de Telefone de usuario " ,
            description = "Atualiza dados de telefone de usuario ")
    @ApiResponse(responseCode = "200" , description = "Dados de Telefone atualizados com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<TelefoneDtoResponse> atualizaTelefone(@RequestBody TelefoneDtoRequest dto,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaTelefone(id, dto , token));
    }


    @PostMapping("/endereco")
    @Operation(summary = "Salva Endereço de Usuario" ,
            description = "Salva endereço de usuario ")
    @ApiResponse(responseCode = "200" , description = "Endereço salvo com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<EnderecoDtoResponse> cadastroEndereco(@RequestBody EnderecoDtoRequest dto,
                                                        @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.cadastroEndereco(token , dto));
    }

    @PostMapping("/telefone")
    @Operation(summary = "Salva Telefone de Usuario" ,
            description = "Salva telefone de usuario ")
    @ApiResponse(responseCode = "200" , description = "Telefone salvo com sucesso!")
    @ApiResponse(responseCode = "404" , description = "Usuario não encontrado!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<TelefoneDtoResponse> cadastroTelefone(@RequestBody TelefoneDtoRequest dto,
                                                        @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.cadastroTelefone(token , dto));
    }
}
