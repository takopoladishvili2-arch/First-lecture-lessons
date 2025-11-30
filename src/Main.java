public class Main {
    static void main() {
        byte a = 127;
        byte b =  12;
        System.out.println(a+b);
        System.out.println(a);
        System.out.println(b);

        int l = a+b;
        int p = b%a;
        int q = a/b;
        int w = a%b;

        System.out.println(l);
        System.out.println(p);
        System.out.println(q);
        System.out.println(w);



        short c = 234;
        short d = 32767;
        System.out.println(c);
        System.out.println(c++);
        System.out.println(++c);
        System.out.println(d);
        System.out.println(--c);

        int myage = 28;
        int husbage = 33;

        double z = (double) husbage/myage;

        System.out.println(z);
        System.out.println( "ჩემი და ჩემი მეუღლის ასაკის ჯამია " + (myage + husbage));
        System.out.println("მე ვარ " + myage + " წლის ");

        long earthArea = 510100000;
        long eartLenght = 24902;

        System.out.println( "მზის ფართობი არის " + earthArea +"კვმ" +  " ხოლო ეკვატორის სიგრძე არის " + eartLenght + " მილი");


        float earthAlbedo = 0.367f;
        double eartCrust = 0.0033528;

        System.out.println("დედამიწის ალბედო " + earthAlbedo);
        System.out.println("დედამიწის შეზნექილობა " + eartCrust);

        char f = 5;
        char s = 8;
        char j = 'C';

        System.out.println(s + j);

        int v = f +4;
        byte n = 8-1;

        boolean k =  (f > s);
        System.out.println(k);
        System.out.println(v);
        System.out.println(n);

        int x = 100;
        int y = 200;
        boolean o = (y !=x);
        boolean o1 = (y < x);
        boolean o2 = (y > x);
        boolean of = (x == y);

        System.out.println(o);
        System.out.println(o1);
        System.out.println(o2);
        System.out.println(of);

        float h = (5/3);
        System.out.println(h);

        System.out.println("haha :)");

        String lol = "დამატებულია ფუშის შემდეგ ";
        System.out.println(lol);

        char c1 = 'B';
        char c2 = 'A';
        System.out.println( (double)c1 / c2);
    }

}



