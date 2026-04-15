package com.almeida.socialsyncbe.infrastructure.dto;

import com.almeida.socialsyncbe.domain.enums.Role;

public record AppUserDTO(
        String id,
        String name,
        String email,
        Role role,
        Boolean Locked,
        Boolean enabled
) {}
