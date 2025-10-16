package app;

public class Corrector {

    public String handleData(String[] strs) {
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;

        for (String str : strs) {
            if (str.contains("b")) {
                str = str.replace("b", "o");
            }
            if (str.contains("ibn")) {
                str = str.replace("ibn", "ion");
            }
            count++;
            stringBuilder.append(count).append(") ").append(str).append("\n");
        }

        return stringBuilder.toString();
    }
}
