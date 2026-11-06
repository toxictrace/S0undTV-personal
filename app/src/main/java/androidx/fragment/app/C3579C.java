package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: renamed from: androidx.fragment.app.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3579C extends Writer {

    /* JADX INFO: renamed from: n */
    private final String f15549n;

    /* JADX INFO: renamed from: o */
    private StringBuilder f15550o = new StringBuilder(128);

    C3579C(String str) {
        this.f15549n = str;
    }

    /* JADX INFO: renamed from: a */
    private void m17002a() {
        if (this.f15550o.length() > 0) {
            Log.d(this.f15549n, this.f15550o.toString());
            StringBuilder sb = this.f15550o;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m17002a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m17002a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            char c9 = cArr[i8 + i10];
            if (c9 == '\n') {
                m17002a();
            } else {
                this.f15550o.append(c9);
            }
        }
    }
}
