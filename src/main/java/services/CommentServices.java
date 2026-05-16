package services;

import models.Comment;
import proxies.CommentProxies;
import repositories.CommentRepo;

public class CommentServices {

    private CommentProxies commentProxies;
    private CommentRepo commentRepo;

    public CommentServices(CommentProxies commentProxies, CommentRepo commentRepo) {
        this.commentProxies=commentProxies;
        this.commentRepo=commentRepo;
    }

    public void publishComment(Comment comment){
        commentRepo.storeCommentInPostgreSQL(comment);
        commentProxies.sendNotificationGmail(comment);
    }
}
