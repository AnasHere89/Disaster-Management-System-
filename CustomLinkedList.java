package semproject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class CustomLinkedList<T> {
    private Node<T> head;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public boolean isEmpty() {
        return head == null;
    }



    public void display() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }



    public void remove(T data) {
        if (head == null) return;

        if (head.data.equals(data)) {
            head = head.next;
            return;
        }

        Node<T> temp = head;
        while (temp.next != null && !temp.next.data.equals(data)) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }


    /*public T search(Predicate<T> condition) {
        Node<T> temp = head;
        while (temp != null) {
            if (condition.test(temp.data)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }*/

    public List<T> getAll() {
        List<T> result = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }
    public Node<T> getHead() {
        return head;
    }


    public void clear() {
        head = null;
    }
}
