import java.time.LocalTime;

public class Seance {

    int id;
    String nom;
    LocalTime dateHeure;
    int capaciteMax;

    public Seance(int id, String nom, LocalTime dateHeure, int capaciteMax) {
        this.id = id;
        this.nom = nom;
        this.dateHeure = dateHeure;
        this.capaciteMax = capaciteMax;
    }

    public int getId() {
        return id;
    }
    public String getNom() {
        return nom;
    }
    public LocalTime getDateHeure() {
        return dateHeure;
    }
    public int getCapaciteMax() {
        return capaciteMax;
    }
    public String  toString(){
        return nom + " " + dateHeure + " " + capaciteMax;
    }
}
