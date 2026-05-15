package ast;

import java.util.List;

public class StmFuncDecl extends Stm{
    // Fields
    private final String functionName; // Name of the function
    private final List<String> parameters; // List of parameter names
    private final Stm body; // Body of the function

    // Constructor
    public StmFuncDecl(String functionName, List<String> parameters, Stm body) {
        this.functionName = functionName;
        this.parameters = parameters;
        this.body = body;
    }
    // Compilation method
    @Override
    public void compile() {
        // TODO: Generate SSM assembly code for function declaration
        // Example: emit(functionName + ":");
        // Compile function body
        body.compile();
    }
}
