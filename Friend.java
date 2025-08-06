public class Friend {
    //property class
    String nmlengkap;
    String sekolah;
    char jk;
    int umur;

    //constructor
    public Friend (String n, String s, char j, int u) {
        nmlengkap = n;
        sekolah = s;
        jk = j;
        umur = u;
    }
    //getter
    //setter
    //method
    public void cetak() {
        System.out.println(nmlengkap);
        System.out.println(sekolah);
        System.out.println("jenis kelamin :" + jk);
        System.out.println(umur + "tahun");
    }

}