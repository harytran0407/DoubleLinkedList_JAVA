
import java.util.*;
import java.io.*;

public class MyList {

    Node head, tail;
    int size;

    MyList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    void ftraverse(RandomAccessFile f) throws Exception {
        Node p = head;
        while (p != null) {
            f.writeBytes(p.info.name + "-" + p.info.price + "     "); // write data in the node p to the file f
            p = p.next;
        }

        f.writeBytes("\r\n");
    }

    void loadData(int k) {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        String[] b = Lib.readLineToStrArray("data.txt", k + 1);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int p = Integer.parseInt(b[i]);

            addLast(a[i], p);
        }
    }

    // Luu y: doc ky dieu kien trong de bai
    void addLast(String n, float p) {
        if (p<=0){
            return;
        }
        if (p>0){
            
            Phone newPhone = new Phone(n, p);
            Node newNode = new Node(newPhone);
            if (head==null){
            head=newNode;
            tail=newNode;
            } else{
            tail.next=newNode;
        
            tail=newNode;
        
            }
            size++;
        }
        
    }

    void f1() throws Exception {
        clear();
        loadData(0);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        f.close();
    }

    void f2() throws Exception {
    clear();
    loadData(0);
    String fname = "f2.txt";
    File g123 = new File(fname);
    if (g123.exists()) {
        g123.delete();
    }
    RandomAccessFile f = new RandomAccessFile(fname, "rw");

    Phone t = new Phone("FPT_Phone", 100);
    Node newNode = new Node(t);

    //------------------------------------------------------------------------------------
    //------ Start your code here---------------------------------------------------------

    
    Node current = head;
    float maxPrice = current.info.price;
    current = current.next;
    while (current != null) {
        if (current.info.price > maxPrice) {
            maxPrice = current.info.price;
        }
        current = current.next;
    }

    
    current = head;
    while (current != null) {
        if (current.info.price == maxPrice) {
            newNode.next = current.next;
            current.next = newNode;

            
            if (current == tail) {
                tail = newNode;
            }

            size++;
            break; 
        }
        current = current.next;
    }

    //------ End your code here-----------------------------------------------------------
    //------------------------------------------------------------------------------------

    ftraverse(f);
    f.close();
}


    void f3() throws Exception {
        clear();
        loadData(0);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        float avg_S = 0;
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
	
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        int count=0;
        double sum=0.0;
        Node current=head;
        while (current!=null){
            if (current.info.name.equalsIgnoreCase("S")){
            sum+=current.info.price;
            count++;}
            current=current.next;
        }
        avg_S=(float) (sum/count);
        f.writeBytes(avg_S + "\n"); // write data
        ftraverse(f);
        f.close();
    }

    void f4() throws Exception {
        clear();
        loadData(0);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        for (int i=1;i<=3;i++){
            if (head==null){
            
            return;
        } else{
            head=head.next;
            size--;
            if (head==null){
                tail=null;
            }
        }
        }
        
        ftraverse(f);
        f.close();
    }

    void f5() throws Exception {
        clear();
        loadData(0);
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------'
        
        Node current1 = head;
        //MAX
        Node maxPrice = current1;
        current1 = current1.next;
        while (current1 != null) {
        if (current1.info.price > maxPrice.info.price) {
            maxPrice = current1;
        }
        current1 = current1.next;
        }
       
        //MIN
        Node current2=head;
        Node minPrice = current2;
        
        current2 = current2.next;
        while (current2 != null) {
        if (current2.info.price < minPrice.info.price) {
            minPrice = current2;
        }
        current2 = current2.next;
        }
        
        //Change position max and min
        Node run = head;
        Node prevMax=null;
        Node prevMin=null;
        while (run!=null){
            if (run.next==maxPrice) prevMax=run;
            if (run.next==minPrice) prevMin=run;
            
            run=run.next;
        }
        if (prevMax!=null) prevMax.next=minPrice;
        else head=minPrice;
        if (prevMin!=null) prevMin.next=maxPrice;
        else head=maxPrice;
        
        Node temp = maxPrice.next;
        maxPrice.next = minPrice.next;
        minPrice.next = temp;

        
        
        
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

}
