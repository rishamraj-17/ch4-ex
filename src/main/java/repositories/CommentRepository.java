package repositories;

import models.Comment;

public interface CommentRepository {
    public void storeCommentInPostgreSQL(Comment comment);
}
