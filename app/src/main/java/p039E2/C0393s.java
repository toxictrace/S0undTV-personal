package p039E2;

import android.graphics.Paint;
import com.airbnb.lottie.C4414o;
import java.util.List;
import p030D2.C0308a;
import p030D2.C0309b;
import p030D2.C0311d;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7912t;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0393s implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1586a;

    /* JADX INFO: renamed from: b */
    private final C0309b f1587b;

    /* JADX INFO: renamed from: c */
    private final List f1588c;

    /* JADX INFO: renamed from: d */
    private final C0308a f1589d;

    /* JADX INFO: renamed from: e */
    private final C0311d f1590e;

    /* JADX INFO: renamed from: f */
    private final C0309b f1591f;

    /* JADX INFO: renamed from: g */
    private final b f1592g;

    /* JADX INFO: renamed from: h */
    private final c f1593h;

    /* JADX INFO: renamed from: i */
    private final float f1594i;

    /* JADX INFO: renamed from: j */
    private final boolean f1595j;

    /* JADX INFO: renamed from: E2.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f1596a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f1597b;

        static {
            int[] iArr = new int[c.values().length];
            f1597b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1597b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1597b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f1596a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1596a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1596a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: E2.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: f */
        public Paint.Cap m1770f() {
            int i8 = a.f1596a[ordinal()];
            if (i8 != 1) {
                return i8 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: E2.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: f */
        public Paint.Join m1772f() {
            int i8 = a.f1597b[ordinal()];
            if (i8 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i8 == 2) {
                return Paint.Join.MITER;
            }
            if (i8 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public C0393s(String str, C0309b c0309b, List list, C0308a c0308a, C0311d c0311d, C0309b c0309b2, b bVar, c cVar, float f9, boolean z8) {
        this.f1586a = str;
        this.f1587b = c0309b;
        this.f1588c = list;
        this.f1589d = c0308a;
        this.f1590e = c0311d;
        this.f1591f = c0309b2;
        this.f1592g = bVar;
        this.f1593h = cVar;
        this.f1594i = f9;
        this.f1595j = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7912t(c4414o, abstractC0474b, this);
    }

    /* JADX INFO: renamed from: b */
    public b m1759b() {
        return this.f1592g;
    }

    /* JADX INFO: renamed from: c */
    public C0308a m1760c() {
        return this.f1589d;
    }

    /* JADX INFO: renamed from: d */
    public C0309b m1761d() {
        return this.f1587b;
    }

    /* JADX INFO: renamed from: e */
    public c m1762e() {
        return this.f1593h;
    }

    /* JADX INFO: renamed from: f */
    public List m1763f() {
        return this.f1588c;
    }

    /* JADX INFO: renamed from: g */
    public float m1764g() {
        return this.f1594i;
    }

    /* JADX INFO: renamed from: h */
    public String m1765h() {
        return this.f1586a;
    }

    /* JADX INFO: renamed from: i */
    public C0311d m1766i() {
        return this.f1590e;
    }

    /* JADX INFO: renamed from: j */
    public C0309b m1767j() {
        return this.f1591f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m1768k() {
        return this.f1595j;
    }
}
