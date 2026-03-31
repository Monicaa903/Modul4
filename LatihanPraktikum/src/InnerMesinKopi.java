
class MesinKopi {
    float bijiKopi;
    float air;
    float susu;

    public MesinKopi() {
        this.bijiKopi = 0;
        this.air = 0;
        this.susu = 0;
    }

    
    public void isiUlangBahan(float tambahKopi, float tambahAir, float tambahSusu) {
        this.bijiKopi += tambahKopi; 
        this.air += tambahAir;
        this.susu += tambahSusu;
        System.out.println("Bahan baku berhasil diisi ulang."); 
    }


    public boolean cekKetersediaanCappuccino() {
        if (this.bijiKopi >= 15 && this.air >= 50 && this.susu >= 100) {
            return true; 
        } else {
            return false;
        }
    }
}


