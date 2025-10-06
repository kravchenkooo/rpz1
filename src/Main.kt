// Варіант №9

fun main() {
    println("КОНТРОЛЬНИЙ ПРИКЛАД 1")
    calculateFuelData(
        H = 1.9, C = 21.1, S = 2.6, N = 0.2, O = 7.1, W = 53.0, A = 14.1
    )

    println("\nКОНТРОЛЬНИЙ ПРИКЛАД 2")
    calculateFuelData(
        H = 11.20, C = 85.50, S = 2.50, N = 0.0, O = 0.80, W = 2.00, A = 0.15
    )

    println("\nВАРІАНТ №9")
    calculateFuelData(
        H = 2.6, C = 38.6, S = 3.8, N = 0.8, O = 3.1, W = 11.0, A = 40.1
    )
}

// універсальна функція розрахунку
fun calculateFuelData(H: Double, C: Double, S: Double, N: Double, O: Double, W: Double, A: Double) {
    println("Вхідні дані:")
    println("H=$H%, C=$C%, S=$S%, N=$N%, O=$O%, W=$W%, A=$A%\n")

    val kRS = 100 / (100 - W)        // від робочої до сухої маси
    val kRG = 100 / (100 - W - A)    // від робочої до горючої маси

    println("Коефіцієнти переходу:")
    println("КРС (робоча → суха) = %.3f".format(kRS))
    println("КРГ (робоча → горюча) = %.3f\n".format(kRG))

    val Hs = H * kRS
    val Cs = C * kRS
    val Ss = S * kRS
    val Ns = N * kRS
    val Os = O * kRS
    val As = A * kRS

    println("Склад сухої маси (%):")
    println("Hс=%.3f, Cс=%.3f, Sс=%.3f, Nс=%.3f, Oс=%.3f, Aс=%.3f".format(Hs, Cs, Ss, Ns, Os, As))
    println("Перевірка суми = %.3f%%".format(Hs + Cs + Ss + Ns + Os + As))
    println()

    // ----
    val Hg = H * kRG
    val Cg = C * kRG
    val Sg = S * kRG
    val Ng = N * kRG
    val Og = O * kRG

    println("Склад горючої маси (%):")
    println("Hг=%.3f, Cг=%.3f, Sг=%.3f, Nг=%.3f, Oг=%.3f".format(Hg, Cg, Sg, Ng, Og))
    println("Перевірка суми = %.3f%%".format(Hg + Cg + Sg + Ng + Og))
    println()


    val Qr = 339 * C + 1030 * H - 108.8 * (O - S) - 25 * W
    val Qr_MJ = Qr / 1000


    val Qd = Qr_MJ * (100 / (100 - W))
    val Qg = Qr_MJ * (100 / (100 - W - A))

    println("Нижча теплота згоряння:")
    println("Для робочої маси: Qрн = %.4f МДж/кг".format(Qr_MJ))
    println("Для сухої маси:   Qсн = %.4f МДж/кг".format(Qd))
    println("Для горючої маси: Qгн = %.4f МДж/кг".format(Qg))
}
