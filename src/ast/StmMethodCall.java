package ast;
import java.util.Collections;
import java.util.List;

import compile.SymbolTable;

public class StmMethodCall extends Stm {
    public final String funcName;
    public final List elist;

    public StmMethodCall(String funcName , List<Exp> elist){
        this.elist = Collections.unmodifiableList(elist);
        this.funcName = funcName;
    }

    @Override
    public void compile(SymbolTable st) {

    }
}
