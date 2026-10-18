package V.DiviseParSections.App.D4.ControleApps.App.FragID1.VendeursContent.Fragment.Preview

import EntreApps.Shared.Models.M09AppCompt
import EntreApps.Shared.Models.Relative_Vents.Models.M14VentPeriode
import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.text.TextPaint
import android.util.Log
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private const val TAG = "GenerateBalanceSchema"

fun generateBalanceSchemaImage(
    context: Context,
    list_M14VentPeriode: List<M14VentPeriode>,
    relative_M9AppCompt: M09AppCompt?
): Uri? {
    return try {
        // Filtrer les périodes valides (balance_est_bien_calcule == true)
        // Triées par ordre chronologique pour que la courbe aille de gauche à droite
        val validPeriods = list_M14VentPeriode
            .filter { it.balance_est_bien_calcule }
            .sortedBy { it.creationTimestamp }

        if (validPeriods.isEmpty()) {
            Log.w(TAG, "Aucune période validée avec balance_est_bien_calcule")
            return null
        }

        val scale = 2
        val imgWidth = 560
        val imgHeight = 420

        val bitmap = Bitmap.createBitmap(imgWidth * scale, imgHeight * scale, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap).apply {
            drawColor(Color.parseColor("#F8FAFC"))
            scale(scale.toFloat(), scale.toFloat())
        }

        renderBalanceSchema(
            canvas = canvas,
            periods = validPeriods,
            vendorName = relative_M9AppCompt?.nom?.ifBlank { "Vendeur" } ?: "Vendeur",
            width = imgWidth.toFloat(),
            height = imgHeight.toFloat()
        )

        val fileName = "schema_balance_${System.currentTimeMillis()}.jpg"
        val uri = saveSchemaJpg(context, bitmap, fileName).also {
            bitmap.recycle()
        }

        if (uri != null) {
            Log.d(TAG, "Schéma généré avec succès: $uri")
        } else {
            Log.e(TAG, "Échec de sauvegarde du schéma JPG")
        }
        uri
    } catch (e: Exception) {
        Log.e(TAG, "Erreur génération schéma", e)
        null
    }
}

private fun renderBalanceSchema(
    canvas: Canvas,
    periods: List<M14VentPeriode>,
    vendorName: String,
    width: Float,
    height: Float
) {
    // ── En-tête ──────────────────────────────────────────────────────────────
    val headerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 15f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        color = Color.parseColor("#0F172A")
    }
    val subHeaderPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 10f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        color = Color.parseColor("#475569")
    }
    val dateHeaderPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 9f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        color = Color.parseColor("#64748B")
    }

    val headerBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.FILL
    }
    canvas.drawRect(0f, 0f, width, 56f, headerBgPaint)

    val separatorPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#E2E8F0")
        strokeWidth = 1f
        style = Paint.Style.STROKE
    }
    canvas.drawLine(0f, 56f, width, 56f, separatorPaint)

    canvas.drawText("📊 توازن فترات البيع — Suivi des Soldes", 16f, 24f, headerPaint)
    canvas.drawText("البائع: $vendorName", 16f, 44f, subHeaderPaint)

    val todayStr = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(Date())
    dateHeaderPaint.textAlign = Paint.Align.RIGHT
    canvas.drawText(todayStr, width - 16f, 24f, dateHeaderPaint)
    canvas.drawText("${periods.size} Période${if (periods.size > 1) "s" else ""}", width - 16f, 44f, dateHeaderPaint)

    // ── Zone du Graphique ───────────────────────────────────────────────────
    val chartLeft = 70f
    val chartRight = width - 24f
    val chartTop = 85f
    val chartBot = height - 55f
    val chartW = chartRight - chartLeft
    val chartH = chartBot - chartTop

    val minBal = periods.minOf { it.save_balence_par_chiffre }
    val maxBal = periods.maxOf { it.save_balence_par_chiffre }
    val spanRaw = (maxBal - minBal).coerceAtLeast(100.0)
    val yMin = minBal - spanRaw * 0.15
    val yMax = maxBal + spanRaw * 0.15
    val ySpan = yMax - yMin

    val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#E2E8F0")
        strokeWidth = 0.8f
        style = Paint.Style.STROKE
    }
    val axisLabelPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 8f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        color = Color.parseColor("#64748B")
        textAlign = Paint.Align.RIGHT
    }

    val gridLevels = 4
    for (step in 0..gridLevels) {
        val frac = step.toFloat() / gridLevels
        val valAtLine = yMin + frac * ySpan
        val gy = chartBot - frac * chartH

        canvas.drawLine(chartLeft, gy, chartRight, gy, gridPaint)
        val labelVal = String.format(Locale.FRANCE, "%.0f", valAtLine)
        canvas.drawText(labelVal, chartLeft - 6f, gy + 3f, axisLabelPaint)
    }

    val axisBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#94A3B8")
        strokeWidth = 1.2f
        style = Paint.Style.STROKE
    }
    canvas.drawLine(chartLeft, chartTop, chartLeft, chartBot, axisBorderPaint)
    canvas.drawLine(chartLeft, chartBot, chartRight, chartBot, axisBorderPaint)

    val n = periods.size
    fun px(i: Int): Float = if (n == 1) chartLeft + chartW / 2f else chartLeft + i * (chartW / (n - 1).toFloat())
    fun py(bal: Double): Float = (chartBot - ((bal - yMin) / ySpan).toFloat() * chartH).coerceIn(chartTop, chartBot)

    // Zone remplie sous la courbe
    if (n > 1) {
        val areaPath = Path().apply {
            moveTo(px(0), chartBot)
            periods.forEachIndexed { i, p ->
                lineTo(px(i), py(p.save_balence_par_chiffre))
            }
            lineTo(px(n - 1), chartBot)
            close()
        }
        val areaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#3B82F6")
            alpha = 25
            style = Paint.Style.FILL
        }
        canvas.drawPath(areaPath, areaPaint)

        // Ligne reliant les points
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#2563EB")
            strokeWidth = 2.5f
            style = Paint.Style.STROKE
        }
        for (i in 0 until n - 1) {
            canvas.drawLine(
                px(i), py(periods[i].save_balence_par_chiffre),
                px(i + 1), py(periods[i + 1].save_balence_par_chiffre),
                linePaint
            )
        }
    }

    // Points + Badges + Dates en Arabe
    val badgeTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 8.5f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
    }
    val dateTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 8f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        color = Color.parseColor("#475569")
        textAlign = Paint.Align.CENTER
    }

    periods.forEachIndexed { i, period ->
        val cx = px(i)
        val cy = py(period.save_balence_par_chiffre)

        val prevBal = if (i > 0) periods[i - 1].save_balence_par_chiffre else null
        val delta = if (prevBal != null) period.save_balence_par_chiffre - prevBal else null

        val dotColor = when {
            delta == null -> Color.parseColor("#2563EB")
            delta >= 0 -> Color.parseColor("#16A34A")    // Vert
            else -> Color.parseColor("#DC2626")          // Rouge
        }

        // Point externe blanc + interne coloré
        canvas.drawCircle(cx, cy, 6f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE; style = Paint.Style.FILL
        })
        canvas.drawCircle(cx, cy, 4.5f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = dotColor; style = Paint.Style.FILL
        })

        // Badge au-dessus du point: 💾 34500 (+18500 ↗)
        val deltaStr = if (delta != null) {
            if (delta >= 0) " (+%.0f ↗)".format(Locale.FRANCE, delta)
            else " (%.0f ↘)".format(Locale.FRANCE, delta)
        } else ""
        val badgeText = "💾 %.0f$deltaStr".format(Locale.FRANCE, period.save_balence_par_chiffre)

        val textWidth = badgeTextPaint.measureText(badgeText)
        val badgeW = textWidth + 12f
        val badgeH = 16f
        val bLeft = (cx - badgeW / 2f).coerceIn(chartLeft - 10f, chartRight - badgeW + 10f)
        val bTop = (cy - badgeH - 10f).coerceAtLeast(chartTop - 15f)

        val badgeBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = dotColor
            style = Paint.Style.FILL
        }
        canvas.drawRoundRect(
            RectF(bLeft, bTop, bLeft + badgeW, bTop + badgeH),
            4f, 4f,
            badgeBgPaint
        )
        canvas.drawText(badgeText, bLeft + badgeW / 2f, bTop + badgeH - 4.5f, badgeTextPaint)

        // Date en Arabe sous l'axe X (en quinconce)
        val dateLabel = getArabicDateSchema(period.creationTimestamp)
        val dateY = if (i % 2 == 0) chartBot + 18f else chartBot + 34f
        canvas.drawText(dateLabel, cx, dateY, dateTextPaint)
    }
}

private fun saveSchemaJpg(context: Context, bitmap: Bitmap, fileName: String): Uri? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        saveSchemaViaMediaStore(context, bitmap, fileName)
            ?: saveSchemaViaFileProvider(context, bitmap, fileName)
    } else {
        saveSchemaViaFileProvider(context, bitmap, fileName)
    }
}

private fun saveSchemaViaMediaStore(context: Context, bitmap: Bitmap, fileName: String): Uri? {
    return try {
        val resolver = context.contentResolver
        val collection = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
        val relativePath = "${Environment.DIRECTORY_PICTURES}/whatsapp_cards/schema/"

        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, relativePath)
            put(MediaStore.Images.Media.IS_PENDING, 1)
        }
        val uri = resolver.insert(collection, values) ?: return null
        resolver.openOutputStream(uri)?.use { bitmap.compress(Bitmap.CompressFormat.JPEG, 95, it) }
        values.clear()
        values.put(MediaStore.Images.Media.IS_PENDING, 0)
        resolver.update(uri, values, null, null)
        uri
    } catch (e: Exception) {
        Log.e(TAG, "Échec saveSchemaViaMediaStore", e)
        null
    }
}

private fun saveSchemaViaFileProvider(context: Context, bitmap: Bitmap, fileName: String): Uri? {
    return try {
        val imagesDir = File(context.cacheDir, "images").apply { mkdirs() }
        val file = File(imagesDir, fileName)
        FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.JPEG, 95, it) }
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    } catch (e: Exception) {
        Log.e(TAG, "Échec saveSchemaViaFileProvider", e)
        null
    }
}

fun getArabicDateSchema(timestamp: Long): String {
    val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
    val daysArab = arrayOf("الأحد", "الإثنين", "الثلاثاء", "الأربعاء", "الخميس", "الجمعة", "السبت")
    val monthsArab = arrayOf("جانفي", "فيفري", "مارس", "أفريل", "ماي", "جوان", "جويلية", "أوت", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر")
    val dayName = daysArab[cal.get(Calendar.DAY_OF_WEEK) - 1]
    val dayOfMonth = cal.get(Calendar.DAY_OF_MONTH)
    val monthName = monthsArab[cal.get(Calendar.MONTH)]
    return "$dayName $dayOfMonth $monthName"
}
