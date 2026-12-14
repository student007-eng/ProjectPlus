package day1_day2;

import java.util.*;

public class StudentManager {
    private final List<Student> list=new ArrayList<>();
    private final Set<String> ids=new HashSet<>();
    public void addStudent(Student s){
        if(ids.contains(s.getId())){
            System.out.println("学号已存在");
        }else {
            list.add(s);
            ids.add(s.getId());
        }
    }
    public void showAllStudents(){
        for(Student s:list){
            System.out.println(s.getName());
        }
    }
    public Student findById(String id){
        for(Student s:list){
            if(id!=null && id.equals(s.getId())){
                return s;
            }
        }
        return null;
    }
    public void delStudentById(String id){
        Student s=findById(id);
        if(s==null){
            System.out.println("该学生不存在");
            return;
        }
        list.remove(s);
        ids.remove(s.getId());
        System.out.println("删除成功");
    }
    public void changeScore(String id,double newScore){
        Student s=findById(id);
        if(s==null){
            System.out.println("该学生不存在");
            return;
        }
        s.setScore(newScore);
        System.out.println("修改成功");
    }
    public void getAverScore(){
        if(list.isEmpty()){
            System.out.println("当前没有学生");
            return;
        }
        double sum=0.0;
        for(Student s:list) {
            sum += s.getScore();
        }
        double ave=sum/list.size();
        System.out.println("平均成绩是："+ave);
    }
    public void findByParam(int start,int end){
        if(start<0 || start>100 || end<0 || end>100 || start>end){
            System.out.println("范围不合法");
        }
        list.forEach(s->{
            if(s.getScore()>=start && s.getScore()<=end){
                System.out.println(s.getName()+":"+s.getScore());
            }
        });
    }
    public void sortByScore(){
        Collections.sort(list,(s1,s2)->Double.compare(s2.getScore(),s1.getScore()));
    }
}
