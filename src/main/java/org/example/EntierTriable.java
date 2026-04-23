package org.example;

public class EntierTriable implements Triable{
    int[] tab;

    public EntierTriable(int[] tab)
    {
        this.tab = tab;
    }
    public boolean plusGrand(int i, int j)
    {
        return tab[i] > tab[j];
    }
    public void echanger(int i, int j)
    {
            int buffer;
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
        for (int i : tab)
        {
            a += i + " ";
        }
        return a;
    }
}
