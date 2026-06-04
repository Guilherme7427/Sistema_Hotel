package entities.classes.hotel;

public class Quarto {
    private String city;
    private int num;
    private boolean disp;

    public Quarto(String city, int num, boolean disp) {
        this.city = city;
        this.num = num;
        this.disp = disp;
    }

    public boolean getDisponibilidade() { return disp; }
    public void setDisponibilidade(boolean disp) { this.disp = disp; }
    public int getNumeroQuarto() { return num; }
    public String getCidade() { return city; }
}