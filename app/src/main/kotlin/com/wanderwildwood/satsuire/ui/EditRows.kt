package com.wanderwildwood.satsuire.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.mudita.mmd.components.text.TextMMD
import com.wanderwildwood.satsuire.R
import com.wanderwildwood.satsuire.barcode.Fit
import com.wanderwildwood.satsuire.barcode.Modules
import com.wanderwildwood.satsuire.barcode.bitmap
import com.wanderwildwood.satsuire.data.Draft
import com.wanderwildwood.satsuire.data.Validity
import java.nio.charset.StandardCharsets
import protect.card_locker.CatimaBarcode

/**
 * A row of the edit page that opens something: what it is, what is set under it, and a chevron.
 * With [small] the name is the quiet line and the value the large one, as a field reads; without,
 * the name leads and what is set sits quietly under it.
 */
@Composable
fun OpenRow(title: String, value: String?, small: Boolean = false, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            TextMMD(text = title, style = if (small) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium)
            if (value != null) {
                TextMMD(
                    text = value,
                    style = if (small) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        TextMMD(
            text = "›",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 12.dp, end = 4.dp).clearAndSetSemantics {},
        )
    }
}

/** What is set behind the "Dates, groups, note" row, on one line; null when nothing is. */
@Composable
fun detailsSummary(draft: Draft): String? {
    val from = draft.validFrom?.let { dayText(Validity.day(it)) }
    val until = draft.expiry?.let { dayText(Validity.day(it)) }
    val dates = when {
        from != null && until != null -> stringResource(R.string.validity_from_until, from, until)
        from != null -> stringResource(R.string.validity_from, from)
        until != null -> stringResource(R.string.validity_until, until)
        else -> null
    }
    val value = draft.barcodeValue?.takeIf { it.isNotEmpty() }?.let { stringResource(R.string.edit_details_value, it) }
    return listOfNotNull(
        value,
        dates,
        draft.groups?.takeIf { it.isNotEmpty() }?.joinToString(", "),
        draft.note.trim().replace('\n', ' ').takeIf { it.isNotEmpty() },
    ).joinToString(" • ").takeIf { it.isNotEmpty() }
}

private val PREVIEW_WIDTH = 220.dp
private val PREVIEW_HEIGHT = 72.dp
private val PREVIEW_RIM = 6.dp

/**
 * A small picture of the barcode as typed so far, in a rimmed box. Nothing at all where there
 * is no barcode, the number cannot yet be drawn as that kind, or it is too long for the box.
 */
@Composable
fun BarcodePreview(draft: Draft) {
    val name = draft.format ?: return
    val content = draft.barcodeValue?.takeIf { it.isNotEmpty() } ?: draft.number
    if (content.isEmpty()) return
    val (w, h) = with(LocalDensity.current) {
        (PREVIEW_WIDTH - PREVIEW_RIM * 2).roundToPx() to (PREVIEW_HEIGHT - PREVIEW_RIM * 2).roundToPx()
    }
    val drawn = remember(content, name, w, h) {
        runCatching {
            val modules = Modules.encodeFor(content, BarcodeFormat.valueOf(name), StandardCharsets.ISO_8859_1, w, h)
            Fit.of(modules, w, h)?.let { fit -> Triple(modules.format, fit, bitmap(modules, fit).asImageBitmap()) }
        }.getOrNull()
    } ?: return
    val (format, fit, image) = drawn
    val label = stringResource(R.string.cd_barcode, CatimaBarcode.fromBarcode(format).prettyName())
    Box(Modifier.fillMaxWidth().padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
        Box(
            Modifier
                .width(PREVIEW_WIDTH)
                .height(PREVIEW_HEIGHT)
                .border(BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface), RoundedCornerShape(6.dp))
                .padding(PREVIEW_RIM),
        ) {
            Canvas(Modifier.fillMaxSize().semantics { contentDescription = label }.keepColors()) {
                drawImage(
                    image = image,
                    srcOffset = IntOffset.Zero,
                    srcSize = IntSize(fit.width, fit.height),
                    dstOffset = IntOffset((size.width.toInt() - fit.width) / 2, (size.height.toInt() - fit.height) / 2),
                    dstSize = IntSize(fit.width, fit.height),
                    filterQuality = FilterQuality.None,
                )
            }
        }
    }
}
