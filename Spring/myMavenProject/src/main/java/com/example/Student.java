package com.example;

public class Student {
    private int Id;
    private String  Name;
    private String Location;
    private int age;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Student(int id, String name, String location, int age) {
        Id = id;
        Name = name;
        Location = location;
        this.age = age;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("Id=").append(Id);
        sb.append(", Name=").append(Name);
        sb.append(", Location=").append(Location);
        sb.append(", age=").append(age);
        sb.append('}');
        return sb.toString();
    }
    // default construct to create beans file load

    public Student(){

    }
}
