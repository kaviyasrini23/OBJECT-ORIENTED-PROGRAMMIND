class bike {
    // state
    String name;
    double price;
    String color;
    static String owner="adhi";
    
    // constructor

    bike(String name , Double price , String color)
    {
        this.name =  name;
        this.price =  price;
        this.color =  color;
    }
    // behaviour
     void details(){
        System.out.println(" bike name:" + name);
        System.out.println(" bike price:" + price);
        System.out.println(" bike color:" + color);
        System.out.println("bike owner:" + owner);

    }

}