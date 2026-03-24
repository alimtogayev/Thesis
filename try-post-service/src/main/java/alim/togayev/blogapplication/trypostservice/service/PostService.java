package alim.togayev.blogapplication.trypostservice.service;

import alim.togayev.blogapplication.trypostservice.dto.PostDto;
import alim.togayev.blogapplication.trypostservice.entity.Post;
import alim.togayev.blogapplication.trypostservice.repo.PostRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private final PostRepo postRepository;

    public PostService(PostRepo postRepository) {
        this.postRepository = postRepository;
    }
    public List<Post> showPostsByUser(Long userId) {
        return postRepository.findByUserId(userId);
    }
    public Post addPost(Long userId, PostDto postRequest) {
        Post post = new Post();
        post.setUserId(userId);
        post.setContent(postRequest.getContent());
        post.setTitle(postRequest.getTitle());
        return postRepository.save(post);
    }
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }
}
