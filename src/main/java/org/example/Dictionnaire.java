package org.example;

public class Dictionnaire implements Triable{
    String[] tab;
    public Dictionnaire(String[] tab)
    {
        this.tab = tab;
    }
    public boolean plusGrand(int i, int j)
    {
        return tab[i].compareTo(tab[j]) > 0;
    }
    public void echanger(int i,int j)
    {
        String buffer;
        buffer = tab[i];
        tab[i] = tab[j];
        tab[j] = buffer;
    }

    public int taille()
    {
        return tab.length;
    }

    public String toString()
    {
        String a ="";
        for (String i : tab)
        {
            a += i + " ";
        }
        return a;
    }
}
