package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import p135P.C1891d;
import p135P.InterfaceC1847I;

/* JADX INFO: renamed from: androidx.core.widget.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3487h implements InterfaceC1847I {
    /* JADX INFO: renamed from: b */
    private static CharSequence m16007b(Context context, ClipData.Item item, int i8) {
        if ((i8 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    /* JADX INFO: renamed from: c */
    private static void m16008c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // p135P.InterfaceC1847I
    /* JADX INFO: renamed from: a */
    public C1891d mo8896a(View view, C1891d c1891d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c1891d);
        }
        if (c1891d.m9106d() == 2) {
            return c1891d;
        }
        ClipData clipDataM9104b = c1891d.m9104b();
        int iM9105c = c1891d.m9105c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z8 = false;
        for (int i8 = 0; i8 < clipDataM9104b.getItemCount(); i8++) {
            CharSequence charSequenceM16007b = m16007b(context, clipDataM9104b.getItemAt(i8), iM9105c);
            if (charSequenceM16007b != null) {
                if (z8) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM16007b);
                } else {
                    m16008c(editable, charSequenceM16007b);
                    z8 = true;
                }
            }
        }
        return null;
    }
}
