package org.arinfo.easystation.utils.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional
public class ConverterChiffreToLettreImpl implements ConverterChiffreToLettre {
    private static final String[] tensNames = {
            "",
            " dix",
            " vingt",
            " trente",
            " quarante",
            " cinquante",
            " soixante",
            " soixante-dix",
            " quatre-vingt",
            " quatre-vingt-dix"
    };

    private static final String[] numNames = {
            "",
            " un",
            " deux",
            " trois",
            " quatre",
            " cinq",
            " six",
            " sept",
            " huit",
            " neuf",
            " dix",
            " onze",
            " douze",
            " treize",
            " quatorze",
            " quinze",
            " seize",
            " dix-sept",
            " dix-huit",
            " dix-neuf"
    };

    private static final String[] thousandsNames = {
            "",
            " mille",
            " million",
            " milliard",
            " billion",
            " billiard",
            " trillion",
            " trilliard"
    };

    private static final String[] thousandsNamesFeminine = {
            "",
            " mille",
            " million",
            " milliarde",
            " billion",
            " billiarde",
            " trillion",
            " trilliarde"
    };

    private static String convertLessThanOneThousand(int number) {
        String soFar;

        if (number % 100 < 20) {
            soFar = numNames[number % 100];
            number /= 100;
        } else {
            soFar = numNames[number % 10];
            number /= 10;

            soFar = tensNames[number % 10] + soFar;
            number /= 10;
        }
        if (number == 0) return soFar;
        /*if (number >= numNames.length) {
            // Traiter le cas où number est supérieur à la taille du tableau numNames
            return "Nombre trop grand";
        }*/
        if(number==1)
            return " cent" + soFar;
        return numNames[number] + " cent" + soFar;
    }

    @Override
    public String convert(double number)
    {
        String result = "";
        boolean isNegative = false;

        // Séparation de la partie entière et de la partie décimale du nombre
        long partieEntiere = (long) number;
        long partieDecimale = Math.round((number - partieEntiere) * 100);

        // Traitement des nombres négatifs
        if (partieEntiere < 0) {
            isNegative = true;
            partieEntiere = -partieEntiere;
        }

        // Conversion de la partie entière en lettres
        if (partieEntiere == 0)
        {
            result = "zero";
        } else {
            int i = 0;
            while (partieEntiere > 0) {
                int thousands = (int) (partieEntiere % 1000);
                if (thousands > 0) {
                    String conversion = convertLessThanOneThousand(thousands);
                    if (i > 2) {
                        // Utiliser les noms de milliers féminins pour les indices supérieurs à 2
                        result = conversion + thousandsNamesFeminine[i] + result + " Dirhams";
                    } else {
                        result = conversion + thousandsNames[i] + result + " Dirhams";
                    }
                }
                partieEntiere /= 1000;
                i++;
            }
        }

        if (isNegative)
        {
            result = "moins " + result;
        }

        // Ajout de la partie décimale en lettres, si elle existe
        if (partieDecimale > 0)
        {
            result += " et " + convertLessThanOneThousand((int) partieDecimale) + " centimes";
        }

        return result;
    }
}
