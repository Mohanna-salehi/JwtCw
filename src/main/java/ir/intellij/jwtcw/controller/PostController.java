package ir.intellij.jwtcw.controller;

import ir.intellij.jwtcw.dto.PostDto;
import ir.intellij.jwtcw.mapper.PostMaper;
import ir.intellij.jwtcw.model.Post;
import ir.intellij.jwtcw.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;
    private final PostMaper postMapper;

    public PostController(PostService postService, PostMaper postMapper) {
        this.postService = postService;
        this.postMapper = postMapper;
    }


    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_AUTHOR')")
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostDto dto){
        Post save = postService.save(postMapper.toEntity(dto));
        return ResponseEntity.ok(postMapper.toDto(save));
    }


    @PutMapping("/edit/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_AUTHOR')")
    public ResponseEntity<PostDto> editPost(@PathVariable Long id, @Valid @RequestBody PostDto dto, Principal principal){

        Post update = postService.update(postMapper.toEntity(dto),id,principal.getName());
        return ResponseEntity.ok(postMapper.toDto(update));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deletePost(@PathVariable Long id){
        postService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<PostDto>> allPosts(){
        List<Post> byIsPublishedTrue = postService.findByIsPublishedTrue();

        List<PostDto> collect = byIsPublishedTrue.stream().map(postMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(collect);

    }

}
