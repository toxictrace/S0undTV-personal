package p419t1;

import p226Z0.InterfaceC3006V;

/* JADX INFO: renamed from: t1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7310i implements InterfaceC3006V {

    /* JADX INFO: renamed from: b */
    public static final C7310i f31669b = new C7310i(true);

    /* JADX INFO: renamed from: c */
    public static final C7310i f31670c = new C7310i(false);

    /* JADX INFO: renamed from: a */
    public final boolean f31671a;

    private C7310i(boolean z8) {
        this.f31671a = z8;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("IncorrectFragmentation{expected=");
        sb.append(!this.f31671a);
        sb.append("}");
        return sb.toString();
    }
}
