package Praktikum.implementasiQueue;

class Queue {
    private int maxSize;
    private String[] queueArray;
    private int front;
    private int rear;
    private int nItems;
    public Queue(int size) {
        maxSize = size;
        queueArray = new String[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }
    public void insert(String value) {
        if (isFull()) {
            System.out.println("Maaf " + value + ", antrian masih penuh");
        } else {
            rear = (rear + 1) % maxSize; 
            queueArray[rear] = value;
            nItems++;
            System.out.println(value + " masuk antrian");
        }
    }
    public String remove() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return null;
        } else {
            String temp = queueArray[front];
            queueArray[front] = "Kosong";
            front = (front + 1) % maxSize; 
            nItems--;
            System.out.println(temp + " Keluar antrian");
            return temp;
        }
    }
    public void displayQueue() {
        for (int i = 0; i < maxSize; i++) {
            System.out.print(queueArray[i] + ",");
        }
        System.out.println();
    }
    public boolean isFull() {
        return nItems == maxSize;
    }
    public boolean isEmpty() {
        return nItems == 0;
    }
    public int size() {
        return nItems;
    }}
