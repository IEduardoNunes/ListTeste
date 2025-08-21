package main;

import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import main.entities;

public class application {
    public static void main(String[] args) throws Exception {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<entities> list = new ArrayList<>();

        System.out.println("How many employees will be registered? ");
        int n = sc.nextInt();
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.println("Employee " + (i+1) + "#");
            System.out.print("Id: ");
            int id = sc.nextInt();
            while (hasId(list, id)) {
                System.out.println("Id already taken, try again.");
                id = sc.nextInt();
            }
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            entities ent = new entities(id, name, salary);
            list.add(ent);
        }
        System.out.println();

        System.out.print("Enter the employee id that will have salary increase: ");
        int idsalary = sc.nextInt();
        entities ent = list.stream().filter(x -> x.getId() == idsalary).findFirst().orElse(null);

        if (ent == null) {
            System.out.println("Employee id does not exist.");
        }else {
            System.out.print("Enter the percentage: ");
            double percent = sc.nextDouble();
            ent.increaseSalary(percent);
        }
        System.out.println();

        for (entities x : list) {
            System.out.println(x);
        }


        sc.close();
    }

    public static boolean hasId(List<entities> list, int id) {
        entities ent = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return ent != null;
    }
}
