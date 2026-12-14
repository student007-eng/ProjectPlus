package day4;

import day3.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentSortTest {
    public static void main(String[] args) {
        List<Student> students=new ArrayList<>();
        students.add(new Student("01","Tim",89));
        students.add(new Student("02","Jack",99));
        students.add(new Student("03","Jim",99));
        students.add(new Student("04","Tina",100));
        students.add(new Student("05","Bob",67));
//        students.sort((s1,s2)->Double.compare(s1.getScore(),s2.getScore()));
//        students.forEach(student->{
//            System.out.println("学号："+student.getId()+" "+
//                    "姓名："+student.getName()+" "+
//                    "成绩："+student.getScore());
//        });
//        students.sort((s1,s2)->Double.compare(s2.getScore(),s1.getScore()));
//        students.forEach(student->{
//            System.out.println("学号："+student.getId()+" "+
//                    "姓名："+student.getName()+" "+
//                    "成绩："+student.getScore());
//        });
        students.sort(Comparator.comparingDouble(Student::getScore)
                .reversed().thenComparing(Student::getName));
        students.forEach(student->{
            System.out.println("学号："+student.getId()+" "+
                    "姓名："+student.getName()+" "+
                    "成绩："+student.getScore());
        });
    }
}
