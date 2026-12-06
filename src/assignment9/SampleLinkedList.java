package assignment9;
import java.util.LinkedList;

public class SampleLinkedList {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<String>();

        students.add("Arwa");
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.add("Neva");

        System.out.print(students.get(2)); // Get specific value by index
        System.out.print(students.size()); // Length of LinkedList

        for (String name : students) {
            System.out.println(name);
        }

        students.remove(3); // Remove Joseph
        for (String name : students) {
            System.out.println(name);
        }

        students.set(3, "Dalia");
        for (String name : students) {
            System.out.println(name);
        }

        students.clear();
        System.out.print(students.size());
    }
}

// ArrayList and LinkedList are both Java collections used to store multiple elements. ArrayList uses a dynamic array, making it faster for accessing elements through an index. Meanwhile, LinkedList uses nodes connected to each other, making insertion and deletion at the beginning or end more efficient. Most basic methods, such as add(), get(), remove(), set(), size(), and clear(), work in both collections. The main difference is their internal data structure and performance.