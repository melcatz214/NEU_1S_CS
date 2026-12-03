import java.util.Scanner;
class Bills {
    String item;
    double price;
    double discount;
    double tax;
    double totalPayment;
    BillPrep(String itemname, double itemprice, double itemdiscount, double itemtax) {
        item = itemname;
        price = itemprice;
        discount = itemdiscount;
        tax = itemtax;
    }
    void calculateBill() {
        totalPayment = price - discount + tax;
    }
    void displayBill() {
        System.out.println("Total Payment: " + totalPayment);
    }
}
public class Bills {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter item: ");
        String item = input.nextLine();
        System.out.print("Enter price: ");
        double price = input.nextDouble();
        System.out.print("Enter discount: ");
        double discount = input.nextDouble();
        System.out.print("Enter tax: ");
        double tax = input.nextDouble();
        BillPrep bill = new BillPrep(item, price, discount, tax);
        bill.calculateBill();
        bill.displayBill();
        input.close();
    }
}
