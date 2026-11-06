package p298g0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: g0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6161a {

    /* JADX INFO: renamed from: a */
    private final b f27709a;

    /* JADX INFO: renamed from: b */
    private int f27710b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    private int f27711c = 0;

    /* JADX INFO: renamed from: g0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends b {

        /* JADX INFO: renamed from: a */
        private final EditText f27712a;

        /* JADX INFO: renamed from: b */
        private final C6167g f27713b;

        a(EditText editText, boolean z8) {
            this.f27712a = editText;
            C6167g c6167g = new C6167g(editText, z8);
            this.f27713b = c6167g;
            editText.addTextChangedListener(c6167g);
            editText.setEditableFactory(C6162b.getInstance());
        }

        @Override // p298g0.C6161a.b
        /* JADX INFO: renamed from: a */
        KeyListener mo30764a(KeyListener keyListener) {
            if (keyListener instanceof C6165e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C6165e(keyListener);
        }

        @Override // p298g0.C6161a.b
        /* JADX INFO: renamed from: b */
        InputConnection mo30765b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C6163c ? inputConnection : new C6163c(this.f27712a, inputConnection, editorInfo);
        }

        @Override // p298g0.C6161a.b
        /* JADX INFO: renamed from: c */
        void mo30766c(boolean z8) {
            this.f27713b.m30796c(z8);
        }
    }

    /* JADX INFO: renamed from: g0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract KeyListener mo30764a(KeyListener keyListener);

        /* JADX INFO: renamed from: b */
        abstract InputConnection mo30765b(InputConnection inputConnection, EditorInfo editorInfo);

        /* JADX INFO: renamed from: c */
        abstract void mo30766c(boolean z8);
    }

    public C6161a(EditText editText, boolean z8) {
        AbstractC1770h.m8444h(editText, "editText cannot be null");
        this.f27709a = new a(editText, z8);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m30761a(KeyListener keyListener) {
        return this.f27709a.mo30764a(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public InputConnection m30762b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f27709a.mo30765b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m30763c(boolean z8) {
        this.f27709a.mo30766c(z8);
    }
}
