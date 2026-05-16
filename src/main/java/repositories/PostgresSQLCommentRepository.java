package repositories;

import models.Comment;
import org.springframework.stereotype.Component;

@Component
public class PostgresSQLCommentRepository implements CommentRepository{
    public void storeCommentInPostgreSQL(Comment comment){
        System.out.println("Storing : "+comment.getCommentText()+" -> "+comment.getPublisher());
    }
}
