package ast;
import java.util.List;
import compile.SymbolTable;

public class ExpCall extends Exp{

    public final List<Exp> elist;

    public ExpCall(String id ,List<Exp> elist){
        this.elist = elist;
    }


    @Override
    public void compile(SymbolTable st) {

    }

    @Override
    public <T> T accept(ast.util.Visitor<T> visitor) { return visitor.visit(this); }
}
