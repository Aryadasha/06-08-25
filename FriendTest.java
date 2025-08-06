//Driver Class
public class FriendTest {
    public static void main(String[] args) {
        //membuat object
        Friend Affan = new Friend("Affan", "MTSn 7", 'L' , 14);
        Affan.cetak(); 
        Friend Reza = new Friend("Reza", "SMPn 1 Tulungagung  ", 'L', 15);
        Reza.cetak();
        Friend Raditt = new Friend("Raditt", "SMPn 1 Griyan", 'L', 15);
        Raditt.cetak();
        Friend Noach = new Friend("Noach", "SMPk Imanuel", 'L', 15);
        Noach.cetak();
        Friend Raihan = new Friend("Raihan", "SMP Permata Jingga", 'L', 15);
        Raihan.cetak();
    }
}