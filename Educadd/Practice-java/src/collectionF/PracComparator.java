package collectionF;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {
    private String name;
    private double gpa;

    public String getName() {  //getter
        return name;
    }

    public Student(String name, double gpa) {  //setter
        this.name = name;
        this.gpa = gpa;
    }

    public double getGpa() {  //getter
        return gpa;
    }


  public int compareTo(Student other){
        return Double.compare(this.gpa, other.gpa);
    }

}


public class PracComparator {
    public static void main(String[] args) {
        List<Student> student = new ArrayList<>();
        student.add(new Student("Alice", 3.8));
        student.add(new Student("Bob", 3.7));
        student.add(new Student("cahrlie", 3.5));

     student.sort(null);

      // with lambda function
        student.sort((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()));

      for(Student s: student){
           System.out.println(s.getName() +" " + s.getGpa());
       }


    }
}
