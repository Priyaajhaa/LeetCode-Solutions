
class Cashier {

    private int n;
    private int discount;
    private int count;
    private int[] products;
    private int[] prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        this.count = 0;
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0.0;

        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < products.length; j++) {
                if (product[i] == products[j]) {
                    total += prices[j] * amount[i];
                    break;
                }
            }
        }

        count++;

        if (count % n == 0) {
            total = total - (total * discount / 100.0);
        }

        return total;
    }
}
