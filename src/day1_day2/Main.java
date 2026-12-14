package day1_day2;

public class Main {
    public static void main(String[] args){
        Student s1=new Student("Tom",18,"01",90.0);
        Student s2=new Student("Tim",19,"02",80.0);
        Student s3=new Student("Marry",18,"03",100.0);
        StudentManager stman=new StudentManager();
        stman.addStudent(s1);
        stman.addStudent(s2);
        stman.addStudent(s3);
        stman.showAllStudents();
    }
}
