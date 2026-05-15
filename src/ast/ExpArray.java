package ast;

public class ExpArray extends Exp{
    private final String arrayName; // Name of the array variable or identifier
    private final Exp index; // Expression representing the index of the array

    // Constructor
    public ExpArray(String arrayName, Exp index) {
        this.arrayName = arrayName;
        this.index = index;
    }

    // Compilation method
    @Override
    public void compile() {
        // TODO: Generate SSM assembly code to access the array element
        //emit("push " + arrayName, "push " + index.getValue(), "load");
    }
}
