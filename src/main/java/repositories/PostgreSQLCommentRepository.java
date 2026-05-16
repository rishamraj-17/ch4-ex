package repositories;

import models.Comment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("PostgreSQL")
public class PostgreSQLCommentRepository implements CommentRepository{
    public void storeComment(Comment comment){
        System.out.println("Storing in PostgreSQL: "+comment.getCommentText()+" -> "+comment.getPublisher());
    }
}
