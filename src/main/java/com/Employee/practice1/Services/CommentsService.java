package com.Employee.practice1.Services;

import com.Employee.practice1.Models.Comments;
import com.Employee.practice1.Repositories.CommentsRepository;
import org.springframework.stereotype.Service;

@Service
public class CommentsService {

    private final CommentsRepository commentsRepository;
    public CommentsService(CommentsRepository commentsRepository) {
        this.commentsRepository = commentsRepository;
    }

    public void addComment(Comments comment) {
        commentsRepository.save(comment);

    }
}
