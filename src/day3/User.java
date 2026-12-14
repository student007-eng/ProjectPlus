package day3;

public abstract class User implements Loginable{
    protected String id;
    protected String name;
    public User(String id,String name){
        this.id=id;
        this.name=name;
    }

    //定义抽象方法，子类必须重写该方法
    public abstract void showInfo();
}
