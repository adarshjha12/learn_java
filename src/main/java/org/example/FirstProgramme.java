import java.util.Scanner;

public class FirstProgramme {
    public static void main(String[] args) {
        System.out.print("Please enter your name:");
        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();

        System.out.println("hello "+ name);

        if (name.startsWith("a")) {
            System.out.println("you are a grade");
        } else if(name.startsWith("b")){
            System.out.println("you are b grade");
        }
    }
}