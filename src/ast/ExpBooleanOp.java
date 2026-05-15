package ast;

public class ExpBooleanOp extends Exp {

    public final String operator;
    public final Exp left, right;

    public ExpBooleanOp(String operator, Exp left, Exp right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public void compile() {
        // TODO
        // Compile the left expression
        left.compile();

        // Compile the right expression
        right.compile();

        // Emit the corresponding SSM instruction based on the operator
        if (operator.equals("AND")) {
            emit("and");
        } else if (operator.equals("OR")) {
            emit("or");
        } else if (operator.equals("EQ")) {
            emit("eq");
        } else if (operator.equals("LT")) {
            emit("lt");
        } else if (operator.equals("LE")) {
            emit("le");
        } else if (operator.equals("NOT")) {
            emit("not");
        } else {
            throw new IllegalStateException("Unsupported boolean operator: " + operator);
        }


    }
}
