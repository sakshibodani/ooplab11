import java.util.*;
//3044
public class Task4 {
    public static void sortList(List<? extends Number> list) {
        Collections.sort((List) list, new Comparator<Number>() {
            @Override
            public int compare(Number a, Number b) {
                return Double.compare(a.doubleValue(), b.doubleValue());
            }
        });
    }
    public static double calculateSum(List<? extends Number> list) {
        double sum=0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }
    public static double findMax(List<? extends Number> list) {
        double max = Double.NEGATIVE_INFINITY;

        for (Number n : list) {
            if (n.doubleValue() > max) {
                max = n.doubleValue();
            }
        }
        return max;
    }

    public static void main(String[] args) {

        List<Number> list = new ArrayList<>();
        list.add(10);
        list.add(5.5);
        list.add(3);
        list.add(20.8);
        list.add(7);
        sortList(list);
        double sum = calculateSum(list);
        double max = findMax(list);
        System.out.println("Sorted List:" + list);
        System.out.println("Sum: " + sum);
        System.out.println("Maximum: " + max);
    }
}
