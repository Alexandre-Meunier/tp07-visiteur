package tp07;

public class StringVisitor implements ExpressionVisitor<String> {
    @Override
    public String visitConstante(Constante constante) {
        return Double.toString(constante.getValeur());
    }

    @Override
    public String visitVariable(ExpressionVariable expressionVariable) {
        return expressionVariable.getNomVariable();
    }

    @Override
    public String visitSomme(Somme somme) {
        return "(" + somme.getGauche().accept(this).toString() + " + " + somme.getDroite().accept(this).toString() + ")";
    }

    @Override
    public String visitProduit(Produit produit) {
        return "(" + produit.getGauche().accept(this).toString() + " * " + produit.getDroite().accept(this).toString() + ")";
    }

    @Override
    public String visitQuotient(Quotient quotient) {
        return "(" + quotient.getGauche().accept(this).toString() + " / " + quotient.getDroite().accept(this).toString() + ")";
    }

    @Override
    public String visitDifference(Difference difference) {
        return "(" + difference.getGauche().accept(this).toString() + " - " + difference.getDroite().accept(this).toString() + ")";
    }

    @Override
    public String visitFonction(FonctionExpression fonctionExpression) {
        return fonctionExpression.getFonction().getNom() + fonctionExpression.getArgument().accept(this);
    }
}
