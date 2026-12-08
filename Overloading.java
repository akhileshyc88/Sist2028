class Shopping {
    void bill(int price) {
        System.out.println("Total: " + price);
    }

    void bill(int price, int quantity) {
        System.out.println("Total: " + price * quantity);
    }
}

class Overloading {
    public static void main(String[] args) {
        Shopping obj = new Shopping();

        obj.bill(500);
        obj.bill(500, 3);
    }
}