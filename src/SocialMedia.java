public class SocialMedia {
    public static void main(String[] args){
        User user1= new User(1,"ali","ali@gmail.com");
        User user2=new User(2,"bob","bob@gmail.com");

        user1.follow();
        user1.follow();
        user2.follow();

        Post post1=new Post(101,"Hello!",user1);
        Post post2=new Post(102,"My last Post",user2);

        post1.likePost();
        post2.likePost();
        post2.likePost();

        System.out.println(user1);
        System.out.println(user2);
        System.out.println(post1);
        System.out.println(post2);

        if (user1.getFollowersCount() > user2.getFollowersCount()) {
            System.out.println(user1.getUsername() + " has more followers than " + user2.getUsername());
        } else {
            System.out.println(user2.getUsername() + " has more followers than " + user1.getUsername());
        }
    }
}
