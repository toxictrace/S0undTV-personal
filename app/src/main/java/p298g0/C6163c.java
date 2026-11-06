package p298g0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.C3561f;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6163c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    private final TextView f27717a;

    /* JADX INFO: renamed from: b */
    private final a f27718b;

    /* JADX INFO: renamed from: g0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m30768a(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z8) {
            return C3561f.m16856f(inputConnection, editable, i8, i9, z8);
        }

        /* JADX INFO: renamed from: b */
        public void m30769b(EditorInfo editorInfo) {
            if (C3561f.m16859i()) {
                C3561f.m16855c().m16874v(editorInfo);
            }
        }
    }

    C6163c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    /* JADX INFO: renamed from: a */
    private Editable m30767a() {
        return this.f27717a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i8, int i9) {
        return this.f27718b.m30768a(this, m30767a(), i8, i9, false) || super.deleteSurroundingText(i8, i9);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        return this.f27718b.m30768a(this, m30767a(), i8, i9, true) || super.deleteSurroundingTextInCodePoints(i8, i9);
    }

    C6163c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f27717a = textView;
        this.f27718b = aVar;
        aVar.m30769b(editorInfo);
    }
}
