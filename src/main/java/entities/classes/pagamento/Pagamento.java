package entities.classes.pagamento;

import entities.classes.hotel.Hospede;
import java.time.temporal.ChronoUnit;

public class Pagamento {
    private double diaria = 100.00;

    public double valorFinal(Hospede h) {
        int dias = (int) ChronoUnit.DAYS.between(h.getCheckIn(), h.getCheckOut());
        double total = dias * diaria;
        return dias > 5 ? total * 0.9 : total;
    }
}