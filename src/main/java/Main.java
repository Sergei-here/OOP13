public class Main {

    public static void main(String[] args) {

        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Line original = new Line(p1, p2);
        Line cloned = original.clone();
        System.out.println("Сравнение ссылок: " + (original == cloned));
        System.out.println("Сравнение координат: " + (original.equals(cloned)));
    }
}
