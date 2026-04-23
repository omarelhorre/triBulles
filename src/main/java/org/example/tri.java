package org.example;

public class tri
{
    static void triBulles(Triable t)
    {
        boolean change = false;
        do {
            change = false;
            for (int i = 0; i < t.taille() - 1; i++)
                {
                    if (t.plusGrand(i, i + 1))
                    {
                        t.echanger(i, i + 1);
                        change = true;
                    }
                }
            }while(change);
    }
}
