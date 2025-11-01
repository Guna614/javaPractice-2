package cognizant.javaPrcatice;

public class Activity32 {
    public static void main(String[] args) {
        double item1 = 10.0;
        double item2 = 20.0;
        double item3 = 30.0;
        double total_cost = item1 + item2 + item3;

        int discountPercent = 10;
        double discountAmt = total_cost * ((double) discountPercent / 100);
        double finalBill = total_cost - discountAmt;

        System.out.println("Total Cost: " + total_cost);
        System.out.println("Discount Percent: " + discountPercent);
        System.out.println("Discount Amount: " + discountAmt);
        System.out.println("Final Bill: " + finalBill);
    }
}
