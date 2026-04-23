package org.example;

public class floatTriable implements Triable{
    float[] tab;

    public floatTriable(float[] tab)
    {
        this.tab = tab;
    }
    public boolean plusGrand(int i, int j)
    {
        return tab[i] > tab[j];
    }
    public void echanger(int i, int j)
    {
        float buffer;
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
        for (float i : tab)
        {
            a += i + " ";
        }
        return a;
    }
}
