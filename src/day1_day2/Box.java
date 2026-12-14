package day1_day2;

import java.util.ArrayList;
import java.util.List;

public class Box<T>{
    private T value;
    public void setValue(T value){
        this.value=value;
    }
    public T getValue(){
        return this.value;
    }

    public static void main(String[] args) {
        Box<String> b1=new Box<>();
        Box<Integer> b2=new Box<>();

        List<Integer> numbers=new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        for(int i=0;i<numbers.size();i++){
            System.out.print(numbers.get(i)+" ");
        }
        System.out.println();
        for(int v:numbers){
            System.out.print(v);
        }
        numbers.forEach(n->{
            System.out.println(n);
        });
        numbers.removeIf(n->(n>30));
        System.out.println(numbers);
    }
}
