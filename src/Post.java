import java.util.Objects;

public class Post extends SocialItem_PC {

    private int id;
    private String content;
    private int likes;
    private int userId;


    public Post(int id, String content, int likes) {
        this.id = id;
        this.content = content;
        this.likes = likes;
        this.userId = userId;
    }

    public int getLikes() {
        return likes;
    }

    @Override
    public void display() {
        System.out.println(id + ", " + content + ", " + likes);
    }

    @Override
    public String toString() {
        return id + ", " + content + ", " + likes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Post)) return false;

        Post other = (Post) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}


