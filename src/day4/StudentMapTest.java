package day4;

import day3.Student;

import java.util.HashMap;
import java.util.Map;

public class StudentMapTest {
    public static void main(String[] args) {
        Map<String, Student> map = new HashMap<>();
        day3.Student s1 = new day3.Student("1004", "Tim", 78);
        day3.Student s2 = new day3.Student("1005", "Jim", 90);
        day3.Student s3 = new day3.Student("1006", "Linda", 100);
        map.put("1004", s1);
        map.put("1005", s2);
        map.put("1006", s3);
        Student s=map.get("1005");
        boolean exists=map.containsKey("1003");
        map.remove("1004");
        for(Map.Entry<String,Student>entry:map.entrySet()){
            System.out.println("学号："+entry.getKey());
            System.out.println("姓名："+entry.getValue().getName());
        }
    }
}
