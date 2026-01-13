package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Part2Main {

     static void main() {

        List<Person> people = List.of(
                new Person("Amina", 22, "Stockholm", true),
                new Person("Erik", 17, "Uppsala", true),
                new Person("Noah", 34, "Stockholm", false),
                new Person("Sara", 29, "Gothenburg", true),
                new Person("Lina", 41, "Malmö", false),
                new Person("Omar", 19, "Stockholm", true)
        );

        // 1. Filter active people
        System.out.println("Active: " +
                people.stream().filter(Person::isActive).toList());

        // 2. Map names
        System.out.println("Names: " +
                people.stream().map(Person::getName).toList());

        // 3. Count adults
        System.out.println("Adult count: " +
                people.stream().filter(p -> p.getAge() >= 18).count());

        // 4. Sort by age
        System.out.println("Sorted by age: " +
                people.stream().sorted(Comparator.comparing(Person::getAge)).toList());

        // 5. First active in Stockholm
        Optional<Person> first = people.stream()
                .filter(Person::isActive)
                .filter(p -> p.getCity().equalsIgnoreCase("Stockholm"))
                .findFirst();
        System.out.println("First active in Stockholm: " + first);

        // Optional tasks

        System.out.println("Active adults: " +
                people.stream().filter(Person::isActive).filter(p -> p.getAge() >= 18).toList());

        System.out.println("Active in Stockholm: " +
                people.stream().filter(Person::isActive)
                        .filter(p -> p.getCity().equalsIgnoreCase("Stockholm")).toList());

        System.out.println("Inactive over 30: " +
                people.stream().filter(p -> !p.isActive())
                        .filter(p -> p.getAge() > 30).toList());

        System.out.println("Unique cities: " +
                people.stream().map(Person::getCity).distinct().sorted().toList());

        System.out.println("Unique first letters: " +
                people.stream().map(p -> p.getName().substring(0, 1))
                        .distinct().sorted().toList());

        System.out.println("Formatted: " +
                people.stream()
                        .map(p -> p.getName() + " (" + p.getAge() + ") - " + p.getCity())
                        .toList());

        System.out.println("Emails: " +
                people.stream()
                        .map(p -> p.getName().toLowerCase() + "@example.com")
                        .toList());
    }
}
