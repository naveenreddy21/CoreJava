package basicPrograms;

public class SwitchExample {

    public static void main(String[] args) {
        String click = "Tv";

        switch (click){

            case "Fan":
                System.out.println("Fan Turned on!!");
                break;
            case "Bulb":
                System.out.println("Bulb Turned on");
                break;
            default:
                System.out.println("No switch found");
        }
    }
}
