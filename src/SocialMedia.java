import java.util.Scanner;

public class SocialMedia {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ===== EXISTING ARRAY + POLYMORPHISM PART (UNCHANGED) =====
        Post[] posts = {
                new Post(1, "Hello", 10, 1),
                new Post(2, "Java", 30, 2),
                new Post(3, "Social Media", 20, 3)
        };

        SocialItem_PC item1 = new User(1, "zhaina", "javaex@mail.com");
        SocialItem_PC item2 = new Post(4, "Polymorphism", 15, 3);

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

        // ===== NEW PART: DATABASE CRUD MENU =====
        boolean running = true;

        while (running) {
            System.out.println("\n=== DATABASE CRUD MENU ===");
            System.out.println("1. Create User");
            System.out.println("2. Read Users");
            System.out.println("3. Update User Email");
            System.out.println("4. Delete User");
            System.out.println("5. Create Post");
            System.out.println("6. Read Posts");
            System.out.println("7. Update Post Likes");
            System.out.println("8. Delete Post");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1 -> {
                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    UserDB_create.createUser(username, email);
                }

                case 2 -> UserDB_create.readUsersSortedByName();

                case 3 -> {
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter new email: ");
                    String email = scanner.nextLine();

                    UserDB_create.updateUser(username, email);

                }

                case 4 -> {
                    System.out.print("User ID to delete: ");
                    int id = scanner.nextInt();

                    UserDB_create.deleteUser(id);
                }

                case 5 -> {
                    System.out.print("Post content: ");
                    String content = scanner.nextLine();

                    System.out.print("Likes: ");
                    int likes = scanner.nextInt();

                    System.out.print("User ID: ");
                    int userId = scanner.nextInt();

                    PostDB_create.createPost(content, likes, userId);
                }

                case 6 -> PostDB_create.readPostsSortedByLikes();

                case 7 -> {
                    System.out.print("Post ID: ");
                    int postId = scanner.nextInt();

                    System.out.print("New likes: ");
                    int likes = scanner.nextInt();

                    PostDB_create.updatePostLikes(postId, likes);
                }

                case 8 -> {
                    System.out.print("Post ID to delete: ");
                    int postId = scanner.nextInt();

                    PostDB_create.deletePost(postId);
                }

                case 0 -> {
                    running = false;
                    System.out.println("Exiting program 👋");
                }

                default -> System.out.println("Invalid option ❌");
            }
        }

        scanner.close();
    }
}
