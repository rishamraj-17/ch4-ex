package services;

import models.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import proxies.GmailCommentNotificationProxies;
import repositories.PostgresSQLCommentRepository;

@Component
public class CommentServices {

    private GmailCommentNotificationProxies commentProxies;
    private PostgresSQLCommentRepository postgresSQLCommentRepository;

    @Autowired
    public CommentServices(GmailCommentNotificationProxies commentProxies, PostgresSQLCommentRepository postgresSQLCommentRepository) {
        this.commentProxies=commentProxies;
        this.postgresSQLCommentRepository = postgresSQLCommentRepository;
    }

    public void publishComment(Comment comment){
        postgresSQLCommentRepository.storeCommentInPostgreSQL(comment);
        commentProxies.sendNotificationGmail(comment);
    }
}
