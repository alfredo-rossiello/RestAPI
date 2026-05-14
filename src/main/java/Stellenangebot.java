import java.util.List;

public class Stellenangebot {

    private String beruf;
    private String titel;
    private String arbeitgeber;

    // sup klasse
    Arbeitsort arbeitsort;

    // gson braucht standard konstruktor
    public Stellenangebot() {
    }

    // braucht nur getter um werte aus json datei zu verarbeiten
    public String getBeruf() {
        return beruf;
    }

    public String getTitel() {
        return titel;
    }

    public String getArbeitgeber() {
        return arbeitgeber;
    }

    public Arbeitsort getArbeitsort() {
        return arbeitsort;
    }
}
