public class Order {
    private String dish;
    private int table;

    public Order(String dish, int table) {
        this.dish = dish;
        this.table = table;
    }

    public String getDish() { return dish; }
    public int getTable() { return table; }

    @Override
    public String toString() {
        return dish + " for table no:" + table;
    }
}