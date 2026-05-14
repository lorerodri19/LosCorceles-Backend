package com.loscorceles.corceles.dtos;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.loscorceles.corceles.models.Roles;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioDTO {
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombredto;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Size(min = 8, message = "La contraseña debe ser de 8 caracteres")
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
    
    private Set<Roles> roles;
}
