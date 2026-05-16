package repositories;

import models.Comment;

public class CommentRepo implements CommentRepository{
    public void storeCommentInPostgreSQL(Comment comment){
        System.out.println("Storing comment in PostgreSQL...........");
        System.out.println(comment.getCommentText());
        System.out.println("-> by Mr. "+comment.getPublisher());
    }
}
