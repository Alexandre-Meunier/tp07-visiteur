package tp07;

import tp07.fonction.Cos;

import java.util.HashMap;
import java.util.Map;

public class Calculateur {
    public static void main(String[] args) {
        Map<String, Double> valeursVariables = new HashMap<String, Double>();
        valeursVariables.put("x", 5.0);

        Expression e1 = new Somme(new Constante(2), new ExpressionVariable("x"));
        System.out.println(e1.accept(new StringVisitor()) + " = " + e1.accept(new CalculVisitor(valeursVariables)));

        Expression e2 = new Produit(e1, new Constante(5));
        System.out.println(e2.accept(new StringVisitor()) + " = " + e2.accept(new CalculVisitor(valeursVariables)));

        Expression e3 = new FonctionExpression(new Cos(), e2);
        System.out.println(e3.accept(new StringVisitor()) + " = " + e3.accept(new CalculVisitor(valeursVariables)));
    }
}
