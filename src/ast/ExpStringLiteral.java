package ast;

public class ExpStringLiteral extends Exp {
    // Fields
    private final String value; // Value of the string literal

    // Constructor
    public ExpStringLiteral(String value) {
        this.value = value;
    }

    // Compilation method
    @Override
    public void compile() {
        // TODO: Generate SSM assembly code to handle string literals
        // Example: emit("push " + value.length(), "push " + value, "store");
    }
}
