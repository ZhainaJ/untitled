import java.util.Scanner;

public class SocialMedia {

    /** Reads a whole number; asks again instead of crashing on letters. */
    static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Reads a non-empty line of text. */
    static String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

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

        int searchLikes = readInt(scanner, "Enter likes to search: ");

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
            for (int j = 0; j < posts.length - 1 - i; j++) {   // last i items are already sorted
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

            int choice = readInt(scanner, "Choose option: ");

            switch (choice) {

                case 1 -> {
                    String username = readText(scanner, "Username: ");

                    String email = readText(scanner, "Email: ");

                    UserDB_create.createUser(username, email);
                }

                case 2 -> UserDB_create.readUsersSortedByName();

                case 3 -> {
                    String username = readText(scanner, "Enter username: ");

                    String email = readText(scanner, "Enter new email: ");

                    UserDB_create.updateUser(username, email);

                }

                case 4 -> {
                    int id = readInt(scanner, "User ID to delete: ");

                    UserDB_create.deleteUser(id);
                }

                case 5 -> {
                    String content = readText(scanner, "Post content: ");

                    int likes = readInt(scanner, "Likes: ");

                    int userId = readInt(scanner, "User ID: ");

                    PostDB_create.createPost(content, likes, userId);
                }

                case 6 -> PostDB_create.readPostsSortedByLikes();

                case 7 -> {
                    int postId = readInt(scanner, "Post ID: ");

                    int likes = readInt(scanner, "New likes: ");

                    PostDB_create.updatePostLikes(postId, likes);
                }

                case 8 -> {
                    int postId = readInt(scanner, "Post ID to delete: ");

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
