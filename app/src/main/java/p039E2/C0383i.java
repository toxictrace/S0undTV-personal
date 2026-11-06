package p039E2;

import p030D2.C0311d;
import p030D2.C0315h;

/* JADX INFO: renamed from: E2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0383i {

    /* JADX INFO: renamed from: a */
    private final a f1525a;

    /* JADX INFO: renamed from: b */
    private final C0315h f1526b;

    /* JADX INFO: renamed from: c */
    private final C0311d f1527c;

    /* JADX INFO: renamed from: d */
    private final boolean f1528d;

    /* JADX INFO: renamed from: E2.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public C0383i(a aVar, C0315h c0315h, C0311d c0311d, boolean z8) {
        this.f1525a = aVar;
        this.f1526b = c0315h;
        this.f1527c = c0311d;
        this.f1528d = z8;
    }

    /* JADX INFO: renamed from: a */
    public a m1707a() {
        return this.f1525a;
    }

    /* JADX INFO: renamed from: b */
    public C0315h m1708b() {
        return this.f1526b;
    }

    /* JADX INFO: renamed from: c */
    public C0311d m1709c() {
        return this.f1527c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m1710d() {
        return this.f1528d;
    }
}
