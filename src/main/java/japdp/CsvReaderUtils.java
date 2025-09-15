package japdp;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;

// IMPORTANTE
//          iconv -f iso-8859-1 -t utf-8 -o new.csv old.csv
//      Este comando es para arreglar la codificación de los archivos que provoquen problemas

@Component
public class CsvReaderUtils {
    public Map<BigDecimal, ListsConnector> build(File fileSeneca, File fileBanco) throws Exception {

        List<String[]> rowsSeneca = listRows(fileSeneca);
        List<String[]> rowsBanco = listRows(fileBanco);
        Map<BigDecimal, ListsConnector> table = map(rowsSeneca, rowsBanco);
        return table;
    }

    public Map<BigDecimal, ListsConnector> map(List<String[]> rowsSeneca, List<String[]> rowsBanco) {
        Map<BigDecimal, ListsConnector> table = new HashMap<>();

        for (String[] rowSeneca : rowsSeneca) {
            String gasto = rowSeneca[7];
            BigDecimal gastoBigDecimal = formatBigDecimal(gasto).multiply(new BigDecimal("-1"));
            rowSeneca[7] = String.valueOf(gastoBigDecimal);
            String ingreso = rowSeneca[8];
            BigDecimal ingresoBigDecimal = formatBigDecimal(ingreso);
            rowSeneca[8] = String.valueOf(ingresoBigDecimal);
            BigDecimal importe = new BigDecimal("0");
            if (!gasto.equals("0")) {
                importe = gastoBigDecimal;
            } else if (!ingreso.equals("0")) {
                importe = ingresoBigDecimal;
            }
            if (!table.containsKey(importe)) {
                ListsConnector listsConnector = new ListsConnector();
                listsConnector.getRowsSeneca().add(rowSeneca);
                table.put(importe, listsConnector);
            } else {
                ListsConnector listsConnector = table.get(importe);
                listsConnector.getRowsSeneca().add(rowSeneca);
            }
        }

        for (String[] rowBanco : rowsBanco) {
            String importe = rowBanco[3];
            BigDecimal ingresoFormattedBigDecimal = formatBigDecimal(importe);
            rowBanco[3] = String.valueOf(ingresoFormattedBigDecimal);
            if (!table.containsKey(ingresoFormattedBigDecimal)) {
                ListsConnector listsConnector = new ListsConnector();
                listsConnector.getRowsBanco().add(rowBanco);
                table.put(ingresoFormattedBigDecimal, listsConnector);
            }
            else {
                ListsConnector listsConnector = table.get(ingresoFormattedBigDecimal);
                listsConnector.getRowsBanco().add(rowBanco);
            }
        }
        return table;
    }

    public void showAll(Map<BigDecimal, ListsConnector> table) {
        Set<BigDecimal> bigDecimals = table.keySet();
        int j = 0;
        String aux = "";
        for (BigDecimal bigDecimal : bigDecimals) {
            aux += "[" + j++ + "]" + bigDecimal + ": (Seneca) " + table.get(bigDecimal).rowsSeneca.size() + " (Banco) " + table.get(bigDecimal).rowsBanco.size() + "\n";
            aux += "\nSENECA\n";
            for (String[] rowSeneca : table.get(bigDecimal).rowsSeneca) {
                for (int i = 0; i < rowSeneca.length - 3; i++) {
                    aux += "\t-" + rowSeneca[i] + "\n";
                }
                aux += "\n";
            }
            aux += "\nBANCO\n";
            for (String[] rowBanco : table.get(bigDecimal).rowsBanco) {
                for (int i = 0; i < rowBanco.length - 4; i++) {
                    aux += "\t-" + rowBanco[i] + "\n";
                }
                aux += "\n";
            }
        }
        System.out.println(aux);
    }

    public void showIncompletes(Map<BigDecimal, ListsConnector> table) {
        Set<BigDecimal> bigDecimals = table.keySet();
        int j = 0;
        String aux = "";
        for (BigDecimal bigDecimal : bigDecimals) {
            ListsConnector listsConnector = table.get(bigDecimal);
            List<String[]> rowsSeneca = listsConnector.rowsSeneca;
            List<String[]> rowsBanco = listsConnector.rowsBanco;
            if (rowsSeneca.size() != rowsBanco.size()) {
                aux += "[" + j++ + "]" + bigDecimal + ": (Seneca) " + table.get(bigDecimal).rowsSeneca.size() + " (Banco) " + table.get(bigDecimal).rowsBanco.size() + "\n";
                aux += "\nSENECA\n";
                for (String[] rowSeneca : table.get(bigDecimal).rowsSeneca) {
                    for (int i = 0; i < rowSeneca.length - 3; i++) {
                        aux += "\t-" + rowSeneca[i] + "\n";
                    }
                    aux += "\n";
                }
                aux += "\nBANCO\n";
                for (String[] rowBanco : table.get(bigDecimal).rowsBanco) {
                    for (int i = 0; i < rowBanco.length - 4; i++) {
                        aux += "\t-" + rowBanco[i] + "\n";
                    }
                    aux += "\n";
                }
            }
        }
        System.out.println(aux);
    }

    public List<String[]> listRows(File file) throws IOException, CsvException {
        FileReader fileReader = new FileReader(file);
        CSVReader csvReader = new CSVReader(fileReader);
        List<String[]> rows = csvReader.readAll();
        rows.remove(0);
        csvReader.close();
        return rows;
    }

    public BigDecimal formatBigDecimal(String importe) {
        if (importe != null && !importe.trim().isEmpty()) {
            importe = importe.replace(',', '.');
            BigDecimal importeBigDecimal = new BigDecimal(importe);
            DecimalFormatSymbols symbols = new DecimalFormatSymbols();
            symbols.setDecimalSeparator('.');
            DecimalFormat format = new DecimalFormat("0.00", symbols);
            String importeFormatted = format.format(importeBigDecimal);
            BigDecimal importeFormattedBigDecimal = new BigDecimal(importeFormatted);
            return importeFormattedBigDecimal;
        }
        else {
            return new BigDecimal("0");
        }
    }

    public int countRowsSeneca(Map<BigDecimal, ListsConnector> table) {
        int storage = 0;
        Set<BigDecimal> bigDecimals = table.keySet();
        for (BigDecimal bigDecimal : bigDecimals) {
            storage += table.get(bigDecimal).rowsSeneca.size();
        }
        return storage;
    }

    public int countRowsBanco(Map<BigDecimal, ListsConnector> table) {
        int storage = 0;
        Set<BigDecimal> bigDecimals = table.keySet();
        for (BigDecimal bigDecimal : bigDecimals) {
            storage += table.get(bigDecimal).rowsBanco.size();
        }
        return storage;
    }

    public int[] countRowsSenecaAndBanco(Map<BigDecimal, ListsConnector> table) {
        int storageSeneca = 0;
        int storageBanco = 0;
        Set<BigDecimal> bigDecimals = table.keySet();
        for (BigDecimal bigDecimal : bigDecimals) {
            storageSeneca += table.get(bigDecimal).rowsSeneca.size();
            storageBanco += table.get(bigDecimal).rowsBanco.size();
        }
        int[] storages = new int[]{storageSeneca, storageBanco};
        return storages;
    }

    public void printCsv(File file) throws IOException, CsvException {
        FileReader fileReader = new FileReader(file);
        CSVReader csvReader = new CSVReader(fileReader);
        List<String[]> rows = csvReader.readAll();
        for (String[] cols : rows) {
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            for (int i = 0; i < cols.length; i++) {
                System.out.println(i + " : " + cols[i]);
            }
            System.out.println("----------------------------------------------------------------------");
        }
        csvReader.close();
    }
}
