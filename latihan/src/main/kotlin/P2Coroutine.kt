import com.example.mobileappminggu1.data.SumberLaporanPalsu
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlin.time.measureTime

fun latihanCoroutine() = runBlocking {
    val sumber = SumberLaporanPalsu()

    val waktuBerurutan = measureTime {
        val profil = sumber.ambilProfil()
        val riwayat = sumber.ambilRiwayat()
        println("Berurutan: $profil, ${riwayat.size} laporan")
    }
    println("Lama berurutan: $waktuBerurutan")

    val waktuBersamaan = measureTime {
        val profil = async { sumber.ambilProfil() }
        val riwayat = async { sumber.ambilRiwayat() }
        println("Bersamaan: ${profil.await()}, ${riwayat.await().size} laporan")
    }
    println("Lama bersamaan: $waktuBersamaan")

    val waktuSatuBaris = measureTime {
        val profil = async { sumber.ambilProfil() }.await()
        val riwayat = async { sumber.ambilRiwayat() }.await()
        println("Satu baris: $profil, ${riwayat.size} laporan")
    }
    println("Lama async lalu langsung await: $waktuSatuBaris")
    // await() langsung menghentikan coroutine sampai operasi selesai.
    // Karena delay sekarang 1000 ms + 1500 ms, waktunya sekitar 2500 ms.
    // Pada versi awal dengan delay 800 ms, hasilnya sekitar 1800 ms.

    println("Detail laporan 2: ${sumber.muatDetail(2)}")
}
