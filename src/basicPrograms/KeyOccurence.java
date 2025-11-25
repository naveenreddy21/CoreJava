//comment section
/* Find a count of the key occurrence in the Name
* */
//package section
package basicPrograms;

//import Section
//when we are using the already created java classes, we have to import
// it first to use in the class


class KeyOccurrence{

    //instance variables
    static int myVal =10;
    int b =20;
    //methods
    public int increment(int val){
        return ++val;
    }
    //main
    public static void main(String[] args) {
        //local variables
        int a = 20;
        int ss =20;
        //object Creation
        KeyOccurrence keyOccurrence = new KeyOccurrence();
        int result = keyOccurrence.increment(keyOccurrence.myVal);
        int result2 = keyOccurrence.increment(a);
        System.out.println("Result 1 and Result 2 : "+ result + " "+ result2);
        System.out.println("Instance Variable: "+ keyOccurrence.myVal);
        System.out.println("Local Variable: "+a);
    }


}



