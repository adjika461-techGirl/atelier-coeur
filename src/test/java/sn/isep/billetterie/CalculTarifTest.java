package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    void un_adulte_en_zone_1_paie_200_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 30, false);
        // Assert
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_adulte_de_30_ans_en_zone_3_paie_600_francs() {
        int prix = calcul.prix(3, 30, false);
        assertThat(prix).isEqualTo(600);
    }

    @Test
    void un_senior_de_70_ans_en_zone_2_paie_200_francs() {
        int prix = calcul.prix(2, 70, false);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_etudiant_de_60_ans_en_zone_2_paie_200_francs() {
        int prix = calcul.prix(2, 60, true);
        assertThat(prix).isEqualTo(200);
    }

    @Test
    void un_etudiant_de_20_ans_en_zone_2_paie_300_francs() {
        int prix = calcul.prix(2, 20, true);
        assertThat(prix).isEqualTo(300);
    }
    // TODO chapitre 2 : un test par ligne du tableau des tarifs.
    // TODO chapitre 3 : paramétrer les limites (4 et 5 ans, 59 et 60 ans) et les
    // refus.
}
