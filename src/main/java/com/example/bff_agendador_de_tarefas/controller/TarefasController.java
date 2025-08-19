package com.example.bff_agendador_de_tarefas.controller;


import com.example.bff_agendador_de_tarefas.business.TarefasService;
import com.example.bff_agendador_de_tarefas.business.dto.in.TarefasDTORequest;
import com.example.bff_agendador_de_tarefas.business.dto.out.TarefasDTOResponse;
import com.example.bff_agendador_de_tarefas.business.enums.StatusNotificacaoEnum;
import com.example.bff_agendador_de_tarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tarefas")
@Tag(name = "Tarefas" , description = "Cadastra tarefas dos usuarios")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {
    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "Cadastra Tarefas por Usuários" , description = "cadastra novas tarefas por usuarios")
    @ApiResponse(responseCode = "200" , description = "Tarefas cadastrada com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<TarefasDTOResponse>  gravarTarefas(@RequestBody TarefasDTORequest dto,
                                                      @RequestHeader(value = "Authorization" , required = false) String token){
        return ResponseEntity.ok(tarefasService.salvarTarefas(dto, token));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Busca Tarefas por periodo dos Usuário" , description = "busca tarefas por periodo dos usuário")
    @ApiResponse(responseCode = "200" , description = "Tarefa encontrada  com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<List<TarefasDTOResponse>> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime dataInicial ,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal ,
            @RequestHeader(value = "Authorization" , required = false) String token){
        return ResponseEntity.ok(tarefasService.buscaTarefasAgendadasPorPeriodo(dataInicial , dataFinal , token));
    }

    @GetMapping
    @Operation(summary = "Busca Tarefas por periodo por email" , description = "busca tarefas por periodo por email")
    @ApiResponse(responseCode = "200" , description = "Tarefa encontrada  com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasPorEmail( @RequestHeader(value = "Authorization" , required = false) String token){
        return ResponseEntity.ok(tarefasService.buscaTarefasPorEmail(token));
    }

    @DeleteMapping
    @Operation(summary = "Deleta Tarefas" , description = "deleta tarefa por id")
    @ApiResponse(responseCode = "200" , description = "Tarefa deletada  com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<Void> deletarTarefasPorId(@RequestParam("id") String id ,
                                                    @RequestHeader(value = "Authorization" , required = false) String token){
        tarefasService.deletaTarefaPorId(id , token);

        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status" , description = "Altera status da tarefa")
    @ApiResponse(responseCode = "200" , description = " Status da tarefa alterada  com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    public ResponseEntity<TarefasDTOResponse> atualizaStatus(@RequestParam("status") StatusNotificacaoEnum status,
                                                     @RequestParam("id") String id,
                                                     @RequestHeader(value = "Authorization" , required = false) String token){
        return ResponseEntity.ok(tarefasService.alteraStatus(status , id , token));
    }

    @Operation(summary = "Altera dados" , description = "altera dados da tarefa ")
    @ApiResponse(responseCode = "200" , description = "Dados da tarefa alterada  com sucesso!")
    @ApiResponse(responseCode = "500" , description = "Erro no servidor!")
    @PutMapping
    public ResponseEntity<TarefasDTOResponse> alteraStatusTarefas(@RequestBody TarefasDTORequest dto,
                                                          @RequestParam("id") String id ,
                                                          @RequestHeader(value = "Authorization" , required = false) String token){
        return ResponseEntity.ok(tarefasService.updateTarefa(dto , id , token)) ;
    }
}
