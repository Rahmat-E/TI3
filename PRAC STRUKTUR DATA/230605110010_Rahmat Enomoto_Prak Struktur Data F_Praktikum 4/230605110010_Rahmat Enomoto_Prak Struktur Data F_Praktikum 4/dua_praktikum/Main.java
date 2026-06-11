package dua_praktikum;

public class Main {
    public static void main(String[] args) {
        Queue queue = new Queue();

        queue.insert(1665100, "Dee");
        queue.insert(1665200, "Deaja");

        System.out.println("Setelah Insert Dee dan Deaja:");
        queue.display();

        queue.insert(1665300, "Ami");
        queue.insert(1665400, "Haya");
        queue.insert(1665500, "Yati");

        System.out.println("Setelah Insert Ami, Haya, dan Yati:");
        queue.display();

        System.out.println("Setelah Remove dua mahasiswa:");
        queue.remove();
        queue.remove();

        queue.display();
    }
}

