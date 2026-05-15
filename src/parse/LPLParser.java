package parse;
import ast.*;
import sbnf.ParseException;
import sbnf.lex.Lexer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/** Parse an LPL program and build its AST.  */
public class LPLParser {

    /**
     * Path to an SBNF file containing the relevant token definitions.
     */
    public static final String SBNF_FILE = "data/LPL.sbnf";

    private Lexer lex;

    public LPLParser(String sbnfPath) {
        lex = new Lexer(sbnfPath);
    }

    public Program parse(String sourcePath) throws IOException {
        AST.initialise();
        lex.readFile(sourcePath);
        lex.next();
        Program prog = Program();
        if (!lex.tok().isType("EOF")) {
            throw new ParseException(lex.tok(), "EOF");
        }
        return prog;
    }

    public Program Program() {
        List<Stm> Pbody = new LinkedList<>();
        lex.eat("BEGIN");
        while (!lex.tok().isType("END")) {
            Pbody.add(Stm());
        }
        lex.eat("END");
        List<Stm> body1 = new LinkedList<>();
        while (!lex.tok().isType("EOF")){
            body1.add(FunDef());
        }
        return new Program(Pbody);
    }


    private Stm FunDef() {
        if(lex.tok().isType("ID")){
            String funId = lex.tok().image;
            lex.next();
            lex.eat("LBR");
            List<Stm> formals = Formals();
            lex.eat("RBR");
            lex.eat("LCBR");
            Locals();
            List<Stm> body = new ArrayList<>();
            while (!lex.tok().isType("RCBR")) {
                body.add(Stm());
            }
            lex.eat("RCBR");
            return null;
            //return new StmFuncDecl(funId, formals, new StmBlock(locals, body));
        }
        else {
            throw new ParseException("fundef error");
        }
        // return new FunDef(funId, formals, locals, body);
    }


    private List<Stm> Formals() {
        // List<String> formals = new ArrayList<>();
        if(lex.tok().type.equals("ID")){
            lex.next();
            List<Stm> form = new LinkedList<>();
            while (!lex.tok().isType("RBR")) {
                //formals.add(lex.eat("ID").image);
                form.add(AnotherVar());
            }
            return form;
        }

        //return new Formals(formals);
        // return new StmBlock(id);
        else {return null;}
    }


    private Stm Locals() {
        if (lex.tok().type.equals("LOCAL")) {
            lex.next();
            lex.eat("ID");
            List<Stm> loc = new LinkedList<>();
            while (!lex.tok().isType("SEMIC")) {
                loc.add(AnotherVar());
            }
            lex.eat("SEMIC");
            return new StmBlock(loc);
        } else {
            return null;
        }
    }


    private Stm AnotherVar() {
        /*if (lex.tok().type.equals("COMMA")){
            lex.next();
            lex.eat("ID");
        }
        return null;*/
        //lex.next();
        lex.eat("COMMA");
        lex.eat("ID");
        return null;
    }


    private Stm Stm() {
        if (lex.tok().type.equals("ID")) {
            return StmIdFollow();
        } else if (lex.tok().type.equals("IF")) {
            lex.next();
            lex.eat("LBR");
            Exp rhs = Exp();
            lex.eat("RBR");
            Stm stm = Stm();
            lex.eat("ELSE");
            Stm stm2 = Stm();
            return new StmIf(rhs, stm, stm2);
        } else if (lex.tok().type.equals("WHILE")) {
            lex.next();
            lex.eat("LBR");
            Exp exp = Exp();
            lex.eat("RBR");
            Stm stm = Stm();
            return new StmWhile(exp, stm);
        } else if (lex.tok().type.equals("PRINTCH")) {
            lex.next();
            Exp exp = Exp();
            lex.eat("SEMIC");
            return new StmPrintChar(exp);
        } else if (lex.tok().type.equals("PRINTLN")) {
            lex.next();
            Exp exp = Exp();
            lex.eat("SEMIC");
            return new StmPrintln(exp);
        } else if (lex.tok().type.equals("PRINT")) {
            lex.next();
            Exp exp = Exp();
            lex.eat("SEMIC");
            return new StmPrint(exp);
        } else if (lex.tok().type.equals("RETURN")) {
            lex.next();
            Exp exp = Exp();
            lex.eat("SEMIC");
            return null;
        } else if (lex.tok().type.equals("NEWLINE")) {
            lex.next();
            lex.eat("SEMIC");
            return new StmNewline();
        } else if (lex.tok().type.equals("LCBR")) {
            lex.next();
            List<Stm> lcbr = new LinkedList<>();
            while (!lex.tok().isType("RCBR")) {
                lcbr.add(Stm());
            }
            lex.eat("RCBR");
            return new StmBlock(lcbr);
        } else {
            throw new ParseException("error in Stm statements!");
        }
    }

    private Stm StmIdFollow() {
        String id = lex.eat("ID");
        switch (lex.tok().type) {
            case "LSQBR":
                lex.next();
                Exp();
                lex.eat("RSQBR");
                lex.eat("ASSIGN");
                Exp();
                lex.eat("SEMIC");
                return null;
            case "ASSIGN":
                lex.eat("ASSIGN");
                Exp exp = Exp();
                lex.eat("SEMIC");
                return new StmAssign(new LExprVar(id), exp);
            case "LBR":
                lex.eat("LBR");
                Actuals();
                lex.eat("RBR");
                lex.eat("SEMIC");
                return null;
            default:
                throw new ParseException("error in StmIdFollow statements!");
        }
    }


    private Exp Exp() {
        Exp e1 = SimpleExp();
        return OperatorClause(e1);
    }

    private Exp OperatorClause(Exp e1) {
        String arOperator = lex.tok().type;
        Exp exp;

        switch (arOperator) {
            case "ADD":
            case "MUL":
            case "DIV":
            case "SUB":
                lex.next();
                exp = SimpleExp();
                return new ExpArithOp(arOperator, e1, exp);
            case "LT":
            case "LE":
            case "EQ":
            case "AND":
            case "OR":
                lex.next();
                exp = SimpleExp();
                return new ExpBooleanOp(arOperator, e1, exp);
            default:
                return e1;
        }
    }


    private Exp SimpleExp() {
        switch (lex.tok().type) {
            case "ID":
                String var = lex.tok().image;
                lex.next();
                Exp exp = ExpIdFollow();
                return new ExpDereference(new LExprVar(var));
            case "INTLIT":
                String intLitText = lex.tok().image;
                int intValue = Integer.parseInt(intLitText);
                lex.next();
                return new ExpInteger(intValue);
            case "LBR":
                lex.next();
                exp = Exp();
                lex.eat("RBR");
                return exp;
            case "NEW":
                lex.next();
                lex.eat("LSQBR");
                exp = Exp();
                lex.eat("RSQBR");
                return exp;
            case "NOT":
                lex.next();
                exp = SimpleExp();
                return exp;
            default:
                throw new ParseException(lex.tok(), "simple expression");
        }
    }

    /*private Exp ExpIdFollow (){
        if (lex.tok().isType("LBR")){
            lex.next();
            Actual();
            lex.eat("RBR");
        } else {
            return null;
        }
    }*/
    private Exp ExpIdFollow() {
        switch (lex.tok().type) {
            case "LBR":
                lex.next();
                Actuals();
                lex.eat("RBR");
                return null; // Handle function call
            case "LSQBR":
                lex.next();
                Exp();
                lex.eat("RSQBR");
                return null; // Handle array look-up
            case "DOT":
                // lex.next();
                lex.eat("DOT");
                lex.eat("LENGTH");
                return null; // Handle array length
            default:
                return null; // Handle variable
        }
    }





    private List<Exp> Actuals() {
        if (lex.tok().type.equals("RBR")){
            return null;
        }
        else {
            Exp();
            List<Exp> listAct = new LinkedList<>();
            while (!lex.tok().isType("RBR")){
                listAct.add(AnotherActual());
            }
            return listAct;
        }
    }


    private Exp AnotherActual() {
        lex.eat("COMMA");
        return Exp();
    }





    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: parse.LPLParser <source-file>");
            System.exit(1);
        }
        System.out.println("Lexing with token defs from file " + SBNF_FILE);
        LPLParser parser = new LPLParser(SBNF_FILE);
        System.out.println("Parsing source file " + args[0]);
        parser.parse(args[0]);
        System.out.println("... parse succeeded.");
    }
}



