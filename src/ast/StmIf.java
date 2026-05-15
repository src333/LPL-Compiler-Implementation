package ast;

public class StmIf extends Stm {

    public final Exp exp;

    public final Stm trueBranch, falseBranch;

    public StmIf(Exp exp, Stm trueBranch, Stm falseBranch) {
        this.exp = exp;
        this.trueBranch = trueBranch;
        this.falseBranch = falseBranch;
    }

    @Override
    public void compile() {
        String ifFalseLabel = freshName("if_false");
        String ifEndLabel = freshName("if_end");
        exp.compile();
        emit("push " + ifFalseLabel, "jump_z");
        trueBranch.compile();
        emit("push " + ifEndLabel, "jump");
        emit(ifFalseLabel + ":");
        falseBranch.compile();
        emit(ifEndLabel + ":");
    }
}
