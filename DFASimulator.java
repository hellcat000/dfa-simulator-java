import java.util.*;

public class DFASimulator {

    //Set of all states of the DFA
    private static Set<String> states = new HashSet<>();
    //Input alphabet symbols
    private static Set<String> alphabet = new HashSet<>();
    //Start state
    private static String startState;
    //Accept (final) states
    private static Set<String> acceptStates = new HashSet<>();
    /* Transition function using map interface
     key="state,symbol"
     value=next state */
    private static Map<String, String> transitions = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1.Read DFA specification from user
        System.out.println("Finite Automaton Specification");
        readAutomaton(sc);

        // 2.Repeatedly read input strings 
        System.out.println();
        Loop(sc);

        sc.close();
    }

    //Removes {} if present 
    private static String removeBraces(String line) {
        line = line.trim();
        if (line.startsWith("{") && line.endsWith("}")) {
            return line.substring(1, line.length() - 1).trim();
        }
        return line;
    }

    private static void readAutomaton(Scanner sc) {
        //Read states
        System.out.print("States: ");
        String statesLine = removeBraces(sc.nextLine());
        if (!statesLine.isEmpty()) {
            for (String s : statesLine.split(",")) {
                states.add(s.trim());
            }
        }

        //Read alphabet
        System.out.print("Symbols: ");
        String alphabetLine = removeBraces(sc.nextLine());
        if (!alphabetLine.isEmpty()) {
            for (String s : alphabetLine.split(",")) {
                alphabet.add(s.trim());
            }
        }

        //Read start state
        System.out.print("Start State: ");
        startState = sc.nextLine().trim();

        //Read accept states
        System.out.print("Accept States: ");
        String acceptLine = removeBraces(sc.nextLine());
        if (!acceptLine.isEmpty()) {
            for (String s : acceptLine.split(",")) {
                acceptStates.add(s.trim());
            }
        }

        //Read transitions
        System.out.println("Transitions: ");
        while (true) {
            String line = sc.nextLine().trim();

            if (line.equals("<>")) break; //end of transition input

            if (line.isEmpty()) continue; //ignore empty lines

            //Expected form: leftPart> rightPart
            //leftPart: "state,symbol"
            //rightPart: "state"
            String[] parts = line.split(">");
            if (parts.length != 2) {
                System.out.println("Invalid transition format, Check user manual");
                continue;
            }

            String left = parts[0].trim();   //"state,symbol"
            String right = parts[1].trim();  //"state"

            String[] leftParts = left.split(",");
            if (leftParts.length != 2) {
                System.out.println("Invalid left side, Check user manual");
                continue;
            }

            String fromState = leftParts[0].trim();
            String symbol = leftParts[1].trim();
            String toState = right;

            //Validations
            if (!states.contains(fromState)) {
                System.out.println("Warning: state " + fromState + " not in states set.");
            }
            if (!states.contains(toState)) {
                System.out.println("Warning: state " + toState + " not in states set.");
            }
            if (!alphabet.contains(symbol)) {
                System.out.println("Warning: symbol " + symbol + " not in alphabet.");
            }

            //Save transition in transitions map
            String key = fromState + "," + symbol ;
            transitions.put(key, toState);
        }
    }

    private static void Loop(Scanner sc) {
        while (true) {
            System.out.print("Input String: ");
            String input = sc.nextLine().trim();

            //Terminate on "<>"
            if (input.equals("<>")) {
                System.out.println("Thank you!");
                break;
            }
            //Result
            if (InString(input)) {
                System.out.println("Output: Accepted");
            } else {
                System.out.println("Output: Not Accepted");
            }
        }
    }

    private static boolean InString(String input) {
        String current = startState;

        for (int i = 0; i < input.length(); i++) {
            String symbol = String.valueOf(input.charAt(i));

            String key = current + "," + symbol;
            if (!transitions.containsKey(key)) {
                //Undefined transition 
                return false;
            }

            current = transitions.get(key);
        }

        //Accept if final state is in acceptStates
        return acceptStates.contains(current);
    }
}
