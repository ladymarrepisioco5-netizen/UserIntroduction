import java.util.Scanner;
public class Main{
    public static void main(String[] args)

    {
        Scanner input = new Scanner(System.in);

        System.out.print("What is your Name?: ");
        String name = input.nextLine();

        System.out.print("How old are you?: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("What is your favorite hobby?: ");
        String hobby = input.nextLine();

        System.out.println("Nice to meet you " + name + "!" );
        System.out.println("You are " + age + "years old and love " + hobby + "." );
    }
}