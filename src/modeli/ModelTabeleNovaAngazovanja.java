/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modeli;

import domen.Angazovanje;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ari
 */
public class ModelTabeleNovaAngazovanja extends AbstractTableModel {

    ArrayList<Angazovanje> lista;
    String[] kolone = {"Profesor", "Datum angazovanja"};

    public ModelTabeleNovaAngazovanja() {
        lista = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return kolone[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Angazovanje a = lista.get(rowIndex);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        switch (columnIndex) {
            case 0:
                return a.getProfesor();
            case 1:
                return sdf.format(a.getDatumAngazovanja());

            default:
                return "return!";
        }
    }

    public void dodajAngazovanje(Angazovanje a) {
        lista.add(a);
        fireTableDataChanged();
    }

    public void obrisiAngazovanje(int row) {
        lista.remove(row);
        fireTableDataChanged();
    }

    public ArrayList<Angazovanje> getLista() {
        return lista;
    }

}
