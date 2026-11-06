package p298g0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.C3561f;

/* JADX INFO: renamed from: g0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6165e implements KeyListener {

    /* JADX INFO: renamed from: a */
    private final KeyListener f27723a;

    /* JADX INFO: renamed from: b */
    private final a f27724b;

    /* JADX INFO: renamed from: g0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m30773a(Editable editable, int i8, KeyEvent keyEvent) {
            return C3561f.m16857g(editable, i8, keyEvent);
        }
    }

    C6165e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i8) {
        this.f27723a.clearMetaKeyState(view, editable, i8);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f27723a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i8, KeyEvent keyEvent) {
        return this.f27724b.m30773a(editable, i8, keyEvent) || this.f27723a.onKeyDown(view, editable, i8, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f27723a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i8, KeyEvent keyEvent) {
        return this.f27723a.onKeyUp(view, editable, i8, keyEvent);
    }

    C6165e(KeyListener keyListener, a aVar) {
        this.f27723a = keyListener;
        this.f27724b = aVar;
    }
}
