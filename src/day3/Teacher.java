package day3;

public class Teacher extends User{
    private String subject;
    public Teacher(String id,String name,String subject){
        super(id,name);
        this.subject=subject;
    }
    @Override
    public void showInfo(){
        System.out.println("老师："+name+" 科目："+subject);
    }
    @Override
    public void login(){
        System.out.println("老师："+name+"登陆成功");
    }
}
