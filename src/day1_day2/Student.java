package day1_day2;

public class Student {
    private String name;
    private int age;
    private String studentId;
    private double score;
    public Student(String name, int age, String studentId, double score){
        this.name=name;
        this.age=age;
        this.studentId=studentId;
        this.score=score;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public String getId(){
        return this.studentId;
    }
    public double getScore(){
        return this.score;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setId(String id){
        this.studentId=id;
    }
    public void setScore(double score){
        if(score<0 || score>100){
            System.out.println("成绩不合法");
            return;
        }
        this.score=score;
    }
    public void study(){
        System.out.println(this.name+"正在学习Java!");
    }
    public void showInfo(){
        System.out.println("姓名："+name+"年龄："+age+"学号："+studentId+"成绩："+score);
    }
}
