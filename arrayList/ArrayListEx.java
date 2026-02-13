package arrayList;
/**
 * ArrayList is a resizable array, which can be found in the java.util package.
 * The difference between a built-in array and an ArrayList in Java, is that the size of an array cannot be modified (if you want to add or remove elements to/from an array, you have to create a new one).
 * While an ArrayList can be resized dynamically, and elements can be added and removed after the ArrayList has been created.
 * The ArrayList class has many useful methods, such as add(), remove(), clear(), size(), etc.
 * The ArrayList class is found in the java.util package, so you have to import it before you can use it.
 * The ArrayList class is a part of the Java Collections Framework.
 */

import java.util.ArrayList;

public class ArrayListEx {
    public static void main(String[] args){
        int [] a = new int[10];
        ArrayList<Integer> arr = new ArrayList<Integer>();// array list of objects type
        ArrayList<String> arrStr = new ArrayList<String>(); //array list of string type
        int sum = 0;

        //adding values to array list
        arr.add(5);
        arr.add(0);
        arr.add(6);
        arr.add(3);
        arr.add(2);

        //add element 8 to index 1
        arr.add(1,8); 

        //remove 0 from array list
        arr.remove(new Integer(0));

        //adding strings to arrStr
        arrStr.add("Hello");
        arrStr.add("World");
        arrStr.add("Java");

        for (int i = 0; i < arr.size(); i++){
            sum = sum + (int)arr.get(i); // type casting to int
        }

        System.out.println("Sum of elements in arr: " + sum);

        System.out.println(arrStr);
    }
}