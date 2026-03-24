package alim.togayev.blogapplication.tryuserservice.controller;

import alim.togayev.blogapplication.tryuserservice.dto.PostDto;
import alim.togayev.blogapplication.tryuserservice.entity.Post;
import alim.togayev.blogapplication.tryuserservice.entity.User;
import alim.togayev.blogapplication.tryuserservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    public String createUser(@RequestBody String username) {
        return userService.save(username);
    }

    @PostMapping("/users/{id}/posts")
    public Post createPost(@PathVariable Long id, @RequestBody PostDto postRequest) {
        return userService.addPost(id, postRequest);
    }

    @PostMapping("/save")
    public String save(@RequestBody String username) {
        return userService.save(username);
    }
}
