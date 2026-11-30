package br.com.urbanreport.dto;

import br.com.urbanreport.model.Role;

public record UserResponse(Long id, String name, String email, Role role) {
}
