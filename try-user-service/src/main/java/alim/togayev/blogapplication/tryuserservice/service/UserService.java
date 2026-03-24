package alim.togayev.blogapplication.tryuserservice.service;

import alim.togayev.blogapplication.tryuserservice.dto.PostDto;
import alim.togayev.blogapplication.tryuserservice.entity.Post;
import alim.togayev.blogapplication.tryuserservice.entity.User;
import alim.togayev.blogapplication.tryuserservice.feign.PostInterface;
import alim.togayev.blogapplication.tryuserservice.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final PostInterface postInterface;
    public UserService(UserRepo userRepository, PostInterface postInterface) {
        this.userRepo = userRepository;
        this.postInterface = postInterface;
    }
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User addUser(String username) {
        return userRepo.save(new User(username));
    }

    public Post addPost(Long userId, PostDto postRequest){
        Post post = postInterface.addPost(userId, postRequest);
        User user = userRepo.findById(userId).orElse(null);
        user.getPostIds().add(post.getId());
        return post;
    }

    public String save(String username){
        User user = new User();
        user.setUsername(username);
        userRepo.save(user);
        return user.getUsername();
    }
}
