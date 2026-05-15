package ast;

import java.util.List;

public class ExpFuncCall extends Exp{
    // Fields
    private final String functionName; // Name of the function
    private final List<Exp> arguments; // List of function arguments

    // Constructor
    public ExpFuncCall(String functionName, List<Exp> arguments) {
        this.functionName = functionName;
        this.arguments = arguments;
    }
    // Compilation method
    @Override
    public void compile() {
        // TODO: Generate SSM assembly code for function call
        // Example: emit("push " + arg1Value, "push " + arg2Value, ..., "call " + functionName);
    }
}
