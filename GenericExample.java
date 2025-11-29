class GenericExample {

    
    public static <T> void printData(T data) {
        System.out.println("Value: " + data);
    }

    public static void main(String[] args) {

        
        printData(100);          // Integer
        printData("Hello");      // String
        printData(99.99);        // Double
    }
}
