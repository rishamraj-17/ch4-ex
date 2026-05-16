package main;

import config.ProjectConfig;
import models.Comment;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import proxies.GmailCommentNotificationProxies;
import repositories.PostgresSQLCommentRepository;
import services.CommentServices;

public class Main {
    public static void main(String[] args){
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ProjectConfig.class);

//        PostgresSQLCommentRepository postgresSQLCommentRepository = new PostgresSQLCommentRepository();
//        GmailCommentNotificationProxies commentProxies = new GmailCommentNotificationProxies();
//        CommentServices commentServices = new CommentServices(commentProxies, postgresSQLCommentRepository);
//
//        Comment comment = new Comment();
//        comment.setCommentText("Demo Comment");
//        comment.setPublisher("Laurentia");
//        commentServices.publishComment(comment);

        Comment comment = new Comment();
        comment.setCommentText("Demo comment for test purpose");
        comment.setPublisher("Risham");

        CommentServices commentServices = context.getBean(CommentServices.class);
        commentServices.publishComment(comment);
    }
}
