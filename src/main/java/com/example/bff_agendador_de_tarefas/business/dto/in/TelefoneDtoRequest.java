package com.example.bff_agendador_de_tarefas.business.dto.in;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelefoneDtoRequest {
    private String numero;
    private String ddd;
}
