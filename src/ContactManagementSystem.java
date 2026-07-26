import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementSystem {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    //Adding Contact
    public static void addContact(){
        System.out.print("Enter name: ");;
        String name = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter email: ");;
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact Added Successfully!");
    }

    public static void viewContacts(){
        if (contacts.isEmpty()){
            System.out.println("No Contacts Found!");
        }

        for (Contact contact : contacts){
            contact.displayContact();
        }
    }

    public static void searchContact(){
        System.out.print("Enter Name to Search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (Contact contact : contacts){
            if (contact.getName().equalsIgnoreCase(searchName)){
                contact.displayContact();
            }
        }
        if (!found){
            System.out.println("Contact Not Found!");
        }
    }

    public static void updateContact(){
        System.out.print("Enter Name to Update: ");
        String name = sc.nextLine();

        for (Contact contact: contacts){
            if (contact.getName().equalsIgnoreCase(name)){

                System.out.print("New Phone: ");
                contact.setPhoneNumber(sc.nextLine());

                System.out.print("New email: ");
                contact.setEmail(sc.nextLine());

                System.out.print("Contact Updated!");
                return;
            }
        }
        System.out.println("Contact not Found!");
    }

    public static void deleteContacts(){
        System.out.print("Enter Name to Delete: ");
        String name = sc.nextLine();

        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)){
                contacts.remove(i);
                System.out.println("Contacts Deleted!");
                return;
            }
            System.out.println("Contact Not Found!");
        }
    }

    public static void main(String[] args) {
        int choice;

        do{
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                case 1 -> addContact();
                case 2 -> viewContacts();
                case 3 -> searchContact();
                case 4-> updateContact();
                case 5 -> deleteContacts();
                case 6 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid Choice!");
            }
        }
        while (choice != 6);
    }

}
