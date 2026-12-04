import com.example.mobileappminggu1.data.SumberLaporanPalsu
import com.example.mobileappminggu1.model.StatusLaporan
import com.example.mobileappminggu1.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.time.measureTime

fun latihanFlow() = runBlocking {
    val aliran = SumberLaporanPalsu().pantau(1)

    val lama = measureTime {
        aliran.collect { println("Pengamat pertama: ${it.status.label()}") }
        aliran.collect { println("Pengamat kedua: ${it.status.label()}") }
    }
    println("Lama dua kali collect: $lama")

    // filter harus lebih dahulu jika predicate-nya membaca StatusLaporan.
    // Setelah map, nilai sudah String sehingga it.status tidak tersedia lagi.
    aliran
        .filter { it.status != StatusLaporan.Baru }
        .map { it.status.label() }
        .collect { println("filter lalu map: $it") }

    println("Map lalu filter valid jika predicate-nya disesuaikan menjadi String:")
    aliran
        .map { it.status.label() }
        .filter { it != "Baru" }
        .collect { println("map lalu filter: $it") }
}
