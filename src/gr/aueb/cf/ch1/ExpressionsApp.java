package gr.aueb.cf.ch1;

public class ExpressionsApp {

    static void main(String[] args) {
        int wallet = 50;
        int productCost = 10;
        int productsCount = 5;
        int totalCost = 0;

        totalCost = productCost *  productsCount;
        wallet -= totalCost;

        productsCount++; // productsCount = productsCount + 1;
        productCost--;
        wallet +=100; // wallet = wallet + 100;

        System.out.printf("Product Count = %d, Product cost = %d\n", productsCount, productCost);
        System.out.printf("Wallet: %d", wallet);
    }

}
