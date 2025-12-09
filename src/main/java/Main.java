public class Main {

    public static void main(String[] args) throws CloneNotSupportedException {
        Point original = new Point(1, 2);
        Point cloned = original.clone();
        System.out.println(original == cloned);
        System.out.println(original.equals(cloned));
    }
}
