package Praktikum.implementasiQueue;
public class QueueApp {
    public static void main(String[] args) {
        Queue queue = new Queue(4); 
        System.out.println(">> beberapa mulai mengantri");
        queue.insert("Andi");
        queue.insert("Ahmad");
        queue.insert("Satrio");
        queue.insert("Afrizal");
        queue.insert("Sukran");
        queue.insert("Mahmud");
        System.out.println();
        System.out.println(">> isi antrian");
        queue.displayQueue();
        System.out.println("\n>> satu persatu keluar antrian");
        queue.remove();
        queue.displayQueue();
        System.out.println();
        queue.remove();
        queue.displayQueue();
        System.out.println();
        queue.remove();
        queue.displayQueue();
        System.out.println();
        queue.remove();
        queue.displayQueue();
        if (queue.isEmpty()) {
            System.out.println("\nantrian kosong");
        }
    }
}
