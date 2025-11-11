import java.util.Scanner;
public class Runner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthSystem auths = new AuthSystem();
        String name, password;
        double budget;
        System.out.println("\n======= Budget Management System =======\n");

    
        while(true) {
            System.out.println("\n0. Exit\n1. Login\n2. Sign-up");
            System.out.print("\nEnter your choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Username : ");
                    name = sc.nextLine();
                    System.out.print("Password : ");
                    password = sc.nextLine();
                    auths.login(name, password);
                    break;
            
                case 2:
                    System.out.print("Username : ");
                    name = sc.nextLine();

                    System.out.print("Password : ");
                    password = sc.nextLine();

                    System.out.print("Budget : ");
                    budget = sc.nextDouble();

                    auths.registerUser(name, password, budget);
                    break;
                
                case 0:
                    System.out.println("Thanks for using Our System");
                    sc.close();
                    return;
                default:
                    break;
            }
        }
        
    }
}
