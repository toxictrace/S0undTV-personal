package p463y0;

import android.text.TextUtils;
import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7857O {

    /* JADX INFO: renamed from: f */
    private static final String f34538f = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: g */
    private static final String f34539g = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final int f34540a;

    /* JADX INFO: renamed from: b */
    public final String f34541b;

    /* JADX INFO: renamed from: c */
    public final int f34542c;

    /* JADX INFO: renamed from: d */
    private final C7889x[] f34543d;

    /* JADX INFO: renamed from: e */
    private int f34544e;

    public C7857O(C7889x... c7889xArr) {
        this("", c7889xArr);
    }

    /* JADX INFO: renamed from: c */
    private static void m36875c(String str, String str2, String str3, int i8) {
        AbstractC0172u.m609d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i8 + ")"));
    }

    /* JADX INFO: renamed from: d */
    private static String m36876d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    private static int m36877e(int i8) {
        return i8 | 16384;
    }

    /* JADX INFO: renamed from: f */
    private void m36878f() {
        String strM36876d = m36876d(this.f34543d[0].f34880d);
        int iM36877e = m36877e(this.f34543d[0].f34882f);
        int i8 = 1;
        while (true) {
            C7889x[] c7889xArr = this.f34543d;
            if (i8 >= c7889xArr.length) {
                return;
            }
            if (!strM36876d.equals(m36876d(c7889xArr[i8].f34880d))) {
                C7889x[] c7889xArr2 = this.f34543d;
                m36875c("languages", c7889xArr2[0].f34880d, c7889xArr2[i8].f34880d, i8);
                return;
            } else {
                if (iM36877e != m36877e(this.f34543d[i8].f34882f)) {
                    m36875c("role flags", Integer.toBinaryString(this.f34543d[0].f34882f), Integer.toBinaryString(this.f34543d[i8].f34882f), i8);
                    return;
                }
                i8++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C7889x m36879a(int i8) {
        return this.f34543d[i8];
    }

    /* JADX INFO: renamed from: b */
    public int m36880b(C7889x c7889x) {
        int i8 = 0;
        while (true) {
            C7889x[] c7889xArr = this.f34543d;
            if (i8 >= c7889xArr.length) {
                return -1;
            }
            if (c7889x == c7889xArr[i8]) {
                return i8;
            }
            i8++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7857O.class == obj.getClass()) {
            C7857O c7857o = (C7857O) obj;
            if (this.f34541b.equals(c7857o.f34541b) && Arrays.equals(this.f34543d, c7857o.f34543d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f34544e == 0) {
            this.f34544e = ((527 + this.f34541b.hashCode()) * 31) + Arrays.hashCode(this.f34543d);
        }
        return this.f34544e;
    }

    public String toString() {
        return this.f34541b + ": " + Arrays.toString(this.f34543d);
    }

    public C7857O(String str, C7889x... c7889xArr) {
        AbstractC1315o.m5650d(c7889xArr.length > 0);
        this.f34541b = str;
        this.f34543d = c7889xArr;
        this.f34540a = c7889xArr.length;
        String str2 = c7889xArr[0].f34893q;
        this.f34542c = TextUtils.isEmpty(str2) ? AbstractC7848F.m36759k(c7889xArr[0].f34892p) : AbstractC7848F.m36759k(str2);
        m36878f();
    }
}
