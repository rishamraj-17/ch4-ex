package main;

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
        CommentServices commentServices = new CommentServices(text,author,commentProxies,commentRepo);



        commentServices.publishComment();
    }
}
