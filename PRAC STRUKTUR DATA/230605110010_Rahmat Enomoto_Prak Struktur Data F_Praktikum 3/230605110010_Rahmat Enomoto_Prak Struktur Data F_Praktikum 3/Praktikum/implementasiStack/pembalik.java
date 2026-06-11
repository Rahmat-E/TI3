public class pembalik {
    private Stack theStack;
    private String input;
    private String output = "";

    public pembalik(String in) {
        input = in;
        int stackSize = input.length();
        theStack = new Stack(stackSize);
    }

    public String balik() {
        for (int j = 0; j < input.length(); j++) {
            theStack.push(input.charAt(j));
        }

        while (!theStack.isEmpty()) {
            output = output + theStack.pop();
        }
        return output;
    }
}