// Generic class
class Holder<T> {
    private T value;

    // Setter
    public void setValue(T value) {
        this.value = value;
    }

    // Getter
    public T getValue() {
        return value;
    }
}

public class GenericTest {

    public static void main(String[] args) {

        // Holder for Integer
        Holder<Integer> intHolder = new Holder<>();
        intHolder.setValue(123);

        // Holder for String
        Holder<String> stringHolder = new Holder<>();
        stringHolder.setValue("Hello Java");

        
        System.out.println("Integer value: " + intHolder.getValue());
        System.out.println("String value: " + stringHolder.getValue());
    }
}

