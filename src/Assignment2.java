import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Assignment2 {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(5);
        arr.add(20);
        arr.add(15);
        arr.add(25);

        arr.add(2, 12);

        for(int ele: arr){
            System.out.println(ele);
        }

        if(arr.contains(15)) System.out.println("15 is present in the list");
        else System.out.println("15 is not present in the list");

        Collections.sort(arr);

        arr.remove((Integer) 5);
        System.out.println(arr);
        System.out.println(arr.size());
    }
}
