import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/main/resources/2022_2_input.txt");
        Scanner scanner = new Scanner(file);

        int suma = 0;
        while (scanner.hasNextLine()){
            suma += rozegraj(zamienTablice(rozdzielDwa(scanner.nextLine())));
        }
        System.out.println(suma);
    }

    public static String[] rozdzielLinie(String napis){
        return napis.split("\n");
    }

    public static char[] rozdzielDwa(String napis) {
        return new char[]{napis.split(" ")[0].charAt(0), napis.split(" ")[1].charAt(0)};
    }

    public static char zamien(char znak){
        if (znak == 'A' || znak == 'X'){
            return 'K';
        }
        if (znak == 'B' || znak == 'Y'){
            return 'P';
        }
        if (znak == 'C' || znak == 'Z'){
            return 'N';
        }
        return znak;
    }

    public static char[] zamienTablice(char[] znaki){
        char[] nowa = new char[znaki.length];

        for (int i = 0; i < znaki.length; i++){
            nowa[i] = zamien(znaki[i]);
        }

        return nowa;
    }

    public static int rozegraj(char[] wybor){
        if (wybor[0] == 'K'){
            if (wybor[1] == 'K') return 1 + 3;
            if (wybor[1] == 'P') return 2 + 6;
            if (wybor[1] == 'N') return 3;
        }
        if (wybor[0] == 'P'){
            if (wybor[1] == 'K') return 1;
            if (wybor[1] == 'P') return 2 + 3;
            if (wybor[1] == 'N') return 3 + 6;
        }
        if (wybor[0] == 'N'){
            if (wybor[1] == 'K') return 1 + 6;
            if (wybor[1] == 'P') return 2;
            if (wybor[1] == 'N') return 3 + 3;
        }
        return -1;
    }
}

// 12535 być winno