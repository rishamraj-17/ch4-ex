package repositories;

public class CommentRepo implements CommentRepository{
    public void storeCommentInPostgreSQL(String text, String author){
        System.out.println("Storing comment in PostgreSQL...........");
        System.out.println(text);
        System.out.println("-> by Mr. "+author);
    }
}
