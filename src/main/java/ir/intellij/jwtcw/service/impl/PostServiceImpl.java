package ir.intellij.jwtcw.service.impl;

import ir.intellij.jwtcw.model.Post;
import ir.intellij.jwtcw.model.Role;
import ir.intellij.jwtcw.model.User;
import ir.intellij.jwtcw.repository.PostRepository;
import ir.intellij.jwtcw.service.PostService;
import ir.intellij.jwtcw.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserService userService;

    public PostServiceImpl(PostRepository postRepository, UserService userService) {
        this.postRepository = postRepository;
        this.userService = userService;
    }

    @Override
    public List<Post> findByIsPublishedTrue() {
        return postRepository.findByIsPublishedTrue();
    }

    @Override
    public Post save(Post entity) {
        return postRepository.save(entity);
    }

    @Override
    public Optional<Post> findById(Long aLong) {
        return postRepository.findById(aLong);
    }

    @Override
    public void deleteById(Long aLong) {
        Optional<Post> found = postRepository.findById(aLong);
        if(found.isPresent()) postRepository.deleteById(aLong);
        else {
            throw new RuntimeException("post id is not found");
        }

    }

    @Override
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @Override
    public Post update(Post entity, Long aLong) {
        Optional<Post> found = postRepository.findById(aLong);
        if(found.isPresent()){
            found.get().setTitle(entity.getTitle());
            found.get().setContent(entity.getContent());
            found.get().setIsPublished(entity.getIsPublished());
            return postRepository.save(found.get());

        }
        else {
            throw new RuntimeException("post id is not found");
        }
    }

    @Override
    public Post update(Post entity, Long aLong, String username) {

        User byUsername = userService.findByUsername(username);
        Optional<Post> found = postRepository.findById(aLong);

        boolean isOwner = true;
        if(found.isEmpty())
            throw new RuntimeException("post id is not found");

        if (byUsername.getRole() != Role.ROLE_ADMIN) {
                isOwner = byUsername.getId().equals(found.get().getUser().getId());
            }


            if (isOwner) {
                found.get().setTitle(entity.getTitle());
                found.get().setContent(entity.getContent());
                found.get().setIsPublished(entity.getIsPublished());
                return postRepository.save(found.get());

            }
        else {
            throw new RuntimeException("post id is not found");
        }
    }
}
