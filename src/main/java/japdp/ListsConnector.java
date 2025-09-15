package japdp;

import java.util.ArrayList;
import java.util.List;

public class ListsConnector {
    List<String[]> rowsSeneca;
    List<String[]> rowsBanco;

    public ListsConnector() {
        this.rowsSeneca = new ArrayList<>();
        this.rowsBanco = new ArrayList<>();
    }

    public ListsConnector(List<String[]> rowsSeneca, List<String[]> rowsBanco) {
        this.rowsSeneca = rowsSeneca;
        this.rowsBanco = rowsBanco;
    }

    public List<String[]> getRowsSeneca() {
        return rowsSeneca;
    }

    public void setRowsSeneca(List<String[]> rowsSeneca) {
        this.rowsSeneca = rowsSeneca;
    }

    public List<String[]> getRowsBanco() {
        return rowsBanco;
    }

    public void setRowsBanco(List<String[]> rowsBanco) {
        this.rowsBanco = rowsBanco;
    }
}
