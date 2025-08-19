package com.example.bff_agendador_de_tarefas.infrastructure.client;


import com.example.bff_agendador_de_tarefas.business.dto.in.*;
import com.example.bff_agendador_de_tarefas.business.dto.out.EnderecoDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.TelefoneDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.UsuarioDtoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario" , url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioDtoResponse buscaUsuarioPorEmail(@RequestParam String email,
                                    @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioDtoResponse salvaUsuario(@RequestBody UsuarioDtoRequest usuarioDto);


    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO loginRequestDTO);


    @DeleteMapping("/{email}")
    void deletarUsuarioPorEmail(@PathVariable String email ,
                                @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDtoResponse atualizaDadosUsuario(@RequestBody UsuarioDtoRequest dto ,
                                            @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDtoResponse atualizaEndereco(@RequestBody EnderecoDtoRequest dto,
                                         @RequestParam("id") Long id,
                                         @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDtoResponse atualizaTelefone(@RequestBody TelefoneDtoRequest dto,
                                         @RequestParam("id") Long id,
                                         @RequestHeader("Authorization") String token);


    @PostMapping("/endereco")
    EnderecoDtoResponse cadastroEndereco(@RequestBody EnderecoDtoRequest dto,
                                 @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
   TelefoneDtoResponse cadastroTelefone(@RequestBody TelefoneDtoRequest dto,
                                @RequestHeader("Authorization") String token);
}
