import java.util.Scanner;

public class Day1 {



    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int[] zaehler = new int[1000];

        while (in.hasNextInt()) {
            int zahl = in.nextInt();
            zaehler[zahl]++;
        }
        int first = 0;
        int second = 0;
        int third = 0;
        int lowest = 0;
        int secondLowest = 0;
        int thirdLowest = 0;

        int firstCount = 0;
        int secondCount = 0;
        int thirdCount = 0;
        int lowestCount = 1000;
        int secondlowestCount = 1000;
        int thirdlowestCount = 1000;

        for (int i = 0; i < zaehler.length; i++){
            if(zaehler[i] > firstCount){
                third = second;
                thirdCount = secondCount;
                second = first;
                secondCount = firstCount;
                first = i;
                firstCount = zaehler[i];
            }
            else if (zaehler[i] > secondCount) {
                third = second;
                thirdCount = secondCount;
                second = i;
                secondCount = zaehler[i];
            }
            else if (zaehler[i] > thirdCount) {
                third = i;
                thirdCount = zaehler[i];
            }
            if(zaehler[i] < lowestCount && zaehler[i] >= 1){
                thirdLowest = secondLowest;
                thirdlowestCount = secondlowestCount;
                secondLowest = lowest;
                secondlowestCount = lowestCount;
                lowest = i;
                lowestCount = zaehler[i];
            }
            else if (zaehler[i] < secondlowestCount && zaehler[i] >= 1) {
                thirdLowest = secondLowest;
                thirdlowestCount = secondlowestCount;
                secondLowest = i;
                secondlowestCount = zaehler[i];
            }
            else if (zaehler[i] < thirdlowestCount && zaehler[i] >= 1) {
                thirdLowest = i;
                thirdlowestCount = zaehler[i];
            }
        }
        System.out.println(first * second * third);
        System.out.println(lowest * secondLowest * thirdLowest);

    }
}