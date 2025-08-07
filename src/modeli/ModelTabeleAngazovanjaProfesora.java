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
public class ModelTabeleAngazovanjaProfesora extends AbstractTableModel {

    ArrayList<Angazovanje> lista;
    String[] kolone = {"Predmet", "Datum angazovanja"};

    public ModelTabeleAngazovanjaProfesora() {
        lista = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        if (lista == null) {
            return 0;
        }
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
                return a.getPredmet();
            case 1:
                return sdf.format(a.getDatumAngazovanja());

            default:
                return "return!";
        }
    }

    public void dodajAngazovanja(ArrayList<Angazovanje> angazovanjaProfesora) {
        lista = angazovanjaProfesora;
        fireTableDataChanged();
    }

    public Angazovanje vratiIzabranoAngazovanje(int row) {
        return lista.get(row);
    }

}
