import java.util.*;
                                            // CLASS AND OBJECT SORTING USING COMPARABLE // 

    /*class Student implements Comparable<Student> {
        int id;
        String name;
        int marks;
        Student(int id , String name, int marks){
            this.id = id;
            this.name = name;
            this.marks  = marks;
        }
        public int compareTo(Student s){
            return this.marks - s.marks;
        }

    }
    public class comparable{
        public static void main(String[] args){
            ArrayList <Student> students = new ArrayList<>();
            students.add(new Student(101,"Priya",90));
            students.add(new Student(102,"Divya",80));
            students.add(new Student(103,"Adrian",95));
            students.add(new Student(104,"Ryan",65));
            Collections.sort(students);
            for(Student s: students){
                System.out.println(s.id+" "+s.name+" "+s.marks);
            }

        }
    }/* */

                                                               // EMPLOYEE SALARY //

    class employee implements Comparable<employee>{
        int empID;
        String name;
        int salary;
        employee(int empID, String name , int salary){
            this.empID = empID;
            this.name= name;
            this.salary = salary;
        }
        public int compareTo(employee e){
            return this.name.compareTo(e.name);
        }

    }
    public class comparable{
        public static void main(String[] args){
            ArrayList <employee> employees = new ArrayList<>();
            employees.add(new employee(301,"Bob",200000));
            employees.add(new employee(302,"Dora",40000));
            employees.add(new employee(303,"Doll",70000));
            Collections.sort(employees);
            for(employee e : employees){
                System.out.println(e.empID+" "+e.name+" "+e.salary);
            }
        }
    }