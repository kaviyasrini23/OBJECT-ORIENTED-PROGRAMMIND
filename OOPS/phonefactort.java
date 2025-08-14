class PhoneFactory {
    public static void main(String[] args) {
        Phone m1 = new Phone("samsung", 300000, "blue", "277 gb", "127gb");
        m1.details();
        
        Phone m2 = new Phone("redmi", 3000000, "black", "120 gb", "128gb");
        m2.details();
    }
}
