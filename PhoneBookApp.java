import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PhoneBookApp {

    // Nama file penyimpanan
    static final String FILE_NAME = "phone.txt";

    // Scanner untuk input user
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Membuat data awal otomatis
        createDefaultContacts();

        int choice;

        do {
            // Menu utama
            System.out.println("\n===== PHONE BOOK MENU =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose menu: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addContact();
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 5:
                    System.out.println("Program closed.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // Membuat kontak default
    public static void createDefaultContacts() {

        try {

            File file = new File(FILE_NAME);

            // Jika file belum ada, buat file dan isi data awal
            if (!file.exists()) {

                BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

                writer.write("Angga - 08123456789");
                writer.newLine();

                writer.write("Sumbul - 08234567890");
                writer.newLine();

                writer.write("Bahlul - 08345678901");
                writer.newLine();

                writer.close();
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method untuk menambah kontak
    public static void addContact() {

        try {
            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter phone number: ");
            String phone = input.nextLine();

            // Cek nomor duplikat
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(phone)) {
                    System.out.println("Phone number already exists!");
                    reader.close();
                    return;
                }
            }

            reader.close();

            // Simpan ke file
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));

            writer.write(name + " - " + phone);
            writer.newLine();

            writer.close();

            System.out.println("Contact saved successfully.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method untuk melihat semua kontak
    public static void viewContacts() {

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            System.out.println("\n===== CONTACT LIST =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("phone.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method untuk mencari kontak
    public static void searchContact() {

        try {
            System.out.print("Enter name or phone number to search: ");
            String keyword = input.nextLine().toLowerCase();

            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            boolean found = false;

            System.out.println("\n===== SEARCH RESULT =====");

            while ((line = reader.readLine()) != null) {

                if (line.toLowerCase().contains(keyword)) {
                    System.out.println(line);
                    found = true;
                }
            }

            reader.close();

            if (!found) {
                System.out.println("Contact not found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("phone.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Method untuk menghapus kontak
    public static void deleteContact() {

        try {
            System.out.print("Enter contact name or phone number to delete: ");
            String keyword = input.nextLine().toLowerCase();

            File file = new File(FILE_NAME);

            BufferedReader reader = new BufferedReader(new FileReader(file));

            ArrayList<String> contacts = new ArrayList<>();

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {

                if (line.toLowerCase().contains(keyword)) {
                    found = true;
                    continue;
                }

                contacts.add(line);
            }

            reader.close();

            // Tulis ulang file setelah delete
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (String contact : contacts) {
                writer.write(contact);
                writer.newLine();
            }

            writer.close();

            if (found) {
                System.out.println("Contact deleted successfully.");
            } else {
                System.out.println("Contact not found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("phone.txt file not found.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}