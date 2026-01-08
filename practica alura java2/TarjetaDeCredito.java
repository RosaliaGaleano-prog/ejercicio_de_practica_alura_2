import java.util.ArrayList;

import java.util.List;

public class TarjetaDeCredito {
private double limite;
private double saldo;
private List<Compra> ListaDeCompra;

public TarjetaDeCredito(double limite) {
    this.limite = limite;
    this.saldo = limite;
    this.ListaDeCompra = new ArrayList<>();
}
    
public boolean lanzarCompra(Compra compra){

    if (this.saldo >= compra.getValor()){
        this.saldo -= compra.getValor(); 
        this.ListaDeCompra.add(compra);
        return true;
    }
    return false;
}
        

public double getLimite() {
    return limite;
}

public void setLimite(double limite) {
    this.limite = limite;
}

public double getSaldo() {
    return saldo;
}

public void setSaldo(double saldo) {
    this.saldo = saldo;
}

public List<Compra> getListaDeCompra() {
    return ListaDeCompra;
}

public void setListaDeCompra(List<Compra> listaDeCompra) {
    ListaDeCompra = listaDeCompra;
}
}