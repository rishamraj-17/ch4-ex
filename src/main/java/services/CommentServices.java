package services;

import models.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import proxies.CommentNotificationProxies;
import repositories.CommentRepository;

@Component
public class CommentServices {

    private final CommentNotificationProxies commentProxies;
    private final CommentRepository commentRepository;

    @Autowired
    public CommentServices(
            CommentNotificationProxies commentProxies,
            @Qualifier("MySQL") CommentRepository commentRepository) {
        this.commentProxies = commentProxies;
        this.commentRepository = commentRepository;
    }

    public void publishComment(Comment comment){
        commentRepository.storeComment(comment);
        commentProxies.sendNotificationGmail(comment);
    }
}
