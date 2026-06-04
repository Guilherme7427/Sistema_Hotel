package entities.classes.hotel;

import java.time.LocalDate;

public class Reserva {
    private Quarto[] quartosHotel = {
            new Quarto("Rio de Janeiro", 1, true), new Quarto("Rio de Janeiro", 2, false),
            new Quarto("Rio de Janeiro", 3, false), new Quarto("Rio de Janeiro", 4, true),
            new Quarto("Sao Paulo", 1, true), new Quarto("Sao Paulo", 2, true),
            new Quarto("Sao Paulo", 3, false), new Quarto("Sao Paulo", 4, false),
            new Quarto("Salvador", 1, false), new Quarto("Salvador", 2, true),
            new Quarto("Salvador", 3, false), new Quarto("Salvador", 4, true),
            new Quarto("Gramado", 1, true), new Quarto("Gramado", 2, false),
            new Quarto("Gramado", 3, true), new Quarto("Gramado", 4, true)
    };

    public String exibirQuartos(String cidade) {
        String lista = "";
        for (Quarto q : quartosHotel) {
            if (q.getCidade().equalsIgnoreCase(cidade) && q.getDisponibilidade()) {
                lista += "Quarto " + q.getNumeroQuarto() + "\n";
            }
        }
        return lista.equals("") ? "Nao ha quartos disponiveis nessa cidade." : lista;
    }

    public LocalDate converterHorario(int a, int m, int d) { return LocalDate.of(a, m, d); }

    public boolean realizarReserva(Hospede h) {
        for (Quarto q : quartosHotel) {
            if (h.getCidade().equalsIgnoreCase(q.getCidade()) && h.getNumeroQuarto() == q.getNumeroQuarto() && q.getDisponibilidade()) {
                q.setDisponibilidade(false);
                return true;
            }
        }
        return false;
    }
}