import java.util.Scanner;

public class TempConvertor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Temperature in Celcius= ");
        float c = input.nextFloat();

        float Fahrenheit = (float) (c * 1.8) + 32;

        System.out.println("Fahrenheit= " + Fahrenheit);

    }
}