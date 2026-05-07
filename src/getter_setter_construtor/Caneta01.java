package getter_setter_construtor;

public class Caneta01 {
    static void main(String[] args) {
        Caneta c1 = new Caneta("Faber",0.5f,"Vermelho", true);
        c1.status();
        Caneta c2 = new Caneta("Bic",1.0f,"Azul", false);
        c2.status();

       /*// c1.setModelo("BicRoyal");//ou
        c1.modelo = "BicRoyal"; // pode porque esta em public

        c1.setPonta(0.5f);
        //c1.ponta = 0.05f; não pode porque esta private

        c1.status();
        System.out.println("Tenho uma caneta " + c1.getModelo() + " de ponta " + c1.getPonta());*/
    }
}
