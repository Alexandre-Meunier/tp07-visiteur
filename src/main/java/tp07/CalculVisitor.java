package tp07;

import java.util.Map;

public class CalculVisitor implements ExpressionVisitor<Double> {

    private Map<String, Double> valeursVariables;

    public CalculVisitor(Map<String, Double> valeursVariables) {
        this.valeursVariables = valeursVariables;
    }

    @Override
    public Double visitConstante(Constante constante) {
        return constante.getValeur();
    }

    @Override
    public Double visitVariable(ExpressionVariable expressionVariable) {
        return valeursVariables.get(expressionVariable.getNomVariable());
    }

    @Override
    public Double visitSomme(Somme somme) {
        return somme.getGauche().accept(this) + somme.getDroite().accept(this);
    }

    @Override
    public Double visitProduit(Produit produit) {
        return produit.getGauche().accept(this) * produit.getDroite().accept(this);
    }

    @Override
    public Double visitQuotient(Quotient quotient) {
        return null;
    }

    @Override
    public Double visitDifference(Difference difference) {
        return difference.getGauche().accept(this) - difference.getDroite().accept(this);
    }

    @Override
    public Double visitFonction(FonctionExpression fonctionExpression) {
        return fonctionExpression.getFonction().evaluer(fonctionExpression.getArgument().accept(this));
    }
}
