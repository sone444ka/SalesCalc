package app;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.GERMANY);

        String product1 = "smartphone";
        int quantity1 = 157;
        double price1 = 77.4102548;
        int days1 = 5;

        double totalSales1 = quantity1 * price1;
        double salesPerDay1 = totalSales1 / days1;

        System.out.printf(
                "Product No 1: " + product1 + ",\n" +
                        "total sales for " + days1 + " days is EUR %.2f,\n" +
                        "sales by day is EUR %.2f.\n",
                totalSales1, salesPerDay1
        );

        String product2 = "laptop";
        int quantity2 = 85;
        double price2 = 123.374706;
        int days2 = 7;

        double totalSales2 = quantity2 * price2;
        double salesPerDay2 = totalSales2 / days2;

        System.out.printf(
                "Product No 2: " + product2 + ",\n" +
                        "total sales for " + days2 + " days is EUR %.2f,\n" +
                        "sales by day is EUR %.2f.\n",
                totalSales2, salesPerDay2
        );
    }
}
