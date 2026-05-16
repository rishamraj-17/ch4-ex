package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import proxies.CommentNotificationProxies;
import proxies.GmailCommentNotificationProxies;
import repositories.CommentRepository;
import repositories.PostgreSQLCommentRepository;
import services.CommentServices;

@Configuration
@ComponentScan(basePackages = {"proxies", "repositories","services"})
public class ProjectConfig {

}
