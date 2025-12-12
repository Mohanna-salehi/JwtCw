package ir.intellij.jwtcw.service;

import ir.intellij.jwtcw.model.Post;

import java.util.List;

public interface PostService extends BaseService<Post,Long> {
    List<Post> findByIsPublishedTrue();
    Post update(Post entity, Long aLong, String username);
}
