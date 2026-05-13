package com.example.myrecyclerviewmakanan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView
    private val list = ArrayList<Menu>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvMenu = findViewById(R.id.rvMenu)

        rvMenu.setHasFixedSize(true)

        list.add(
            Menu(
                "Nasi Goreng",
                "Nasi goreng adalah hidangan nasional Indonesia yang dibuat menggunakan nasi putih yang ditumis bersama kecap manis, bawang, cabai, dan berbagai pelengkap.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Nasi putih dingin.\n" +
                        "2. Bawang merah dan bawang putih.\n" +
                        "3. Cabai merah atau cabai rawit.\n" +
                        "4. Kecap manis.\n" +
                        "5. Telur dan ayam suwir.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Tumis bawang dan cabai hingga harum.\n" +
                        "2. Masukkan telur dan ayam.\n" +
                        "3. Tambahkan nasi lalu aduk rata.\n" +
                        "4. Tuang kecap manis.\n" +
                        "5. Sajikan dengan kerupuk dan timun.",
                R.drawable.nasi_goreng
            )
        )

        list.add(
            Menu(
                "Mie Ayam",
                "Mie ayam merupakan hidangan mie khas Indonesia dengan topping ayam berbumbu manis gurih dan kuah kaldu hangat.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Mie telur.\n" +
                        "2. Daging ayam potong kecil.\n" +
                        "3. Kecap manis dan saus tiram.\n" +
                        "4. Bawang putih.\n" +
                        "5. Sawi hijau.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Rebus mie hingga matang.\n" +
                        "2. Tumis bawang dan ayam.\n" +
                        "3. Tambahkan kecap dan bumbu.\n" +
                        "4. Siapkan kuah kaldu.\n" +
                        "5. Sajikan mie dengan topping ayam dan sawi.",
                R.drawable.mie_ayam
            )
        )

        list.add(
            Menu(
                "Bakso",
                "Bakso adalah makanan berkuah khas Indonesia yang terbuat dari daging sapi giling dan tepung tapioka.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Daging sapi halus.\n" +
                        "2. Tepung tapioka.\n" +
                        "3. Bawang putih.\n" +
                        "4. Merica dan garam.\n" +
                        "5. Mie dan bihun.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Campur daging dan tepung.\n" +
                        "2. Bentuk bulatan bakso.\n" +
                        "3. Rebus hingga mengapung.\n" +
                        "4. Siapkan kuah kaldu sapi.\n" +
                        "5. Sajikan dengan mie dan bawang goreng.",
                R.drawable.bakso
            )
        )

        list.add(
            Menu(
                "Rendang",
                "Rendang adalah makanan khas Padang yang dimasak lama dengan santan dan rempah-rempah hingga meresap.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Daging sapi.\n" +
                        "2. Santan kelapa.\n" +
                        "3. Cabai merah.\n" +
                        "4. Lengkuas dan serai.\n" +
                        "5. Daun jeruk dan bawang.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Haluskan semua bumbu.\n" +
                        "2. Tumis hingga harum.\n" +
                        "3. Masukkan santan dan daging.\n" +
                        "4. Masak dengan api kecil.\n" +
                        "5. Aduk hingga kuah mengering.",
                R.drawable.rendang
            )
        )

        list.add(
            Menu(
                "Ayam Geprek",
                "Ayam geprek adalah ayam crispy yang dihancurkan bersama sambal bawang pedas.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Dada ayam fillet.\n" +
                        "2. Tepung bumbu.\n" +
                        "3. Cabai rawit.\n" +
                        "4. Bawang putih.\n" +
                        "5. Minyak goreng.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Balur ayam dengan tepung.\n" +
                        "2. Goreng hingga renyah.\n" +
                        "3. Ulek sambal bawang.\n" +
                        "4. Geprek ayam bersama sambal.\n" +
                        "5. Sajikan dengan nasi hangat.",
                R.drawable.ayam_geprek
            )
        )

        list.add(
            Menu(
                "Soto Ayam",
                "Soto ayam adalah makanan berkuah kuning khas Indonesia yang dibuat dari kaldu ayam dan rempah.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Ayam rebus.\n" +
                        "2. Kunyit dan serai.\n" +
                        "3. Bawang merah dan bawang putih.\n" +
                        "4. Bihun dan kol.\n" +
                        "5. Telur rebus.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Rebus ayam hingga empuk.\n" +
                        "2. Tumis bumbu halus.\n" +
                        "3. Campurkan ke kuah.\n" +
                        "4. Tambahkan bihun dan ayam.\n" +
                        "5. Sajikan dengan telur dan bawang goreng.",
                R.drawable.soto_ayam
            )
        )

        list.add(
            Menu(
                "Sate Ayam",
                "Sate ayam adalah potongan ayam yang ditusuk lalu dibakar dan disajikan dengan saus kacang.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Daging ayam.\n" +
                        "2. Kecap manis.\n" +
                        "3. Bawang putih.\n" +
                        "4. Kacang tanah.\n" +
                        "5. Tusuk sate.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Potong ayam kecil-kecil.\n" +
                        "2. Marinasi dengan bumbu.\n" +
                        "3. Tusuk ayam.\n" +
                        "4. Bakar hingga matang.\n" +
                        "5. Sajikan dengan saus kacang.",
                R.drawable.sate_ayam
            )
        )

        list.add(
            Menu(
                "Ikan Bakar",
                "Ikan bakar adalah hidangan ikan yang dibumbui rempah lalu dibakar hingga harum.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Ikan segar.\n" +
                        "2. Bawang merah dan putih.\n" +
                        "3. Cabai dan kunyit.\n" +
                        "4. Kecap manis.\n" +
                        "5. Jeruk nipis.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Bersihkan ikan.\n" +
                        "2. Lumuri dengan bumbu.\n" +
                        "3. Diamkan beberapa menit.\n" +
                        "4. Bakar hingga matang.\n" +
                        "5. Sajikan dengan sambal.",
                R.drawable.ikan_bakar
            )
        )

        list.add(
            Menu(
                "Rawon",
                "Rawon adalah sup daging khas Jawa Timur dengan kuah hitam dari kluwek.\n\n" +
                        "Bahan Dasar\n" +
                        "1. Daging sapi.\n" +
                        "2. Kluwek.\n" +
                        "3. Bawang merah dan putih.\n" +
                        "4. Serai dan daun jeruk.\n" +
                        "5. Tauge pendek.\n\n" +
                        "Langkah Memasak\n" +
                        "1. Rebus daging hingga empuk.\n" +
                        "2. Haluskan bumbu dan kluwek.\n" +
                        "3. Tumis hingga harum.\n" +
                        "4. Campurkan ke kuah.\n" +
                        "5. Sajikan dengan nasi dan telur asin.",
                R.drawable.rawon
            )
        )

        showRecyclerList()
    }

    private fun showRecyclerList() {

        rvMenu.layoutManager = LinearLayoutManager(this)

        val listMenuAdapter = ListMenuAdapter(list)

        rvMenu.adapter = listMenuAdapter
    }
}