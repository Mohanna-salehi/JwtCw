package ir.intellij.jwtcw.mapper;


import ir.intellij.jwtcw.dto.PostDto;
import ir.intellij.jwtcw.model.Post;
import ir.intellij.jwtcw.model.User;
import ir.intellij.jwtcw.service.UserService;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;


@Mapper(componentModel = "spring")
public abstract class PostMaper {
    @Autowired
    private UserService userService;



    public abstract PostDto toDto(Post post);
   public abstract Post toEntity(PostDto dto);

    @AfterMapping
     void addUser(@MappingTarget PostDto dto,Post post){
        Optional<User> byId = userService.findById(dto.getUserId());
        dto.setUserId(byId.get().getId());
    }

}
