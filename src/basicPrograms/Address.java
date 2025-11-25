package basicPrograms;

import java.util.Scanner;

public class Address {
    static int doorNO;
    static String street;
    static String locality;
    static String state;
    static int pincode;
    public static void main (String args []){
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter doornumber" );
        doorNO=scanner.nextInt();
        System.out.println("enter street");
        street=scanner.next();
        System.out.println("enter locality");
        locality=scanner.next();
        System.out.println("enter state");
        state=scanner.next();
        System.out.println("enter pincode");
        pincode=scanner.nextInt();
        Address address = new Address();
        String  fullAddress = address.fullAddress(doorNO, street, locality, state, pincode);
        System.out.println(fullAddress);
    }
    public String fullAddress(int doorNO, String street, String locality, String state, int pincode ){

        return doorNO +", ".concat(street).concat(", ").concat(locality).concat(", ")
                .concat(state).concat(", ").concat(String.valueOf(pincode));
    }

    public void m1(){
        System.out.println("m1");
    }


}

