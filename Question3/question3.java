package Question3;

public class question3 {
    public static void main(String[] args) {
        Food food        = new Food("Beef Rendang", 15000);
        Food regularMenu = new RegularMenu("Chicken Ramen", 20000);
        Food specialMenu = new SpecialMenu("Fiery Fried Rice", 80000);

        food.getInfo();
        System.out.println();
        regularMenu.getInfo();
        System.out.println();
        specialMenu.getInfo();
    }

    static class Food {
        private String name;
        private int basePrice;
        private static final int LABOUR_COST = 5000;

        public Food(String name, int basePrice) {
            if (basePrice >= 1000000) {
                throw new IllegalArgumentException("Base price must be below 1000000");
            }
            this.name      = name;
            this.basePrice = basePrice;
        }

        public int calcPrice() {
            return basePrice + LABOUR_COST;
        }

        public void getInfo() {
            System.out.println("Name: " + name);
            System.out.println("Price: " + calcPrice());
        }

        public String getName()     { return name; }
        public int getBasePrice()   { return basePrice; }
    }

    static class RegularMenu extends Food {
        private static final int TAX = 10000;

        public RegularMenu(String name, int basePrice) {
            super(name, basePrice);
        }

        @Override
        public int calcPrice() {
            return super.calcPrice() + TAX;
        }
    }

    static class SpecialMenu extends Food {
        private static final int TAX = 20000;

        public SpecialMenu(String name, int basePrice) {
            super(name, basePrice);
        }

        @Override
        public int calcPrice() {
            return super.calcPrice() + TAX;
        }
    }
}