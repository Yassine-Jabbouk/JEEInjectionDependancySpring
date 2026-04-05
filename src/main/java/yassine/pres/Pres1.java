package yassine.pres;

import yassine.dao.DaoImpl;
import yassine.dao.IDao;
import yassine.metier.MetierImpl;
import yassine.ext.DaoImplV2;

public class Pres1 {
    public static void main(String[] args) {
        DaoImplV2 d = new DaoImplV2();
        MetierImpl metier = new MetierImpl(d);//Injection via constructeur par parametre
        System.out.println("Res = "+metier.calcul());
    }
}
