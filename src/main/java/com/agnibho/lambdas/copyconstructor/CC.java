package com.agnibho.lambdas.copyconstructor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CC {
    public static void main(String[] args) {

        Person before = new Person("Ken Kousen");

//        List<Person> people = Stream.of(before)
//                .collect(Collectors.toList());

        List<Person> people = Stream.of(before)
                .map(Person::new)
                .collect(Collectors.toList());

        Person after = people.get(0);

        System.out.println(before == after);

        before.setName("Venkat S");
        System.out.println(after.getName());
    }
}
