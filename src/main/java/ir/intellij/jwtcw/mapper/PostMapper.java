//package ir.intellij.jwtcw.mapper;
//
//
//import ir.intellij.jwtcw.dto.PostDto;
//import ir.intellij.jwtcw.model.Post;
//import ir.intellij.jwtcw.model.User;
//import ir.intellij.jwtcw.service.PostService;
//import ir.intellij.jwtcw.service.UserService;
//import org.springframework.stereotype.Component;
//
//import java.util.Optional;
//
//@Component
//public class PostMapper {
//
//
//    private final PostService postService;
//    private final UserService userService;
//
//    public PostMapper(PostService postService, UserService userService) {
//        this.postService = postService;
//        this.userService = userService;
//    }
//
//    public Post toEntity(PostDto dto){
//        Optional<User> byId = userService.findById(dto.getUserId());
//
//        return Post.builder()
//                .title(dto.getTitle())
//                .content(dto.getContent())
//                .isPublished(dto.getIsPublished())
//                .user(byId.get())
//                .build();
//    }
//
//    public PostDto toDto(Post post){
//        return new PostDto(post.getTitle(),post.getContent(),post.getIsPublished(),post.getUser().getId());
//    }
//
//}
