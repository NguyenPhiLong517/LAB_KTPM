package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChuoiTienIchTest {
    private final ChuoiTienIch chuoi = new ChuoiTienIch();
    @Test void daoNguocChuoi() { assertEquals("cba", chuoi.daoNguoc("abc")); }
    @ParameterizedTest(name = "{0} là chuỗi đối xứng")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    void kiemTraDoiXung(String s) { assertTrue(chuoi.laDoiXung(s)); }
    @ParameterizedTest(name = "đếm nguyên âm của {0}")
    @CsvSource({"java, 2", "fpoly, 2", "xyz, 1", "bcd, 0"})
    void demNguyenAm(String s, int expected) { assertEquals(expected, chuoi.demNguyenAm(s)); }
}
