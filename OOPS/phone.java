class Phone {
    String name;
    double price;
    String color;
    String ram;
    String storage;
    static String owner = "kavi";

    // Constructor inside the class
    Phone(String name, double price, String color, String ram, String storage) {
        this.name = name;
        this.price = price;
        this.color = color;
        this.ram = ram;
        this.storage = storage;
    }

    //  Method inside the class
    public void details() {
        System.out.println("phno name :" + name);
        System.out.println("phno price :" + price);
        System.out.println("phno color :" + color);
        System.out.println("phno ram :" + ram);
        System.out.println("phno storage:" + storage);
        System.out.println("phno owner:" + owner);
    }
}
