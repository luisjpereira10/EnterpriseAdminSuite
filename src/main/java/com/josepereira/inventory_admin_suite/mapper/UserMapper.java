package com.josepereira.inventory_admin_suite.mapper;

import com.josepereira.inventory_admin_suite.dto.request.UserCreateDTO;
import com.josepereira.inventory_admin_suite.dto.response.UserResponseDTO;
import com.josepereira.inventory_admin_suite.entity.Role;
import com.josepereira.inventory_admin_suite.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "roles", source = "roles", qualifiedByName = "rolesToStrings")
    UserResponseDTO toResponseDTO(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    User toEntity(UserCreateDTO userCreateDTO);

    List<UserResponseDTO> toResponseDTOList(List<User> users);

    @Named("rolesToStrings")
    default Set<String> rolesToStrings(Set<Role> roles) {
        if(roles == null) {
            return null;
        }
        return roles.stream()
                .map(Role::getName)
                .collect(Collectors.toSet());
    }
}
