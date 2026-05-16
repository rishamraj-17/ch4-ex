package services;

import proxies.CommentProxies;
import repositories.CommentRepo;

public class CommentServices {
    private String commentText;
    private String publisher;

    private CommentProxies commentProxies;
    private CommentRepo commentRepo;

    public CommentServices(String commentText, String publisher,CommentProxies commentProxies, CommentRepo commentRepo) {
        this.commentText = commentText;
        this.publisher = publisher;
        this.commentProxies=commentProxies;
        this.commentRepo=commentRepo;
    }

    public void publishComment(){
        commentRepo.storeCommentInPostgreSQL(commentText,publisher);
        commentProxies.sendNotificationGmail();
    }
}
