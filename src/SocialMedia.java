import java.util.Scanner;

public class SocialMedia {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Post[] posts = {
                new Post(1, "Hello", 10),
                new Post(2, "Java", 30),
                new Post(3, "Social Media", 20)
        };

        SocialItem_PC item1 = new User(1, "zhaina");
        SocialItem_PC item2 = new Post(4, "Polymorphism", 15);

        item1.display();
        item2.display();

        System.out.print("Enter likes to search: ");
        int searchLikes = scanner.nextInt();

        for (int i = 0; i < posts.length; i++) {
            if (posts[i].getLikes() == searchLikes) {
                System.out.println("Found: " + posts[i]);
            }
        }

        System.out.println("Filtered posts (likes > 15):");
        for (int i = 0; i < posts.length; i++) {
            if (posts[i].getLikes() > 15) {
                System.out.println(posts[i]);
            }
        }

        for (int i = 0; i < posts.length - 1; i++) {
            for (int j = 0; j < posts.length - 1; j++) {
                if (posts[j].getLikes() > posts[j + 1].getLikes()) {
                    Post temp = posts[j];
                    posts[j] = posts[j + 1];
                    posts[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted posts by likes:");
        for (int i = 0; i < posts.length; i++) {
            System.out.println(posts[i]);
        }

        scanner.close();

        UserDB_create.createUser("zhaina", "zhaina@mail.com");
        UserDB_create.readUsersSortedByName();
        UserDB_create.updateUser(1, "new@mail.com");
        UserDB_create.deleteUser(1);
    }
}
