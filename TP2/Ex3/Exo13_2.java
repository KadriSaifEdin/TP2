/*Exercice 3:

1) c1 == c3 ?
Analyse : c3 = c1, donc les deux variables réfèrent au même objet en mémoire.
Réponse : vrai
Explication : == compare les références, pas les valeurs internes.

2) c1.value() == c2.value() ?
Analyse : c1.value() = 1 et c2.value() = 1
Réponse : vrai
Explication : ici on compare les valeurs entières à l’intérieur des objets.

3) c1 == c2 ?
Analyse : c1 et c2 sont deux objets différents, même si leurs valeurs sont identiques.
Réponse : faux
Explication : == compare les références, pas les contenus.

4) c1.value() == c1.incremente().value() ?
Analyse :
Avant l’incrémentation : c1.value() = 1
Après c1.incremente() : c1.value() = 2
Réponse : faux
Explication : la valeur change après l’incrémentation, donc la comparaison est fausse.

5) Conclusion sur l’égalité en Java
== → compare les références (si deux variables pointent vers le même objet).
Pour comparer les valeurs internes, il faut utiliser .value() ou redéfinir .equals().
Modifier un objet via une méthode affecte toutes les variables qui pointent vers ce même objet.*/

class Compteur {
    int x;

    Compteur(int n) {
        x = n;
    }

    Compteur incremente() {
        x++;
        return this;
    }

    int value() {
        return x;
    }
}

public class Exo13_2 {
    public static void main(String[] args) {
        Compteur c1, c2, c3;

        c1 = new Compteur(0);
        c1.incremente();
        c2 = new Compteur(1);
        c3 = c1;


        if (c1 == c3) {
            System.out.println("c1 et c3 sont egaux");
        } else {
            System.out.println("c1 et c3 ne sont pas egaux");
        }


        if (c1.value() == c2.value()) {
            System.out.println("c1 et c2 ont même valeur");
        } else {
            System.out.println("c1 et c2 n'ont pas la même valeur");
        }


        if (c1 == c2) {
            System.out.println("c1 et c2 sont egaux");
        } else {
            System.out.println("c1 et c2 ne sont pas egaux");
        }


        if (c1.value() == c1.incremente().value()) {
            System.out.println("c1 et c1 incremente ont même valeur");
        } else {
            System.out.println("c1 et c1 incremente n'ont pas la même valeur");
 }
}
}