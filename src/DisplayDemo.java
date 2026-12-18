class DisplayDemo {

    void display(int a) {
        System.out.println("Integer value: " + a);
    }

    void display(double a) {
        System.out.println("Double value: " + a);
    }

    void display(String a) {
        System.out.println("String value: " + a);
    }

    void display(Object a) {
        System.out.println("Object value: " + a);
    }

    public static void main(String[] args) {

        DisplayDemo obj = new DisplayDemo();

        obj.display(10);
        obj.display(25.5);
        obj.display("Hello Java");

        Integer num = 100;
        obj.display(num);

        obj.display(10.5f);
        obj.display('A');
    }
}