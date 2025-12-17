public class Post {
    private int postID;
    private int likes;
    private String content;
    private User author;

    public Post(int postID, String content, User author) {
        this.postID = postID;
        this.content = content;
        this.likes = 0;
        this.author = author;

    }

    public int getPostID() {
        return postID;
    }

    public void setPostID(int postID) {
        this.postID = postID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getLikes() {
        return likes;
    }

    public User getAuthor() {
        return author;
    }

    public void likePost() {
        likes++;
    }

    public String toString() {
        return "Post{id=" + postID + ", content='" + content + '\'' + ", likes=" + likes + ",author=" + auther.getUsername() + '}';
    }

}

