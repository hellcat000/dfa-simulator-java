# DFA Simulator (Java)

A command-line program that reads a **deterministic finite automaton (DFA)** from the user, then tests input strings and reports whether each one is accepted.

## How it works

* States, alphabet and accept states are stored in `Set`s.
* The transition function is a `HashMap` with the key `"state,symbol"` and the next state as the value.
* To test a string, the program starts at the start state and follows one transition per symbol. The string is accepted if it ends in an accept state.
* If a transition is missing, the string is rejected.
* The program warns about transitions that use an unknown state or symbol.

## How to run

```bash
javac DFASimulator.java
java DFASimulator
```

## Input format

|Prompt|Example|Notes|
|-|-|-|
|States|`{q0,q1}`|Comma-separated. The braces are optional.|
|Symbols|`{0,1}`||
|Start State|`q0`||
|Accept States|`{q1}`||
|Transitions|`q0,1> q1`|One per line, in the form `state,symbol> nextState`. Type `<>` to finish.|
|Input String|`101`|Type `<>` to exit.|

## Example

This DFA accepts binary strings that end in `1`:

```
Finite Automaton Specification
States: {q0,q1}
Symbols: {0,1}
Start State: q0
Accept States: {q1}
Transitions:
q0,0> q0
q0,1> q1
q1,0> q0
q1,1> q1
<>

Input String: 101
Output: Accepted
Input String: 110
Output: Not Accepted
Input String: <>
Thank you!
```

## Author

Lenah Alarifi, Computer Science, King Saud University

