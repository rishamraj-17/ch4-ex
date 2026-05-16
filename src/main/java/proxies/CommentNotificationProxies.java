package proxies;

import models.Comment;

public interface CommentNotificationProxies {
    public void sendNotificationGmail(Comment comment);
}
