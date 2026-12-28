import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Arman", "Sultanov", "Developer", 250000.00);
        Employee employee2 = new Employee("Diana", "Karimova", "Designer", 180000.50);
        Student student1 = new Student("Aruzhan", "Nurgaliyeva", 2.45);
        Student student2 = new Student("Alikhan", "Omarov", 3.72);

        ArrayList<Person> people = new ArrayList<>();

        people.add(employee1);
        people.add(employee2);
        people.add(student1);
        people.add(student2);

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Payable person : people) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n",
                    person, person.getPaymentAmount());
        }
    }
}
