package fr.rk.aoc.challenge;

import java.util.*;

public class Day5 {

    public static int getSumOfResults(String input, boolean anyPush) {
        List<Operation> parsed = Arrays.stream(input.split(" ")).map(Operation::new).toList();
        Operation[] operations = parsed.toArray(new Operation[0]);
        Set<Integer> possibleResult = new HashSet<Integer>();
        if (!anyPush) {
            for (Operation first : operations) {
                int firstState = 0;
                firstState = first.applyOperation(firstState);
                possibleResult.add(firstState);
                for (Operation second : operations) {
                    int secondState = second.applyOperation(firstState);
                    possibleResult.add(secondState);
                    for (Operation third : operations) {
                        int thirdState = third.applyOperation(secondState);
                        possibleResult.add(thirdState);
                    }
                }
            }
        } else {
            applyAllOperation(operations, 0, possibleResult);
        }
        return possibleResult.stream().mapToInt(Integer::intValue).sum();
    }

    private static void applyAllOperation(Operation[] operations, int currentState, Set<Integer> results) {
        for (Operation o : operations) {
            int nextState = o.applyOperation(currentState);
            if (Integer.toString(nextState).length() > 4) {
                nextState = currentState;
            }
            if (results.add(nextState)) {
                applyAllOperation(operations, nextState, results);
            }
        }
    }

    static class Operation {
        OperationKey operationKey;
        int operationValue;
        int replStart;

        public Operation(String operationDesc) {
            operationDesc = operationDesc.substring(1, operationDesc.length() - 1);
            if (operationDesc.startsWith("b")) {
                this.operationKey = OperationKey.BKSP;
                this.operationValue = -1;
                this.replStart = -1;
            } else if (operationDesc.startsWith("*")) {
                this.operationKey = OperationKey.MULTIPLY;
                this.operationValue = Integer.parseInt(operationDesc.substring(1));
                this.replStart = -1;
            } else if (operationDesc.startsWith("/")) {
                this.operationKey = OperationKey.DIVIDE;
                this.operationValue = Integer.parseInt(operationDesc.substring(1));
                this.replStart = -1;
            } else if (operationDesc.startsWith("o")) {
                this.operationKey = OperationKey.OCT;
                this.operationValue = -1;
                this.replStart = -1;
            } else if (operationDesc.contains("->")) {
                this.operationKey = OperationKey.REPLACE;
                String[] splitted = operationDesc.split("->");
                this.operationValue = Integer.parseInt(splitted[1]);
                this.replStart = Integer.parseInt(splitted[0]);
            } else {
                this.operationKey = OperationKey.APPEND;
                this.operationValue = Integer.parseInt(operationDesc);
                this.replStart = -1;
            }
        }

        public int applyOperation(int currentState) {
            switch (this.operationKey) {
                case OCT -> {
                    return Integer.parseInt(Integer.toString(currentState, 8));
                }
                case BKSP -> {
                    String cur = Integer.toString(currentState);
                    if (cur.length() == 1) {
                        return 0;
                    } else {
                        return Integer.parseInt(cur.substring(0, cur.length() - 1));
                    }
                }
                case APPEND -> {
                    if (currentState == 0) {
                        return this.operationValue;
                    } else {
                        return Integer.parseInt(Integer.toString(currentState) + Integer.toString(this.operationValue));
                    }
                }
                case DIVIDE -> {
                    return Math.floorDiv(currentState, this.operationValue);
                }
                case REPLACE -> {
                    return Integer.parseInt(Integer.toString(currentState).replaceAll(String.valueOf(this.replStart), String.valueOf(this.operationValue)));
                }
                case MULTIPLY -> {
                    return currentState * this.operationValue;
                }
            }
            return 0;
        }
    }

    public enum OperationKey {
        APPEND, MULTIPLY, DIVIDE, REPLACE, OCT, BKSP;
    }
}
