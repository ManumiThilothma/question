package org.example;


public class Main {
    public static void main(String[] args) {
        int n=10;
        int previous=0, current=0, next=1;
       
        for (int i = 1; i <=n; i++) {
            System.out.println(current);

            current=next;
            next=previous+current;
            previous=current;

        }
    }
}





