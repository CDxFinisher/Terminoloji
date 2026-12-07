package com.example.sizinpaketadiniz;


import java.util.Scanner;

public class CD_Term {

    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);

        String[] sorular = {
                "Dopamin nedir?",
                "Tolerans ne demektir?",
                "Yoksunluk ne anlama gelir?"
        };

        String[][] secenekler = {
                {"A) Kemik yapısı.", "B) Hormon", "C) Beyinde ödül sistemiyle ilişkili nörotransmitter madde.", "D) Vitamin."},
                {"A) Aynı etki için daha fazla uyaran isteme", "B) Bir hastalık adı", "C) Kas türü", "D) Sindirim enzimi"},
                {"A) Keyif hali", "B) Madde bırakıldığında görülen belirtiler", "C) Uyku hali", "D) Enerji artışı"}
        };


        char[] dogru = {'C', 'A', 'B'};


        String[] aciklama = {
                "Dopamin: Beyindeki ödül sistemiyle ilişkili bir NÖROTRANSMITTER'dir. Motivasyon, haz ve bağımlılık döngüsünde önemli rol oynar.",
                "Tolerans: Aynı etkiyi almak için zamanla daha yüksek doz veya daha fazla uyarana ihtiyaç duyma durumudur. Bağımlılığın temel mekanizmalarından biridir.",
                "Yoksunluk: Kullanılan madde aniden bırakıldığında ortaya çıkan fiziksel ve psikolojik belirtilerdir (anksiyete, titreme, sinirlilik vb.)."
        };

        int puan = 0;

        System.out.println("Tıbbi Terminoloji Testine Hoşgeldiniz!");


        for (int i = 0; i < sorular.length; i++) {
            System.out.println("Soru " + (i + 1) + ": " + sorular[i]);

            for (String s : secenekler[i]) {
                System.out.println(s);
            }

            System.out.print("Cevabın (A/B/C/D): ");
            char cevap = oku.nextLine().toUpperCase().charAt(0);

            if (cevap == dogru[i]) {
                System.out.println("✅ Doğru! +10 puan");

                puan += 10;
            } else {
                System.out.println("❌ Yanlış!");
                System.out.println("Doğru cevap: " + dogru[i]);
                System.out.println("Bilgi: " + aciklama[i]);

                puan -= 5 ;

            }
        }

        System.out.println("Test bitti.");
        System.out.println("Toplam puanın: " + puan);
        if (puan >= 20) System.out.println("Seviye: Çok İyi 🎉");
        else if (puan >= 10) System.out.println("Seviye: Orta 🙂");
        else System.out.println("Seviye: Geliştirilebilir 💡");
    }
}
