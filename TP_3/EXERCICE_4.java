class A { 
public A f(A z, B t){ 
    B unB; 
    if (!this.estUneSorteDe(z)) return z; 
    if (t.estUnB()) return t; 
    unB = new B();return unB; 11 
    } 

public boolean estUneSorteDe(A x){ return !(x.estUnB()); } 
public boolean estUnB(){ return false;}} 

class B extends A {
    public boolean estUneSorteDe(A x){
        return true;
    } 
    public boolean estUnB(){
        return true;
    }
 }
