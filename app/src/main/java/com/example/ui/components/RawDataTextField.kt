package com.example.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * A shared, robust composable for entering or displaying raw structured data
 * (JSON, CSV, code snippets, logs).
 *
 * It strictly forces:
 * 1. LTR layout direction via [LocalLayoutDirection] so selection handles, cursor,
 *    magnifiers, paste popups, and clipboard suggestions are positioned correctly.
 * 2. LTR text direction and Monospace font in [TextStyle] so BiDi rendering issues
 *    (such as vertical stacking or garbled characters with mixed Persian/English JSON)
 *    are completely prevented.
 * 3. Enforced LTR on the placeholder text as well.
 */
@Composable
fun RawDataTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholderText: String? = null,
    placeholder: (@Composable () -> Unit)? = null,
    label: (@Composable () -> Unit)? = null,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    isError: Boolean = false,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    singleLine: Boolean = false,
    shape: Shape = RoundedCornerShape(10.dp),
    testTag: String = "raw_data_text_field",
    colors: TextFieldColors = OutlinedTextFieldDefaults.colors()
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        val monospaceLtrStyle = MaterialTheme.typography.bodySmall.copy(
            fontFamily = FontFamily.Monospace,
            textDirection = TextDirection.Ltr,
            textAlign = TextAlign.Left,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )

        val finalPlaceholder: (@Composable () -> Unit)? = when {
            placeholder != null -> {
                {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Box {
                            placeholder()
                        }
                    }
                }
            }
            !placeholderText.isNullOrEmpty() -> {
                {
                    Text(
                        text = placeholderText,
                        style = TextStyle(
                            fontFamily = FontFamily.Monospace,
                            textDirection = TextDirection.Ltr,
                            textAlign = TextAlign.Left,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                    )
                }
            }
            else -> null
        }

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier
                .fillMaxWidth()
                .testTag(testTag),
            readOnly = readOnly,
            enabled = enabled,
            isError = isError,
            minLines = minLines,
            maxLines = maxLines,
            singleLine = singleLine,
            shape = shape,
            textStyle = monospaceLtrStyle,
            label = label,
            placeholder = finalPlaceholder,
            colors = colors
        )
    }
}
