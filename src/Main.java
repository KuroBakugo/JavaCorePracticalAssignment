import TaskOne.UndoStringBuilder;

public class Main {

    public static void main(String[] args) {
        UndoStringBuilder sb = new UndoStringBuilder("Hello");

        sb.append(" World");
        System.out.println(sb);

        sb.insert(5, ",");
        System.out.println(sb);

        sb.replace(7, 12, "Java");
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);
    }
}