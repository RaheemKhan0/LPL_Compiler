package ast;
import java.util.List;
import compile.SymbolTable;

public class StmAssignIndexed extends Stm{

    public final String id;
    public final List<Exp> indices;
    public final Exp value;

    public StmAssignIndexed(String id, List<Exp> indices, Exp value){
        this.id = id;
        this.indices = indices;
        this.value = value;

    }
    @Override
    public void compile(SymbolTable st) {

    }
}
