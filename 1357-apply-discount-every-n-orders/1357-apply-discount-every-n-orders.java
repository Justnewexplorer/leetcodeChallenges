
import java.util.*;

class Cashier {

    private int n;
    private int discount;
    private int count;
    private HashMap<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.count = 0;

        priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        double bill = 0;

        // Calculate subtotal
        for (int i = 0; i < product.length; i++) {
            bill += priceMap.get(product[i]) * amount[i];
        }

        // Count the current customer
        count++;

        // Apply discount to every nth customer
        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}


/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */