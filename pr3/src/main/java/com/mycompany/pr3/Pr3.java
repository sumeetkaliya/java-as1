/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pr3;

import java.util.Hashtable;
import java.util.Scanner;

public class Pr3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataTable table = null;

        while (true) {
            System.out.println("\n=== DataTable Menu ===");
            System.out.println("1. Create Table");
            System.out.println("2. Insert Value");
            System.out.println("3. Get Value");
            System.out.println("4. Insert Row");
            System.out.println("5. Insert Column");
            System.out.println("6. Delete Row");
            System.out.println("7. Delete Column");
            System.out.println("8. Set Foreground Color");
            System.out.println("9. Set Background Color");
            System.out.println("10. Set Font");
            System.out.println("11. Populate from Hashtable");
            System.out.println("12. Display Table");
            System.out.println("13. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter rows: ");
                        int rows = sc.nextInt();
                        System.out.print("Enter columns: ");
                        int cols = sc.nextInt();
                        sc.nextLine(); // consume newline
                        table = new DataTable(rows, cols);
                        System.out.println("Table created successfully!");
                        break;

                    case 2:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Row: ");
                        int r = sc.nextInt();
                        System.out.print("Column: ");
                        int c = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Value: ");
                        String val = sc.nextLine();
                        table.insertValue(r, c, val);
                        System.out.println("Value inserted!");
                        break;

                    case 3:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Row: ");
                        r = sc.nextInt();
                        System.out.print("Column: ");
                        c = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.println("Value: " + table.getValue(r, c));
                        break;

                    case 4:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Position: ");
                        int pos = sc.nextInt();
                        sc.nextLine(); // consume newline
                        table.insertRow(pos);
                        System.out.println("Row inserted!");
                        break;

                    case 5:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Position: ");
                        pos = sc.nextInt();
                        sc.nextLine(); // consume newline
                        table.insertColumn(pos);
                        System.out.println("Column inserted!");
                        break;

                    case 6:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Position: ");
                        pos = sc.nextInt();
                        sc.nextLine(); // consume newline
                        table.deleteRow(pos);
                        System.out.println("Row deleted!");
                        break;

                    case 7:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Position: ");
                        pos = sc.nextInt();
                        sc.nextLine(); // consume newline
                        table.deleteColumn(pos);
                        System.out.println("Column deleted!");
                        break;

                    case 8:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Foreground color: ");
                        String color = sc.nextLine();
                        table.setForeground(color);
                        System.out.println("Foreground set!");
                        break;

                    case 9:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Background color: ");
                        color = sc.nextLine();
                        table.setBackground(color);
                        System.out.println("Background set!");
                        break;

                    case 10:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        System.out.print("Font: ");
                        String font = sc.nextLine();
                        table.setFont(font);
                        System.out.println("Font set!");
                        break;

                    case 11:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        Hashtable<String, String> ht = new Hashtable<>();
                        System.out.print("Number of entries: ");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Key: ");
                            String key = sc.nextLine();
                            System.out.print("Value: ");
                            String value = sc.nextLine();
                            ht.put(key, value);
                        }
                        table.populateFromHashtable(ht);
                        System.out.println("Table populated!");
                        break;

                    case 12:
                        if (table == null) { System.out.println("Create table first!"); break; }
                        table.display();
                        break;

                    case 13:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid option!");
                }
            } catch (TableException e) {
                System.out.println("TableException: " + e.getMessage());
            }
        }
    }
}
