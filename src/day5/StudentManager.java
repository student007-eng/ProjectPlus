package day5;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    List<Student> list=new ArrayList<>();
    public void addStudent(String name,double score){
        if(name==null || name.trim().isEmpty()){//空字符串不是null，也要判断
            throw new IllegalArgumentException("姓名不能为空！");
        }
        else if(score<0 || score>100){
            throw new IllegalArgumentException("成绩不合法！");
        }else{
            Student s=new Student(name,score);
            list.add(s);
        }
    }
    public void saveToFile() throws IOException {
        try(FileWriter writer=new FileWriter("student.txt")){
            for(Student s:list){
                writer.write(s.getName()+","+s.getScore()+"\n");
            }
            System.out.println("写入成功");
        }catch(IOException e){
            System.out.println("写入失败："+e.getMessage());
        }
    }
    public void readFromFile()throws IOException{
        try(BufferedReader reader=new BufferedReader(new FileReader("student.txt"))){
            list.clear();
            String line;
            while((line=reader.readLine())!=null){
                String[] arr=line.split(",");
                String name=arr[0];
                double score=Double.parseDouble(arr[1]);
                Student s=new Student(name,score);
                list.add(s);
            }
            System.out.println("读取成功");
        }catch(IOException e){
            System.out.println("读取失败："+e.getMessage());
        }
    }

    public static void main(String[] args) throws IOException{
        StudentManager manager=new StudentManager();
        try{
            manager.addStudent("张三",90);
            manager.addStudent("张四",60);
            manager.addStudent("",110);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("本次录入结束");
        }
        manager.saveToFile();
        manager.readFromFile();
    }
}
