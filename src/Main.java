//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*int i = 200;
        while (true) {
            if (i % 17 == 0) {
                System.out.println(i);
                break;
            }
            i++;
        }
        int max=0;
        for (int i = 1; i<=5000; i++) {
            if (i %39==0) {
                if (i >max) max=i;
            }
        }
        System.out.println(max);*/

        /*int countMonth = 0;
        double sum = 1000;
        int answerA = 0;
        int answerB = 0;

        while (true) {
            sum *= 1.02;
            if ((sum * 0.02) > 30) {
                if (answerA == 0) {
                    answerA = countMonth;
                }

            }
            if (sum > 1200) {
                if (answerB == 0) {
                    answerB = countMonth;
                }
            }
            countMonth++;

            if (answerA != 0 && answerB != 0) break;
        }
        System.out.println(answerA);
        System.out.println(answerB);*/

        /*for (int i = 0; i < 100; i++) {
            for (int j = 0; i < 100; j++) {
                System.out.println("i= " + i + "j= " + j);
            }
        }*/

        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j < 5 - i; j++) {
                System.out.print((i + 5) + " ");
            }
            System.out.println();
        }
    }
}