package com.example.bff_agendador_de_tarefas.business;


import com.example.bff_agendador_de_tarefas.business.dto.in.EnderecoDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.in.LoginRequestDTO;
import com.example.bff_agendador_de_tarefas.business.dto.in.TelefoneDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.in.UsuarioDtoRequest;
import com.example.bff_agendador_de_tarefas.business.dto.out.EnderecoDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.TelefoneDtoResponse;
import com.example.bff_agendador_de_tarefas.business.dto.out.UsuarioDtoResponse;
import com.example.bff_agendador_de_tarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioClient usuarioClient;

    public UsuarioDtoResponse salvaUsuario(UsuarioDtoRequest usuarioDto){
      return usuarioClient.salvaUsuario(usuarioDto);
    }


    public UsuarioDtoResponse buscarUsuarioPorEmail(String email , String token){
        return usuarioClient.buscaUsuarioPorEmail(email , token);
   }

   public String loginUsuario(LoginRequestDTO login){
        return usuarioClient.login(login);
   }


    public void deletarUsuarioPorEmail(String email , String token){
        usuarioClient.deletarUsuarioPorEmail(email ,token);
    }


    public UsuarioDtoResponse atualizaDadosUsuario(UsuarioDtoRequest dto , String token ){
       return   usuarioClient.atualizaDadosUsuario(dto , token);
    }


    public EnderecoDtoResponse atualizaEndereco(Long idEndereco , EnderecoDtoRequest enderecoDto , String token){
        return usuarioClient.atualizaEndereco(  enderecoDto , idEndereco , token);
    }

    public TelefoneDtoResponse atualizaTelefone(Long idTelefone , TelefoneDtoRequest telefoneDto , String token){
        return usuarioClient.atualizaTelefone(telefoneDto , idTelefone , token);
    }

    public EnderecoDtoResponse cadastroEndereco(String token , EnderecoDtoRequest dto){
        return usuarioClient.cadastroEndereco(dto , token);
    }


    public TelefoneDtoResponse cadastroTelefone(String token , TelefoneDtoRequest dto){
        return usuarioClient.cadastroTelefone(dto , token);
    }
}
