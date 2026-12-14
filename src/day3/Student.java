package day3;

public class Student extends User{
    private double score;
    public Student(String id,String name,double score){
        super(id,name);
        this.score=score;
    }
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public double getScore(){
        return this.score;
    }
    @Override
    public void showInfo(){
        System.out.println("学生："+name+" 成绩："+score);
    }
    @Override
    public void login(){
        System.out.println("学生："+name+"登录成功");
    }
}
