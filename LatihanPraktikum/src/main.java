public class Main {
    public static void main(String[] args) {
       
        MesinKopi mesinLobby = new MesinKopi(); 
        
        mesinLobby.isiUlangBahan(20, 100, 150);
        System.out.println("Siap buat Cappuccino? " + mesinLobby.cekKetersediaanCappuccino());
    }
}