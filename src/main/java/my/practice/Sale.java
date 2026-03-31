package my.practice;

public class Sale {
    private String productName;
    private int sum;
    private String customerEmail;
    public Sale(String productName, int sum, String customerEmail) {
        this.productName = productName;
        this.sum = sum;
        this.customerEmail = customerEmail;
    }

    public int getSum() {
        return sum;
    }
    public String getCustomerEmail() {
        return customerEmail;
    }
    public String getProductName() {
        return productName;
    }
}
