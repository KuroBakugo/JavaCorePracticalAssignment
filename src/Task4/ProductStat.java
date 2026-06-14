package Task4;

public class ProductStat {
    private String product;
    private double totalCost;

    public ProductStat(String product, double totalCost) {
        this.product = product;
        this.totalCost = totalCost;
    }

    public String getProduct() {
        return product;
    }

    public double getTotalCost() {
        return totalCost;
    }
}
