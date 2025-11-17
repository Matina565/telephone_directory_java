import java.util.Scanner;

class Contact {
    String name;
    String phoneNumber;
    String address;
    String email;

    public Contact(String name, String phoneNumber, String address, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.email = email;
    }
}

class Node {
    Contact contact;
    Node next;

    public Node(Contact contact) {
        this.contact = contact;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    public LinkedList() {
        head = null;
    }

    public void addContact(Contact contact) {
        Node newNode = new Node(contact);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void displayContacts() {
        Node current = head;
        while (current != null) {
            System.out.println("Name: " + current.contact.name);
            System.out.println("Phone: " + current.contact.phoneNumber);
            System.out.println("Address: " + current.contact.address);
            System.out.println("Email: " + current.contact.email);
            System.out.println("---------------------");
            current = current.next;
        }
    }

    public boolean deleteContact(String name) {
        if (head == null) return false;

        if (head.contact.name.equalsIgnoreCase(name)) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null && !current.next.contact.name.equalsIgnoreCase(name)) {
            current = current.next;
        }

        if (current.next == null) return false;

        current.next = current.next.next;
        return true;
    }

    public Contact searchContact(String name) {
        Node current = head;
        while (current != null) {
            if (current.contact.name.equalsIgnoreCase(name)) return current.contact;
            current = current.next;
        }
        return null;
    }
}

public class TelephoneDirectory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList[] hashTable = new LinkedList[26]; // 26 buckets for A-Z

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Quit");

            System.out.print("\nEnter your choice: ");
            String input = scanner.nextLine();
            int choice;

            // Handle invalid input
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number from 1 to 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phoneNumber = scanner.nextLine();
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    Contact newContact = new Contact(name, phoneNumber, address, email);
                    int hashIndex = hashFunction(name);
                    if (hashTable[hashIndex] == null) {
                        hashTable[hashIndex] = new LinkedList();
                    }
                    hashTable[hashIndex].addContact(newContact);
                    System.out.println("Contact added successfully.");
                    break;

                case 2:
                    System.out.println("\nTelephone Directory:");
                    System.out.println("---------------------");
                    displayAllContacts(hashTable);
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String nameToSearch = scanner.nextLine();
                    Contact foundContact = searchContact(hashTable, nameToSearch);
                    if (foundContact != null) {
                        displayContact(foundContact);
                    } else {
                        System.out.println("Contact not found: " + nameToSearch);
                    }
                    break;

                case 4:
                    System.out.print("Enter name to delete: ");
                    String nameToDelete = scanner.nextLine();
                    int deleteHashIndex = hashFunction(nameToDelete);
                    if (hashTable[deleteHashIndex] != null) {
                        if (hashTable[deleteHashIndex].deleteContact(nameToDelete)) {
                            System.out.println("Contact deleted: " + nameToDelete);
                        } else {
                            System.out.println("Contact not found: " + nameToDelete);
                        }
                    } else {
                        System.out.println("Contact not found: " + nameToDelete);
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("You have quit the program.");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number from 1 to 5.");
            }
        }
        scanner.close();
    }

    public static int hashFunction(String name) {
        char firstChar = Character.toLowerCase(name.charAt(0));
        return firstChar - 'a';
    }

    public static void displayAllContacts(LinkedList[] hashTable) {
        for (LinkedList list : hashTable) {
            if (list != null) {
                list.displayContacts();
            }
        }
    }

    public static Contact searchContact(LinkedList[] hashTable, String name) {
        int hashIndex = hashFunction(name);
        if (hashTable[hashIndex] != null) {
            return hashTable[hashIndex].searchContact(name);
        }
        return null;
    }

    public static void displayContact(Contact contact) {
        System.out.println("Contact found:");
        System.out.println("Name: " + contact.name);
        System.out.println("Phone: " + contact.phoneNumber);
        System.out.println("Address: " + contact.address);
        System.out.println("Email: " + contact.email);
        System.out.println("---------------------");
    }
}
