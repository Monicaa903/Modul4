import java.util.Scanner;

class Pelanggan {
    String nama;
    String nomorPonsel;
    double saldo;

   
    public Pelanggan(String nama, String nomorPonsel) {
        this.nama = nama;
        this.nomorPonsel = nomorPonsel;
        this.saldo = 0; 
        System.out.println("Akun Berhasil Dibuat untuk : " + this.nama);
    }

    public void isiDana(double nominal) {
       
        if (nominal >= 10000) {
            this.saldo += nominal;
            System.out.println("Struk Resi");
            System.out.println("Nominal: Rp " + nominal);
            System.out.println("Status : Berhasil");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~");
        } else {
           
            System.out.println("Setoran minimum adalah Rp 10.000");
        }
    }

    
    public void bayarTagihan(double tagihan) {
      
        if (this.saldo >= tagihan) {
            this.saldo -= tagihan;
            System.out.println("Pelunasan tagihan sebesar Rp " + tagihan + " BERHASIL.");
        } else {
            
            System.out.println("Saldo tidak mencukupi untuk tagihan Rp " + tagihan);
        }
    }
    public void tampilkanSaldo() {
        System.out.println("Sisa Saldo " + this.nama + " (081234567): Rp " + this.saldo);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

      
        Pelanggan user1 = new Pelanggan("Anton", "081234567");

        
        System.out.print("\nMasukkan nominal setoran pertama: ");
        user1.isiDana(input.nextDouble());

        
        System.out.print("Masukkan nominal tagihan listrik: ");
        user1.bayarTagihan(input.nextDouble());

      
        System.out.print("\nMasukkan nominal setoran kedua: ");
        user1.isiDana(input.nextDouble());

       
        System.out.print("Coba bayar tagihan listrik lagi ");
        user1.bayarTagihan(input.nextDouble());

        System.out.println("\n~~~ Status Akhir ~~~");
        user1.tampilkanSaldo();

        input.close();
    }
}