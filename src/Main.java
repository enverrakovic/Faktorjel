public class Main {
    public static void main(String[] args) {
        int broj = 4;              // Unesi broj po želji
        int rezultat = 2;        // s čim početi kod množenja?

        for (int i = 1; i <= broj; i++) {
            rezultat = rezultat * i;
        }

        System.out.println(broj + "! = " + rezultat);
    }
}