package p300g2;

import android.content.ContentValues;
import android.os.Build;

/* JADX INFO: renamed from: g2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6177f extends AbstractC6172a {

    /* JADX INFO: renamed from: d */
    public static final String[] f27762d = m30859a();

    /* JADX INFO: renamed from: g2.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6172a.a {
        /* JADX INFO: renamed from: g */
        public C6177f m30860g() {
            return new C6177f(this);
        }

        /* JADX INFO: renamed from: h */
        public a m30861h(long j8) {
            this.f27758a.put("channel_id", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m30862i(int i8) {
            this.f27758a.put("weight", Integer.valueOf(i8));
            return this;
        }
    }

    C6177f(a aVar) {
        super(aVar);
    }

    /* JADX INFO: renamed from: a */
    private static String[] m30859a() {
        return (String[]) AbstractC6176e.m30858a(AbstractC6172a.f27754c, new String[]{"channel_id", "weight"});
    }

    @Override // p300g2.AbstractC6173b
    /* JADX INFO: renamed from: b */
    public ContentValues mo30812b() {
        return mo30807c(false);
    }

    @Override // p300g2.AbstractC6172a
    /* JADX INFO: renamed from: c */
    public ContentValues mo30807c(boolean z8) {
        ContentValues contentValuesMo30807c = super.mo30807c(z8);
        if (Build.VERSION.SDK_INT < 26) {
            contentValuesMo30807c.remove("channel_id");
            contentValuesMo30807c.remove("weight");
        }
        return contentValuesMo30807c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6177f) {
            return this.f27757a.equals(((C6177f) obj).f27757a);
        }
        return false;
    }

    public String toString() {
        return "PreviewProgram{" + this.f27757a.toString() + "}";
    }
}
