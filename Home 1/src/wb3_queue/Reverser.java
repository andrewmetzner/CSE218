package wb3_queue;

public class Reverser {
    private String input;
    private String output;

    public Reverser(String input) {
        this.input = input;
    }

    public String doReverse() {
        int queueSize = input.length();
        QueueMachine theQueue = new QueueMachine(queueSize);

        // To reverse using a Queue, we insert characters from the END of the string
        for (int j = input.length() - 1; j >= 0; j--) {
            char cha = input.charAt(j);
            theQueue.insert(cha);
        }

        output = "";
        while (!theQueue.isEmpty()) {
            char cha = theQueue.remove();
            output = output + cha;
        }
        return output;
    }
}