import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char[][] pisk = {{'1','2','3'},{'4','5','6'},{'7','8','9'}};
        int pocitadlo = 0;

        do {
            char hrac = (pocitadlo % 2 == 1) ? 'o' : 'x';
            sachovnice(pisk);
            System.out.print("Hraje " + hrac + ",");
            System.out.println(" zvol pozici: ");
            if(substitute(pisk,scan,hrac)) {
                pocitadlo++;
            } else System.out.println("Neplatna pozice");

        } while(vyhodnot(pisk));
    }
    public static void sachovnice(char[][] pole) {
        System.out.println("__________");
        for (int col = 0; col < 3; col++) {
            for(int row=0; row<3; row++) {
                System.out.print(pole[col][row] + " | ");
            }
            System.out.println("\r\n__________");
        }
    }
    public static boolean substitute(char[][] pole, Scanner sc, char znak) {
        int index = 10;
        try {
            index = sc.nextInt();
        } catch (Exception e) {
            sc.nextLine();          // Vyčistenie bufferu
        }

        if(index < 10) {
            int x = (index + 2) % 3;
            int y = (index - 1) / 3;
              if((pole[y][x] != 'x') && (pole[y][x] != 'o')) {  // pole neni obsazene
                  pole[y][x] = znak;
                  return true;
              } else  return false;
        } else return false;
    }
    public static boolean vyhodnot(char[][] pole) {
        boolean res = false;   // pro res = true - ukonci hru
        for(int i=0; i<3; i++) {
            if((pole[0][i] == pole[1][i]) && (pole[1][i] == pole[2][i])) res = true;
            if((pole[i][0] == pole[i][1]) && (pole[i][1] == pole[i][2])) res = true;
        }
        if((pole[0][0] == pole[1][1]) && (pole[1][1] == pole[2][2])) res = true;
        if((pole[0][2] == pole[1][1]) && (pole[1][1] == pole[2][0])) res = true;
        if(res) {
            System.out.println("Vyhral jsi, gratuluji.");
            sachovnice(pole);
        } else {
            res = true;
            for(int i=0; i<9; i++) {
                char znak = pole[i/3][(i+1) % 3];
                if(znak != 'x' && znak != 'o') res = false; // volne pole - pokracujeme
            }
            if(res) {
                System.out.println("Je to remiza.");
                sachovnice(pole);
            }
        }
        return !res;
    }
}