
public class Discount {
    public static void main(String[] args) {
        int discount = 10;
        int price = 500;
        int ans = findDisc(discount, price);
        System.out.println(ans);
    }

    public static int findDisc(int dis, int price) {
        int discount = (price) - (500 / 10);
        return discount;
    }
}
