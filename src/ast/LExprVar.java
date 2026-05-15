package ast;

public class LExprVar extends LExpr {

    public final String varName;

    public LExprVar(String varName) {
        this.varName = varName;
    }

    @Override
    public void compile() {
        // TODO: extend to handle stack-allocated variables
        // global variable, statically allocated
        String safeName = makeSafe(varName);
        globals.add(safeName);
        emit("push " + safeName);
    }

    // Check if the variable is globally allocated
    /*if (globals.contains(varName)) {
        // Global variable, statically allocated
        String safeName = makeSafe(varName);
        emit("push " + safeName);
    } else {
        // Stack-allocated variable
        emit("push " + varName);
    }*/
}
