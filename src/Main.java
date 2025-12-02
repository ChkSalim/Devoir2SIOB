import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();

            }while(choix < 0 || choix > 2);

            switch(choix)
            {
                case 1 :

                    Random random = new Random();

                    int[] tabACompresse = new int[10];
                    // A vous de jouer


                    for (int i = 0; i < tabACompresse.length; i++) {
                        tabACompresse[i] = random.nextInt(2);
                    }

                    System.out.println("Contenu du tableau à compresser");
                    for (int valeur : tabACompresse) {
                        System.out.print(valeur + " - ");
                    }
                    System.out.println();

                    System.out.println("Contenu du tableau compressé");

                    int chiffre = 1;

                    for (int i = 1; i < tabACompresse.length; i++) {
                        if (tabACompresse[i] == tabACompresse[i - 1]) {
                            chiffre++;
                        } else {

                            System.out.print(chiffre + " - ");
                            chiffre = 1;
                        }
                    }

                    System.out.print(chiffre + " - ");
                    System.out.println();



                    break;
                case 2 :

                    Random random1 = new Random();

                    int[] resultat = new int[6];
                    int somme = 0;
                    int gain = 0;
                    int nbPartie = 0;
                    // A vous de jouer

                    //do {

                        for (int i = 0; i < resultat.length; i++) {
                            resultat[i] = random1.nextInt(6);
                        }
                        for (int valeur : resultat) {
                            System.out.print(valeur + " - ");
                            somme = somme + valeur;
                            nbPartie = nbPartie++;
                            gain = gain++;
                        }


                        if (somme > 20) {
                            System.out.println();
                            System.out.println("Somme : " + somme + "  Gain : 3 ");

                        }
                        if (somme < 20) {
                            System.out.println();
                            System.out.println("Somme : " + somme + "  Gain : 2 ");

                        }

                        System.out.println();


                   // }while (gain < 15 );




                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}
