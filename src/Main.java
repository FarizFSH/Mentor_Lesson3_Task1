import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Milli parka xos gelmisiniz");
        System.out.println("Fealiyyet novunu secin");

        System.out.println("1- Hiking");
        System.out.println("2- Camping");
        System.out.println("3- Biking");
        System.out.println("4- cixish");

        int FN = sc.nextInt();
        if (FN == 1) {
            System.out.println("Hiking" + "Hec bir endirim yoxdur");
        } else if (FN == 2) {
            System.out.println("Camping" + "Cadir ve diger levazimatlara 15% edirim elde etdiniz");
        }else if (FN == 3) {
            System.out.println("Biking" + "Velosipedlere 25% edirim elde etdiniz");
        } else if (FN ==4) {
            System.out.println("sistemden cixis edin");
        }
        System.out.println("seciminizi edin");
        int secim = sc.nextInt();
        switch (secim) {
            case 1:
                System.out.println("Hiking" + "Hec bir endirim yoxdur");
                break;
            case 2:
                System.out.println("Camping" + "Cadir ve diger levazimatlara 15% edirim elde etdiniz");
                break;
            case 3:
                System.out.println("Biking" + "Velosipedlere 25% edirim elde etdiniz");
                break;
            case 4:
                System.out.println("sistemden cixis edin");
                break;
                default:
                    System.out.println("cixis etdiniz");
        }

    }
}