package org.example;

import java.util.ArrayList;
import java.util.List;

public class PersonProcessor {

    public List<Person> findPeople(List<Person> people, PersonRule rule) {
        List<Person> result = new ArrayList<>();
        for (Person p : people) {
            if (rule.test(p)) {
                result.add(p);
            }
        }
        return result;
    }

    public void applyToMatching(List<Person> people, PersonRule rule, PersonAction action) {
        for (Person p : people) {
            if (rule.test(p)) {
                action.apply(p);
            }
        }
    }
}