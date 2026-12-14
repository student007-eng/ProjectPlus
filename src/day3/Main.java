package day3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        User s=new Student("01","Mike",78);
        User t=new Teacher("02","Marry","数学");
        List<User> users=new ArrayList<>();
        users.add(s);
        users.add(t);
        users.forEach(user->{
            user.showInfo();
        });
        s.login();
        t.login();
    }
    public static void testLogin(Loginable user){
        user.login();
    }
}
