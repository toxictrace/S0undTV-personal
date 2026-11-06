package p181U0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: U0.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2525t {

    /* JADX INFO: renamed from: h */
    private static final Comparator f10777h = new Comparator() { // from class: U0.r
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C2525t.m12039b((C2525t.b) obj, (C2525t.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Comparator f10778i = new Comparator() { // from class: U0.s
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((C2525t.b) obj).f10788c, ((C2525t.b) obj2).f10788c);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f10779a;

    /* JADX INFO: renamed from: e */
    private int f10783e;

    /* JADX INFO: renamed from: f */
    private int f10784f;

    /* JADX INFO: renamed from: g */
    private int f10785g;

    /* JADX INFO: renamed from: c */
    private final b[] f10781c = new b[5];

    /* JADX INFO: renamed from: b */
    private final ArrayList f10780b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private int f10782d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        public int f10786a;

        /* JADX INFO: renamed from: b */
        public int f10787b;

        /* JADX INFO: renamed from: c */
        public float f10788c;

        private b() {
        }
    }

    public C2525t(int i8) {
        this.f10779a = i8;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m12039b(b bVar, b bVar2) {
        return bVar.f10786a - bVar2.f10786a;
    }

    /* JADX INFO: renamed from: d */
    private void m12040d() {
        if (this.f10782d != 1) {
            Collections.sort(this.f10780b, f10777h);
            this.f10782d = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m12041e() {
        if (this.f10782d != 0) {
            Collections.sort(this.f10780b, f10778i);
            this.f10782d = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12042c(int i8, float f9) {
        b bVar;
        m12040d();
        int i9 = this.f10785g;
        if (i9 > 0) {
            b[] bVarArr = this.f10781c;
            int i10 = i9 - 1;
            this.f10785g = i10;
            bVar = bVarArr[i10];
        } else {
            bVar = new b();
        }
        int i11 = this.f10783e;
        this.f10783e = i11 + 1;
        bVar.f10786a = i11;
        bVar.f10787b = i8;
        bVar.f10788c = f9;
        this.f10780b.add(bVar);
        this.f10784f += i8;
        while (true) {
            int i12 = this.f10784f;
            int i13 = this.f10779a;
            if (i12 <= i13) {
                return;
            }
            int i14 = i12 - i13;
            b bVar2 = (b) this.f10780b.get(0);
            int i15 = bVar2.f10787b;
            if (i15 <= i14) {
                this.f10784f -= i15;
                this.f10780b.remove(0);
                int i16 = this.f10785g;
                if (i16 < 5) {
                    b[] bVarArr2 = this.f10781c;
                    this.f10785g = i16 + 1;
                    bVarArr2[i16] = bVar2;
                }
            } else {
                bVar2.f10787b = i15 - i14;
                this.f10784f -= i14;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public float m12043f(float f9) {
        m12041e();
        float f10 = f9 * this.f10784f;
        int i8 = 0;
        for (int i9 = 0; i9 < this.f10780b.size(); i9++) {
            b bVar = (b) this.f10780b.get(i9);
            i8 += bVar.f10787b;
            if (i8 >= f10) {
                return bVar.f10788c;
            }
        }
        if (this.f10780b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f10780b;
        return ((b) arrayList.get(arrayList.size() - 1)).f10788c;
    }

    /* JADX INFO: renamed from: g */
    public void m12044g() {
        this.f10780b.clear();
        this.f10782d = -1;
        this.f10783e = 0;
        this.f10784f = 0;
    }
}
