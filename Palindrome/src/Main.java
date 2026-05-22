//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String s) {

        int first = 0;
        int last = s.length() - 1;

        while (last <= first) {
            if (s.charAt(last) != s.charAt(first)) {
                return false;
            }
            first--;
            last++;
        }
        return true;

    }
}