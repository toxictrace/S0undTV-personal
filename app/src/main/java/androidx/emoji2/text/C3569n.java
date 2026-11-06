package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import p099L.AbstractC1512t;
import p126O.AbstractC1770h;
import p288f0.C6051b;

/* JADX INFO: renamed from: androidx.emoji2.text.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3569n {

    /* JADX INFO: renamed from: a */
    private final C6051b f15519a;

    /* JADX INFO: renamed from: b */
    private final char[] f15520b;

    /* JADX INFO: renamed from: c */
    private final a f15521c = new a(1024);

    /* JADX INFO: renamed from: d */
    private final Typeface f15522d;

    /* JADX INFO: renamed from: androidx.emoji2.text.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        private final SparseArray f15523a;

        /* JADX INFO: renamed from: b */
        private C3571p f15524b;

        private a() {
            this(1);
        }

        /* JADX INFO: renamed from: a */
        a m16935a(int i8) {
            SparseArray sparseArray = this.f15523a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i8);
        }

        /* JADX INFO: renamed from: b */
        final C3571p m16936b() {
            return this.f15524b;
        }

        /* JADX INFO: renamed from: c */
        void m16937c(C3571p c3571p, int i8, int i9) {
            a aVarM16935a = m16935a(c3571p.m16952b(i8));
            if (aVarM16935a == null) {
                aVarM16935a = new a();
                this.f15523a.put(c3571p.m16952b(i8), aVarM16935a);
            }
            if (i9 > i8) {
                aVarM16935a.m16937c(c3571p, i8 + 1, i9);
            } else {
                aVarM16935a.f15524b = c3571p;
            }
        }

        a(int i8) {
            this.f15523a = new SparseArray(i8);
        }
    }

    private C3569n(Typeface typeface, C6051b c6051b) {
        this.f15522d = typeface;
        this.f15519a = c6051b;
        this.f15520b = new char[c6051b.m30534k() * 2];
        m16927a(c6051b);
    }

    /* JADX INFO: renamed from: a */
    private void m16927a(C6051b c6051b) {
        int iM30534k = c6051b.m30534k();
        for (int i8 = 0; i8 < iM30534k; i8++) {
            C3571p c3571p = new C3571p(this, i8);
            Character.toChars(c3571p.m16956f(), this.f15520b, i8 * 2);
            m16934h(c3571p);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C3569n m16928b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            AbstractC1512t.m6998a("EmojiCompat.MetadataRepo.create");
            return new C3569n(typeface, AbstractC3568m.m16920b(byteBuffer));
        } finally {
            AbstractC1512t.m6999b();
        }
    }

    /* JADX INFO: renamed from: c */
    public char[] m16929c() {
        return this.f15520b;
    }

    /* JADX INFO: renamed from: d */
    public C6051b m16930d() {
        return this.f15519a;
    }

    /* JADX INFO: renamed from: e */
    int m16931e() {
        return this.f15519a.m30535l();
    }

    /* JADX INFO: renamed from: f */
    a m16932f() {
        return this.f15521c;
    }

    /* JADX INFO: renamed from: g */
    Typeface m16933g() {
        return this.f15522d;
    }

    /* JADX INFO: renamed from: h */
    void m16934h(C3571p c3571p) {
        AbstractC1770h.m8444h(c3571p, "emoji metadata cannot be null");
        AbstractC1770h.m8438b(c3571p.m16953c() > 0, "invalid metadata codepoint length");
        this.f15521c.m16937c(c3571p, 0, c3571p.m16953c() - 1);
    }
}
