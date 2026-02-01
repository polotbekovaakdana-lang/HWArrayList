package homeworkArrayList;

import java.util.ArrayList;

public class ArrayListStringForI {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("Melon");
        list.add("Coconut");
        list.add("Pineapple");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
