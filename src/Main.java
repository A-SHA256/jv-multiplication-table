
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Input input = new Input();
        int userNum = input.getInput();
        for (int i = 1; i < 11; i++) {
            System.out.printf("%d * %d = %d%n", userNum, i, userNum * i);
        }
    }
}