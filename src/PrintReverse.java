/*public class DayNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter day name: ");
        String dayName = input.nextLine().toLowerCase();

        int dayNumber;

        switch (dayName) {
            case "saturday":
                dayNumber = 1;
                break;
            case "sunday":
                dayNumber = 2;
                break;
            case "monday":
                dayNumber = 3;
                break;
            case "tuesday":
                dayNumber = 4;
                break;
            case "wednesday":
                dayNumber = 5;
                break;
            case "thursday":
                dayNumber = 6;
                break;
            case "friday":
                dayNumber = 7;
                break;
            default:
                System.out.println("Invalid day name");
                input.close();
                return;
        }

        System.out.println("Day number is: " + dayNumber);

        input.close();
    }
}
*/

/*public class SmallestNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.print("Enter third number: ");
        int num3 = input.nextInt();

        int smallest;

        if (num1 <= num2 && num1 <= num3) {
            smallest = num1;
        } else if (num2 <= num1 && num2 <= num3) {
            smallest = num2;
        } else {
            smallest = num3;
        }

        System.out.println("Smallest number is: " + smallest);

        input.close();
    }
}*/
/*public class HelloLoop {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println("Hello");
        }
    }
}
*/
public class PrintReverse {

    public static void main(String[] args) {

        int i = 10;

        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }
}

    
