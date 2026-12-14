package day4;

import day3.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentStreamTest {
    public static void main(String[] args) {
        List<Student> students=new ArrayList<>();
        students.add(new Student("01","Tim",89));
        students.add(new Student("02","Jack",91));
        students.add(new Student("03","Jim",57));
        students.add(new Student("04","Tina",100));
        students.add(new Student("05","Bob",67));
        students.stream().filter(s->s.getScore()>=90).forEach(s->{
            System.out.println("大于90分的学生有："+s.getName());
        });
        long count=students.stream().filter(s->s.getScore()<60).count();
        System.out.println("不及格的学生有："+count+"个");
        double average=students.stream().mapToDouble(Student::getScore)
                .average().orElse(0);
        System.out.println("平均成绩："+average);
        Student topStu=students.stream().sorted(
                Comparator.comparingDouble(Student::getScore).reversed())
                .findFirst().orElse(null);
        System.out.println("成绩最高的学生是："+topStu.getName());
        students.stream().map(Student::getName).forEach(System.out::println);
    }
}
