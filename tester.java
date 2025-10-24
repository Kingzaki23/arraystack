public class tester {
    public static void main(String[] args) {

        ArrayStack<String> nameStack = new ArrayStack<>(2);

        // Push some elements
        nameStack.push("Zakariye");
        nameStack.push("Ayaan");
        nameStack.push("Khadra");

        nameStack.display();

        System.out.println("---------------------------");

        String removed = nameStack.pop();
        System.out.println("Removed element: " + removed);
        System.out.println("Top element (peek): " + nameStack.peek());
        System.out.println("Current size: " + nameStack.size());
        System.out.println("Is the stack empty? " + nameStack.isEmpty());
    }
}