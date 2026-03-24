package alim.togayev.blogapplication.trypostservice.controller;

import alim.togayev.blogapplication.trypostservice.dto.PostDto;
import alim.togayev.blogapplication.trypostservice.entity.Post;
import alim.togayev.blogapplication.trypostservice.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("post")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/users/{id}/posts")
    public List<Post> getUserPosts(@PathVariable(name = "id") Long id) {
        return postService.showPostsByUser(id);
    }

    @GetMapping("/posts")
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @PostMapping("/users/{id}/posts")
    public Post addPost(@PathVariable(name = "id") Long id, @RequestBody PostDto postRequest) {
        return postService.addPost(id, postRequest);
    }
}
