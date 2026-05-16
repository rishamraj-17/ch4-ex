package repositories;

public interface CommentRepository {
    public void storeCommentInPostgreSQL(String text, String author);
}
