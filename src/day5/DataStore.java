package day5;

public class DataStore<T>{
    T data;
    public void setData(T data){
        this.data=data;
    }
    public T getData(){
        return this.data;
    }

    public static void main(String[] args) {
        DataStore<String> str=new DataStore<>();
        DataStore<Integer> inte=new DataStore<>();
        DataStore<Student> stu=new DataStore<>();
        str.setData("Hello Java");
        inte.setData(100);
        stu.setData(new Student("张三",90));
        System.out.println(str.getData());
        System.out.println(inte.getData());
        System.out.println(stu.getData().getName());
    }
}

