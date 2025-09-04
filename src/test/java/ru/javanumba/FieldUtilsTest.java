package ru.javanumba;


import org.junit.Test;
import ru.javanumba.pox.utils.FieldUtils;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class FieldUtilsTest {

    @Test
    public void test(){
        int[][] field = FieldUtils.getField(10, 20);

        assertThat(field.length).isEqualTo(10);
        assertThat(field[0].length).isEqualTo(20);
        assertThat(field[9].length).isEqualTo(20);
        assertThat(field[9][19]).isEqualTo(0);
        assertThatThrownBy(() -> {
            int value = field[10][20];
        }).isInstanceOf(IndexOutOfBoundsException.class);
    }
}