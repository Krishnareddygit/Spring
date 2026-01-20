package com.Employee.practice1.Services;

import com.Employee.practice1.Models.Comments;
import com.Employee.practice1.Models.Post;
import com.Employee.practice1.Repositories.PostRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final CommentsService commentsService;
//    public PostService(PostRepository postRepository, CommentsService commentsService) {}
    public PostService(PostRepository postRepository,  CommentsService commentsService) {
        this.postRepository = postRepository;
        this.commentsService = commentsService;
    }

    public Post addNewPost(Post post) {
        return postRepository.save(post);
    }

    public Post findById(Integer id) {
        return postRepository.findById(id).get();
    }

    public List<Post> getAllUsersPosts(Integer userId) {
        return postRepository.findAllByUserId(userId);
    }

//    public void addCommentToPost(Integer postId, Comments comment) {
//        commentsService.addComment(comment);
//
//        Post post = postRepository.findById(postId).get();
//        List<Comments> comments = post.getComments();
//
//        if (comments == null) {
//            comments = new ArrayList<>();
//        }
//
//        comments.add(comment);
//        post.setComments(comments);
//        postRepository.save(post);
//    }

    public void addCommentToPost(Integer postId, Comments comment){

        Post post = postRepository.findById(postId).get();

        comment.setPost(post);
        commentsService.addComment(comment);
        List<Comments> comments = post.getComments();

        if (comments == null) {
            comments = new ArrayList<>();
        }

        comments.add(comment);
        post.setComments(comments);
        postRepository.save(post);

    }


    public List<Post> getPostsWithCustom(Integer userId) {
        return postRepository.getPostsAndComments(userId);
    }

    int size = 3;

//    public Post paginatedComments(Integer postId, int page){
//
//        int start =  (page - 1) * size;
//        int end = start + size;
//
//        return postRepository.getPaginatedComments(postId, start, end);
//    }


    public List<Post> getAllPostsinSorted(){
        return postRepository.getSortedPostswrtComments();
    }
}
