import java.util.Scanner;

public class test {
    private int a;
    private int b;

    public test(int x, int y) {
        this.a = x;
        this.b = y;
    }

    public int produit() {
        return (this.a) * (this.b);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Rentrez le premier Int");
        int x = scn.nextInt();
        System.out.println("Rentrez le deuxième Int");
        int y = scn.nextInt();
        scn.close();
        
        test Salut = new test(x, y);
        int res = Salut.produit();
        System.out.println("Le produit des 2 parametres est : "+res+"\n");
    }
}


