package p039E2;

import com.airbnb.lottie.C4414o;
import p048F2.AbstractC0474b;
import p084J2.AbstractC1268g;
import p447w2.C7698i;
import p447w2.EnumC7710u;
import p465y2.C7904l;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0384j implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1534a;

    /* JADX INFO: renamed from: b */
    private final a f1535b;

    /* JADX INFO: renamed from: c */
    private final boolean f1536c;

    /* JADX INFO: renamed from: E2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: f */
        public static a m1716f(int i8) {
            if (i8 == 1) {
                return MERGE;
            }
            if (i8 == 2) {
                return ADD;
            }
            if (i8 == 3) {
                return SUBTRACT;
            }
            if (i8 != 4) {
                return i8 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public C0384j(String str, a aVar, boolean z8) {
        this.f1534a = str;
        this.f1535b = aVar;
        this.f1536c = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        if (c4414o.m23118f0(EnumC7710u.MergePathsApi19)) {
            return new C7904l(this);
        }
        AbstractC1268g.m5461c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m1712b() {
        return this.f1535b;
    }

    /* JADX INFO: renamed from: c */
    public String m1713c() {
        return this.f1534a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m1714d() {
        return this.f1536c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f1535b + '}';
    }
}
