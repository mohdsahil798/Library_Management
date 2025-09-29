package LibrarayProject;

import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Date;
public class LibraryApp {
    public static void main(String[] args) throws SQLException {
        Library_service service = new Library_service();
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Book");
            System.out.println("2. Show Book");
            System.out.println("3. Register Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Show Issued Books");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice : ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    input.nextLine();
                    System.out.print("Enter Title : ");
                    String title = input.nextLine();
                    System.out.print("Enter Author : ");
                    String author = input.nextLine();
                    System.out.print("Enter quantity : ");
                    int quantity = input.nextInt();
                    service.addBook(title,author,quantity);
                    break;

                case 2:
                    service.showBooks();
                    break;
                case 3:
                    input.nextLine();
                    System.out.println("Enter name : ");
                    String name = input.nextLine();
                    System.out.println("Enter email : ");
                    String email = input.nextLine();
                    service.addMembers(name, email);
                    break;
                    case 4:
                        input.nextLine();
                        System.out.println("Enter Book Id : ");
                        int BookId = input.nextInt();
                        System.out.println("Enter Member Id : ");
                        int Member_id = input.nextInt();
                        input.nextLine();

                        System.out.println("Enter a date in a format YYYY-MM-DD");
                        String return_date = input.nextLine();
                        service.issueBook(BookId,Member_id,return_date);
                        break;
                case 5:
                    System.out.println("Enter a Transaction Id");
                    int transaction_id = input.nextInt();
                    service.returnBook(transaction_id);
                    break;
                case 6:
                    service.showIssuedBooks();
                    break;
                case 7:
                    System.out.println("Exiting....");
                    input.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");

            }
        }
    }
}
