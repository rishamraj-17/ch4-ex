package proxies;

import models.Comment;

public class CommentProxies implements CommentNotificationProxies{
    public void sendNotificationGmail(Comment comment){
        System.out.println("Sending out Gmail");
    }
}
