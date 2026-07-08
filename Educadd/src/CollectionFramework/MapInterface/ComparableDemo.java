package CollectionFramework.MapInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
/*
comparator
Comparable defines natural ordering of objects and is used by Collections.sort() through compareTo().
 */
public class ComparableDemo {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();
        list.add(new Student("Charlie", 1.5));
        list.add(new Student("bob", 3.7));
        list.add(new Student("Alice", 5.6));
        list.add(new Student("Akshit", 3.9));
       // System.out.println(list);
        /*
         * Sorting students list
         * Uses compareTo() method of Student class
         */
       Collections.sort(list);

        System.out.println("Students sorted by GPA:");
        for (Student s : list) {
            System.out.println(s.getName() + " - " + s.getGpa());
        }

        /*
         * Integer already implements Comparable
         * Natural order sorting
         */
        List<Integer> numbers = new ArrayList<>();
        numbers.add(2);
        numbers.add(1);
        numbers.add(99);

        numbers.sort(null); // same as Collections.sort(numbers)
        System.out.println("Sorted numbers: " + numbers);
    }
}

class Student implements Comparable<Student> {

    private String name;
    private double gpa;


    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    /*
     * compareTo():
     * returns:
     * negative → this < other
     * zero     → this == other
     * positive → this > other
     *
     * Sorting students by GPA (ascending)
     */
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }
}

