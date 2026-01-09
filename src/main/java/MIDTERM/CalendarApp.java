package MIDTERM;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CalendarApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Event> events = new ArrayList<Event>();

        while (true) {
            System.out.println("\n=== კალენდარის მენიუ ===");
            System.out.println("1. ახალი ივენთის დამატება");
            System.out.println("2. ივენთების ძიება თარიღით");
            System.out.println("3. ივენთის სტატუსის შეცვლა");
            System.out.println("4. ყველა ივენთის ნახვა (სორტირებით)");
            System.out.println("0. გასვლა");
            System.out.print("შეიყვანეთ არჩევანი: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("გთხოვთ შეიყვანოთ რიცხვი!");
                continue;
            }

            if (choice == 0) {
                System.out.println("პროგრამა დასრულდა. ნახვამდის!");
                break;
            }

            if (choice == 1) {

                System.out.print("შეიყვანეთ ივენთის სახელი: ");
                String name = sc.nextLine();

                System.out.print("შეიყვანეთ ივენთის აღწერა: ");
                String desc = sc.nextLine();

                LocalDate date;
                while (true) {
                    System.out.print("შეიყვანეთ თარიღი (yyyy-MM-dd): ");
                    try {
                        date = LocalDate.parse(sc.nextLine());
                        break;
                    } catch (DateTimeParseException e) {
                        System.out.println("თარიღის ფორმატი არასწორია!");
                    }
                }

                events.add(new Event(name, desc, date));
                System.out.println("ივენთი დაემატა!");

            } else if (choice == 2) {

                LocalDate date;
                while (true) {
                    System.out.print("შეიყვანეთ თარიღი (yyyy-MM-dd): ");
                    try {
                        date = LocalDate.parse(sc.nextLine());
                        break;
                    } catch (DateTimeParseException e) {
                        System.out.println("თარიღის ფორმატი არასწორია!");
                    }
                }

                boolean found = false;
                for (int i = 0; i < events.size(); i++) {
                    if (events.get(i).getDate().equals(date)) {
                        System.out.println(events.get(i));
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("ამ თარიღზე ივენთები ვერ მოიძებნა.");
                }

            } else if (choice == 3) {

                if (events.size() == 0) {
                    System.out.println("ივენთები არ არსებობს.");
                    continue;
                }

                for (int i = 0; i < events.size(); i++) {
                    System.out.println((i + 1) + ". " + events.get(i));
                }

                System.out.print("აირჩიეთ ნომერი: ");
                int num;
                try {
                    num = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("არასწორი ნომერი!");
                    continue;
                }

                if (num < 1 || num > events.size()) {
                    System.out.println("არასწორი არჩევანი!");
                    continue;
                }

                events.get(num - 1).setDone();
                System.out.println("სტატუსი შეიცვალა!");

            } else if (choice == 4) {

                if (events.size() == 0) {
                    System.out.println("ივენთები არ არსებობს.");
                    continue;
                }


                for (int i = 0; i < events.size() - 1; i++) {
                    for (int j = i + 1; j < events.size(); j++) {

                        if (events.get(i).getDate().isAfter(events.get(j).getDate())) {
                            Event temp = events.get(i);
                            events.set(i, events.get(j));
                            events.set(j, temp);
                        }

                    }
                }

                System.out.println("\n=== ყველა ივენთი (თარიღით სორტირებული) ===");
                for (int i = 0; i < events.size(); i++) {
                    System.out.println((i + 1) + ". " + events.get(i));
                }

            } else {
                System.out.println("არასწორი არჩევანი!");
            }
        }
    }
}