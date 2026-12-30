import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class ChatMessageQueue {

    public static void main(String[] args) {

        Queue<String> messages = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Chat Message Queue System ---");
            System.out.println("1. Send Message");
            System.out.println("2. Receive Message");
            System.out.println("3. Display Pending Messages");
            System.out.println("4. Check Queue Status");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter your message: ");
                    String msg = sc.nextLine();

                    messages.offer(msg);

                    System.out.println("Message sent successfully!");
                    break;

                case 2:
                    if (messages.isEmpty()) {
                        System.out.println("No messages available.");
                    } else {
                        String received = messages.poll();
                        System.out.println("Received Message: " + received);
                    }
                    break;

                case 3:
                    if (messages.isEmpty()) {
                        System.out.println("No pending messages.");
                    } else {
                        System.out.println("Pending Messages:");
                        for (String m : messages) {
                            System.out.println(m);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Total Pending Messages: "
                            + messages.size());
                    System.out.println("Queue Empty: "
                            + messages.isEmpty());
                    break;

                case 5:
                    System.out.println("Exiting Chat System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}