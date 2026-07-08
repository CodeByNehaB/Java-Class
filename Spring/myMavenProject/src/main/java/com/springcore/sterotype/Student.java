package com.springcore.sterotype;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;



import java.util.List;

@Component("ob") // path of the package or class
@Scope("prototype")
public class Student {
    @Value("Durgesh singh")  //value of studnet name
    private String studentName;  // student name attribute
    @Value("Lucknow")            // value of city
    private String city;        //student city attribute
   @Value("#{temp}")            //in the temp multiple value will be store based of the standalone
    private List<String> address;  // student address attribute
// gettter, setter, and tostring
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<String> getAddress() {
        return address;
    }

    public void setAddress(List<String> address) {
        this.address = address;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentName='").append(studentName).append('\'');
        sb.append(", city='").append(city).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
