package repositories;

import models.Comment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("MySQL")
public class MySQLCommentRepository implements CommentRepository{
    public void storeComment(Comment comment){
        System.out.println("Storing in MySQL: "+comment.getCommentText()+" -> "+comment.getPublisher());
    }
}
