import java.util.ArrayList;
import java.util.List;

public class list_example {
    public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		list.add(3);
		list.add(5);
		list.add(7);
        list.add(9);
        System.out.println(list.get(3));
        System.out.print(list);
	}
}
