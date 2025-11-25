package basicPrograms;

import java.security.Key;

public class ClassExample {
    //instance variables
    int a =10;
    final int c =12;
    //static Variable
    static int b =13;

    public void m1(){
        //local variable
        int a =12;
        System.out.println(a);
        System.out.println(this.a);
    }

    public void m2(){
        System.out.println(b);  //static Variable
        System.out.println(a);  //non static variable
    }

    public static void main(String[] args) {
        ClassExample classExample = new ClassExample();
        System.out.println("Static Varaible: "+ b);  //static Variable
        classExample.m1();
        classExample.m2();
        String firstName = "Siva";
        String lastName = "Reddy";

        String fullName = KeywordsExample.fullName(firstName, lastName);
        System.out.println(fullName);
    }
}
