package com.Employee.practice1.Controllers;

import com.Employee.practice1.Models.Comments;
import com.Employee.practice1.Models.Post;
import com.Employee.practice1.Services.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {

    private final PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }


    @PostMapping("/addPost")
    public Post addPost(@RequestBody Post post) {
        return postService.addNewPost(post);
    }

    @PostMapping("/addComment/{postId}")
    public void addComment(@PathVariable("postId") int postId, @RequestBody Comments comment) {
        postService.addCommentToPost(postId, comment);
    }

    @GetMapping("/getUsersPosts/{id}")
    public List<Post> getUsersPosts(@PathVariable("id") int id) {
        return postService.getAllUsersPosts(id);
    }

    @GetMapping("/withcustom/{id}")
    public List<Post> getCustomPosts(@PathVariable("id") int id) {
        return postService.getPostsWithCustom(id);
    }

    @GetMapping("/getPost/{id}")
    public Post getAllPosts(@PathVariable("id") int id) {
        return postService.findById(id);
    }

//    @GetMapping("/postComs/{postId}/{page}")
//    public Post retPostLimited(@PathVariable("postId") int postId, @PathVariable("page") int page) {
//        return postService.paginatedComments(postId, page);
//    }

    @GetMapping("/sortedPosts")
    public List<Post> getSortedPosts(){
        return postService.getAllPostsinSorted();
    }
}
