package com.example;

import java.util.EmptyStackException;

public class GenericStackExample {

    public static void main(String[] args) {
        // Integer stack
        GenericStack<Integer> intStack = new GenericStack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        System.out.println("Top element (peek): " + intStack.peek());
        System.out.println("Popped element: " + intStack.pop());
        System.out.println("Popped element: " + intStack.pop());
        System.out.println("Top element (peek): " + intStack.peek());

        // String stack
        GenericStack<String> stringStack = new GenericStack<>();
        stringStack.push("Java");
        stringStack.push("Python");
        stringStack.push("C++");

        System.out.println("\nTop element (peek): " + stringStack.peek());
        System.out.println("Popped element: " + stringStack.pop());
    }
}

class GenericStack<T> {
    private Node<T> top;

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    public void push(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
        System.out.println("Pushed: " + item);
    }

    public T pop() {
        if (top == null) {
            throw new EmptyStackException();
        }
        T value = top.data;
        top = top.next;
        return value;
    }

    public T peek() {
        if (top == null) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
