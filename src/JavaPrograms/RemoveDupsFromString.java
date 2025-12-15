package JavaPrograms;

public class RemoveDupsFromString {
    public static void main(String[] args) {
        String input = "programming";//10
        String result = "";
        for (int i = 0; i < input.length(); i++) {//0 to 10
            char c = input.charAt(i);
            if (result.indexOf(c) == -1) { // check if not already added
//result += c;
                result = result + c;
            }
        }
        System.out.println(result); // progamin


    }
}
