import java.io.*;
import java.util.*;

public class Bookarr implements Serializable {

    private ArrayList<Book> arr;
    public Bookarr() {
        arr = new ArrayList();
        Book book = new Book();
        book.setName("");
        book.setPrice(0);
        book.setType("Default");
        arr.add(book);
    }
    public void addBook(Book b) {
        arr.add(b);
    }

    public void addBook(Book b, int index) {
        if (index >= 0 && index < arr.size()) {
            arr.set(index, b);
        } else {
            arr.add(b);
        }
    }

    public void delBook(int index) {
        if (index >= 0 && index < arr.size()) {
            arr.remove(index);
        }
    }

    public ArrayList<Book> getArr() {
        return arr;
    }

    public void setArr(ArrayList<Book> arr) {
        this.arr = arr;
    }

}
