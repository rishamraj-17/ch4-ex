package proxies;

import models.Comment;
import org.springframework.stereotype.Component;

@Component
public class GmailCommentNotificationProxies implements CommentNotificationProxies{
    public void sendNotificationGmail(Comment comment){
        System.out.println("Sending out Gmail notification for : "+comment.getCommentText());
    }
}
