package exercises.exercise3.patterns.interpreter;

import java.util.List;

/** Evaluates an e-shop product filter represented as an expression tree. */
public final class InterpreterDemo {

    private InterpreterDemo() {
    }

    public static void run() {
        List<Product> products = List.of(
                new Product("Office Laptop", Category.LAPTOP, 18_990, true),
                new Product("Gaming Laptop", Category.LAPTOP, 42_990, true),
                new Product("Budget Phone", Category.PHONE, 6_990, true),
                new Product("Old Phone", Category.PHONE, 4_990, false),
                new Product("Wireless Mouse", Category.ACCESSORY, 590, true));

        // (LAPTOP or PHONE) and price < 20000 and in stock
        Expression filter = new AndExpression(
                new OrExpression(new CategoryIs(Category.LAPTOP), new CategoryIs(Category.PHONE)),
                new AndExpression(new PriceBelow(20_000), new InStock()));

        for (Product product : products) {
            if (filter.interpret(product)) System.out.println(product);
        }
    }

    private enum Category { LAPTOP, PHONE, ACCESSORY }

    private record Product(String name, Category category, int price, boolean inStock) {
        public String toString() { return name + " (" + category + ", " + price + " CZK)"; }
    }

    private interface Expression {
        boolean interpret(Product product);
    }

    private record CategoryIs(Category category) implements Expression {
        public boolean interpret(Product product) { return product.category() == category; }
    }

    private record PriceBelow(int limit) implements Expression {
        public boolean interpret(Product product) { return product.price() < limit; }
    }

    private record InStock() implements Expression {
        public boolean interpret(Product product) { return product.inStock(); }
    }

    private record AndExpression(Expression left, Expression right) implements Expression {
        public boolean interpret(Product product) { return left.interpret(product) && right.interpret(product); }
    }

    private record OrExpression(Expression left, Expression right) implements Expression {
        public boolean interpret(Product product) { return left.interpret(product) || right.interpret(product); }
    }
}
