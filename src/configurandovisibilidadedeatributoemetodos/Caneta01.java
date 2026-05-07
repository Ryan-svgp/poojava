package configurandovisibilidadedeatributoemetodos;

public class Caneta01 {
    static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.modelo = "FaberCastle";
        c1.cor = "Vermelho";
        //c1.ponta = 0.5f; erro porque esta privado
        c1.carga = 80;
        c1.tampada = true;
        c1.status();

    }
}
