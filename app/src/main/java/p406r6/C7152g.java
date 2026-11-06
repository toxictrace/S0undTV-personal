package p406r6;

import p388p6.C6921j;
import p388p6.EnumC6917f;
import p388p6.EnumC6919h;

/* JADX INFO: renamed from: r6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7152g {

    /* JADX INFO: renamed from: a */
    private EnumC6919h f31170a;

    /* JADX INFO: renamed from: b */
    private EnumC6917f f31171b;

    /* JADX INFO: renamed from: c */
    private C6921j f31172c;

    /* JADX INFO: renamed from: d */
    private int f31173d = -1;

    /* JADX INFO: renamed from: e */
    private C7147b f31174e;

    /* JADX INFO: renamed from: b */
    public static boolean m33770b(int i8) {
        return i8 >= 0 && i8 < 8;
    }

    /* JADX INFO: renamed from: a */
    public C7147b m33771a() {
        return this.f31174e;
    }

    /* JADX INFO: renamed from: c */
    public void m33772c(EnumC6917f enumC6917f) {
        this.f31171b = enumC6917f;
    }

    /* JADX INFO: renamed from: d */
    public void m33773d(int i8) {
        this.f31173d = i8;
    }

    /* JADX INFO: renamed from: e */
    public void m33774e(C7147b c7147b) {
        this.f31174e = c7147b;
    }

    /* JADX INFO: renamed from: f */
    public void m33775f(EnumC6919h enumC6919h) {
        this.f31170a = enumC6919h;
    }

    /* JADX INFO: renamed from: g */
    public void m33776g(C6921j c6921j) {
        this.f31172c = c6921j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f31170a);
        sb.append("\n ecLevel: ");
        sb.append(this.f31171b);
        sb.append("\n version: ");
        sb.append(this.f31172c);
        sb.append("\n maskPattern: ");
        sb.append(this.f31173d);
        if (this.f31174e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f31174e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
