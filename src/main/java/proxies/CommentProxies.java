package proxies;

public class CommentProxies implements CommentNotificationProxies{
    public void sendNotificationGmail(){
        System.out.println("Sending out Gmail");
    }
}
