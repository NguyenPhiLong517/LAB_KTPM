package fpoly;

public class ChuoiTienIch {
    public String daoNguoc(String s) { return new StringBuilder(s).reverse().toString(); }
    public boolean laDoiXung(String s) { return s.equalsIgnoreCase(daoNguoc(s)); }
    public int demNguyenAm(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouy".indexOf(c) >= 0) count++;
        }
        return count;
    }
}
