public class Main {
    public static void main(String[] args) {
        int[] stocks = {7, 1, 5, 3, 6, 4};
        Stock stock = new Stock(stocks);
        System.out.println(stock.getMaxProfit());
    }
}