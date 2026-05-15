package ast;

public class ExpId extends Exp {
    private final String identifier;

    public ExpId(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
    }

    @Override
    public void compile() {
        // Implementation of compilation for identifier expression
        // This would depend on how identifiers are handled in your language
        // It might involve loading the value of the identifier from memory
        // or pushing it onto the stack, depending on your compiler design.
        // For demonstration purposes, let's assume we push the identifier onto the stack.
        emit("push " + identifier);

    }
}
