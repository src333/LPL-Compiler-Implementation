package ast;

public class StmReturn extends Stm{
    // Field
    private final Exp returnValue; // Expression representing the return value

    // Constructor
    public StmReturn(Exp returnValue) {
        this.returnValue = returnValue;
    }

    // Compilation method
    @Override
    public void compile() {
        // TODO: Generate SSM assembly code for return statement
        // Example: returnValue.compile();
        // emit("ret_v", functionName);
    }
}
