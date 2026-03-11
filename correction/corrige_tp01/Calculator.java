/*
 * Java programming laboratory work.
 *
 * Copyright (C) 2002-2018 Alain Lebret
 * ENSICAEN
 * 6 Bd Maréchal Juin
 * 4000 Caen, France
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package corrige_tp01;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A basic calculator class. It analyzes a string that represents a simple
 * binary operation using the format:<br>
 * {@code operand1 operator operand2}<br>
 * , and where {@code operator} takes its value in { {@code '+'}, {@code '-'},
 * {@code '*'}, {@code '/'} }.
 * <p>
 * The number of whitespaces around the operator has no incidence.
 * <p>
 * Here are some examples of operations strings that are accepted by the
 * calculator: "1+2", "2   - 3", "3.3*4.4", "4.4 / 5.5", "-1.1 * -2.2",
 * "2.2e-2-3.3e-3", "3.3e+2*4.4e+2", "-4.44e-10/5.55e-10 "
 *
 * @author Alain Lebret
 * @version 1.1  (Nov. 2000)
 */
public class Calculator {
    /**
     * 1st operand of the calculator.
     */
    private double operand1_;

    /**
     * 2nd operand of the calculator.
     */
    private double operand2_;

    /**
     * The operator used by the calculator ('+', '-', '*' et '/').
     */
    private char operator_;

    /**
     * The result of the calculation.
     */
    private double result_;
    /**
     * True when last parsing/calculation failed.
     */
    private boolean hasError_;

    /**
     * A user-friendly message describing the last error.
     */
    private String errorMessage_;

    /**
     * Creates a new calculator. Both operands as the result are set to 0.
     * The default operator is addition ('+').
     */
    public Calculator() {
        operand1_ = operand2_ = result_ = 0.0;
        operator_ = '+';
        hasError_ = false;
        errorMessage_ = "";
    }

    /**
     * Splits the operation string using a regex. Operands have to respect the
     * regex: "[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?"
     *
     * @param operation A string that represents the operation to solve.
     * @see Pattern
     * @see Matcher
     */
    public void split(String operation) {
        hasError_ = false;
        errorMessage_ = "";

        if (operation == null) {
            hasError_ = true;
            errorMessage_ = "Opération invalide: valeur nulle.";
            return;
        }

        // See: https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html
        String numberPattern = "[-+]?(?:[0-9]*\\.?[0-9]+(?:[eE][-+]?[0-9]+)?)";
        String fullPattern = "^(" + numberPattern + ")([+*/-])(" + numberPattern + ")$";

        operation = operation.replaceAll("\\s+", "");
        Pattern pattern = Pattern.compile(fullPattern);
        Matcher matcher = pattern.matcher(operation);

        if (!matcher.matches()) {
            hasError_ = true;
            errorMessage_ = "Format invalide: attendu operande1 <operateur> operande2.";
            return;
        }

        try {
            operand1_ = Double.parseDouble(matcher.group(1));
            operator_ = matcher.group(2).charAt(0);
            operand2_ = Double.parseDouble(matcher.group(3));
        } catch (NumberFormatException e) {
            hasError_ = true;
            errorMessage_ = "Impossible d'analyser les opérandes.";
        }
    }

    /**
     * Solves the given operation and updates the result_ attribute.
     *
     * @param operation A string that represents the operation to solve.
     */
    public void solve(String operation) {
        split(operation);
        if (hasError_) {
            result_ = Double.NaN;
            return;
        }

        switch (operator_) {
            case '+':
                result_ = operand1_ + operand2_;
                break;
            case '-':
                result_ = operand1_ - operand2_;
                break;
            case '/':
                if (operand2_ == 0.0) {
                    result_ = Double.NaN;
                    hasError_ = true;
                    errorMessage_ = "Division par zéro impossible.";
                    break;
                }
                result_ = operand1_ / operand2_;
                break;
            case '*':
                result_ = operand1_ * operand2_;
                break;
            default:
                result_ = Double.NaN;
                hasError_ = true;
                errorMessage_ = "Opérateur non reconnu.";
        }
    }

    /**
     * Returns the current result.
     *
     * @return The result.
     */
    public double getResult() {
        return result_;
    }

    /**
     * Returns true when the last operation failed.
     *
     * @return True if last operation has an error.
     */
    public boolean hasError() {
        return hasError_;
    }

    /**
     * Returns the message associated to the last error.
     *
     * @return The last error message.
     */
    public String getErrorMessage() {
        return errorMessage_;
    }

    /**
     * Returns a string that represents the operation and its result. It
     * respects the following format: <br>
     * {@code operand1 operator operand2 = result}
     *
     * @return A string that represents the operation and its result.
     */
    @Override
    public String toString() {
        if (hasError_) {
            return String.format("\nErreur: %s\n", errorMessage_);
        }
        return String.format("\n%s %s %s =  %s\n", operand1_, operator_, operand2_, result_);
    }
}
