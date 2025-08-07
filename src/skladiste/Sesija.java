/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package skladiste;

import domen.Radnik;

/**
 *
 * @author Ari
 */
public class Sesija {

    private static Sesija instance;
    private Radnik ulogovani;

    private Sesija() {
    }

    public static Sesija getInstance() {
        if (instance == null) {
            instance = new Sesija();
        }
        return instance;
    }

    public void setUlogovani(Radnik ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Radnik getUlogovani() {
        return ulogovani;
    }

}
