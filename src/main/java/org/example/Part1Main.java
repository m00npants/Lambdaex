package org.example;


import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Part1Main {

     static void main() {

        List<Person> people = List.of(
                new Person("Amina", 22, "Stockholm", true),
                new Person("Erik", 17, "Uppsala", true),
                new Person("Noah", 34, "Stockholm", false),
                new Person("Sara", 29, "Gothenburg", true),
                new Person("Lina", 41, "Malmö", false),
                new Person("Omar", 19, "Stockholm", true)
        );

        // Rules
        PersonRule isActive = Person::isActive;
        PersonRule isAdult = p -> p.getAge() >= 18;
        PersonRule livesInStockholm = p -> p.getCity().equalsIgnoreCase("Stockholm");

        // Actions
        PersonAction printName = p -> System.out.println(p.getName());
        PersonAction sendEmail = p -> System.out.println("Send email to " + p.getName());

        // filterPeople
        System.out.println("Active people: " + filterPeople(people, isActive));

        // Rule composition
        PersonRule activeAndAdult = p -> isActive.test(p) && isAdult.test(p);
        PersonRule adultOrStockholm = p -> isAdult.test(p) || livesInStockholm.test(p);
        PersonRule notActive = p -> !isActive.test(p);

        System.out.println("Active & adult: " + filterPeople(people, activeAndAdult));
        System.out.println("Adult OR Stockholm: " + filterPeople(people, adultOrStockholm));
        System.out.println("Not active: " + filterPeople(people, notActive));

        // PersonProcessor
        PersonProcessor processor = new PersonProcessor();
        System.out.println("Active in Stockholm: " +
                processor.findPeople(people, p -> p.isActive() && p.getCity().equals("Stockholm")));

        System.out.println("Send email to active adults:");
        processor.applyToMatching(people, activeAndAdult, sendEmail);

        // Using Predicate + Consumer
        Predicate<Person> predActive = Person::isActive;
        Consumer<Person> consumerPrint = p -> System.out.println(p.getName());

        System.out.println("Using Predicate + Consumer:");
        for (Person p : people) {
            if (predActive.test(p)) {
                consumerPrint.accept(p);
            }
        }
    }

    public static List<Person> filterPeople(List<Person> people, PersonRule rule) {
        return people.stream().filter(rule::test).toList();
    }
}