package com.example.bff_agendador_de_tarefas.business.dto.out;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelefoneDtoResponse {
    private Long id;
    private String numero;
    private String ddd;
}
