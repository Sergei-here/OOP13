public class Main {

    public static void main(String[] args) throws CloneNotSupportedException {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(5, 6);
        Point p4 = new Point(7, 8);

        PolyLine original = new PolyLine(p1, p2, p3, p4);
        PolyLine cloned = original.clone();

        System.out.println("Сравнение ссылок: " + (original == cloned));
        System.out.println("Сравнение координат: " + (original.equals(cloned)));
    }
}
