package basicPrograms;

import java.security.Key;

public class KeywordsExample {

    public static void main(String[] args) {
        //Variable Declaration --> Primitive Data types
        int a =12;
        float b = 13.45f;
        double c = 122.35;
        char ch = 'N';
        String name = "Naveen";
        byte d = 127;
        boolean isCorrect = true;
        System.out.println(KeyOccurrence.myVal);
        System.out.println("a: "+ a++); //a =12;  postIncrementation
        System.out.println("a: "+ a++); // a=13
        System.out.println("a : "+ ++a);  // a= 14   Pre Incrementation

        System.out.println("a : "+ --a);
        System.out.println("a : "+ a--);
        //for
        for (int i =0; i<=a; i++){  //repetetive task
            System.out.println("I is: "+ i);
        }

        //While
        int i =0;
        System.out.println("A before starting while: "+ a);
        while(i < a){
            System.out.println("i is in while: "+ i);
            ++i;
        }
        //dowhile
        i =14;
        do{
            System.out.println("I in do while: "+ i);
            i++;
        }while(i < a);

        KeywordsExample keywordsExample = new KeywordsExample();
        String fullName = keywordsExample.fullName("Naveen", "Reddy");
        System.out.println(fullName);

    }

    public static String fullName(String firstName, String lastName){
        return firstName.concat(" "+lastName);
    }



}
