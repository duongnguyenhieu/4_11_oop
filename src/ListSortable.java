import java.util.ArrayList;
import java.util.Collections;

public class ListSortable<E extends Comparable<E>> {
    private ArrayList<E> list;
    public ListSortable() {
        this.list = new ArrayList<>();
    }
    public ArrayList<E> getList() {
        return list;
    }
    public void setList(ArrayList<E> list) {
        this.list = list;
    }
    public void add(E e) {
        this.list.add(e);
    }
    public void remove(E e) {
        this.list.remove(e);
    }
    public E get(int i) {
        return this.list.get(i);
    }
    public void sort() {
        Collections.sort(this.list);
    }
    public void print() {
        for (E e : this.list) {
            System.out.println(e);
        }
    }
    public int size() {
        return this.list.size();
    }
}
