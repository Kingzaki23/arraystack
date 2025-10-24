import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack<T> {
    // default size for the array
    private static final int DEFAULT_CAPACITY = 2;
    private int top;
    private T[] stack;

    // Default constructor
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with initial size
    public ArrayStack(int initialCapacity) {
        top = 0;
        stack = (T[]) new Object[initialCapacity];
    }

    // Push method
    public void push(T element) {
        if (size() == stack.length)
            expand();
        stack[top] = element;
        top++;
    }

    // Expand method
    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    // Pop method
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        top--;
        T removed = stack[top];
        stack[top] = null;
        return removed;
    }

    // Peek method
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return stack[top - 1];
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == 0;
    }

    // Return
    public int size() {
        return top;
    }

    // Display
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        System.out.println("Stack Elements:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i]);
        }
        System.out.println();
    }
}