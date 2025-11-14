package SPSSiroky;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        String barvaV, znackaV;
        int hmotnostV, pocetDveriV, pocetNajetychKmV, velikostNadrzeV, maxRychlostV;
        Scanner sc = new Scanner(System.in);

        System.out.println("Zdravím!");
        System.out.println("Zde můžete zadat a uložit telemetrie vašeho vozidla.");
        System.out.println("Začneme jeho hmotností (v kg):");
        hmotnostV = sc.nextInt();

        System.out.println("Dobře, hmotnost by byla...");
        System.out.println("Teď napiš počet dveří vačeho vozidla:");
        pocetDveriV = sc.nextInt();

        System.out.println("Teď, kolik máš najetých km?");
        pocetNajetychKmV = sc.nextInt();

        System.out.println("Jaká je velikost vaší nádrže?");
        velikostNadrzeV = sc.nextInt();

        System.out.println("Jaká je maximální rychlost vašeho vozidla?");
        maxRychlostV = sc.nextInt();

        System.out.println("Následuje barva vašeho vozidla:");
        barvaV = sc.next();

        System.out.println("A nakonec jeho značka:");
        znackaV = sc.next();

        System.out.println("Móžeme přidat i nákladní prostor (v litrech):");
        int nakladniProstorNV = sc.nextInt();

        Osobak os = new Osobak();
        NakladniAuto nA= new NakladniAuto();
        os.setBarva(barvaV);
        os.getBarva();
        os.setHmotnost(hmotnostV);
        os.getHmotnost();
        os.setPocetDveri(pocetDveriV);
        os.getPocetDveri();
        os.setPocetNajetychKm(pocetNajetychKmV);
        os.getPocetNajetychKm();
        os.setVelikostNadrze(velikostNadrzeV);
        os.getVelikostNadrze();
        os.setMaxRychlost(maxRychlostV);
        os.getMaxRychlost();
        os.setZnacka(znackaV);
        os.getZnacka();
        nA.setNakladniProstor(nakladniProstorNV);
        os.telemetrie();
    }
}