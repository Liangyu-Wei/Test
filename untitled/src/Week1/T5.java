package Week1;

public class T5 {
    public static void main(String[] args) {
        Studentfor5 s1 = new Studentfor5("Ava", "Li", "ava.li@example.com", 3);
        Studentfor5 s2 = new Studentfor5("Noah", "Wang", "noah.wang@example.com", 1);
        Studentfor5 s3 = new Studentfor5("Mina", "Zhou", "mina.zhou@example.com", 3);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        System.out.println("s1 less than s2? " + s1.less(s2)); // false
        System.out.println("s2 less than s1? " + s2.less(s1)); // true
        System.out.println("s1 less than s3? " + s1.less(s3)); // false
    }
}