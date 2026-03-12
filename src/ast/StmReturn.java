package ast;

import compile.SymbolTable;

public class StmReturn extends Stm{

    public Exp e;

    public StmReturn(Exp e) {
        this.e = e;
    }
    public StmReturn(){}


    @Override
    public void compile(SymbolTable st) {

    }
}
