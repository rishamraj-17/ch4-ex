package main;

import models.Comment;
import proxies.CommentProxies;
import repositories.CommentRepo;
import repositories.CommentRepository;
import services.CommentServices;

public class Main {
    public static void main(String[] args){
        String text = "Hello please fix this broken box";
        String author = "Delgado";

        CommentRepo commentRepo = new CommentRepo();
        CommentProxies commentProxies = new CommentProxies();
        CommentServices commentServices = new CommentServices(commentProxies,commentRepo);

        Comment comment = new Comment();
        comment.setCommentText("Demo Comment");
        comment.setPublisher("Laurentia");
        commentServices.publishComment(comment);
    }
}
