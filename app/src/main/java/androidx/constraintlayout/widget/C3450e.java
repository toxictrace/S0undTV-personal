package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.joda.time.DateTimeConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p435v.C7482a;
import p471z.AbstractC7945a;
import p471z.AbstractC7946b;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3450e {

    /* JADX INFO: renamed from: g */
    private static final int[] f14393g = {0, 4, 8};

    /* JADX INFO: renamed from: h */
    private static SparseIntArray f14394h = new SparseIntArray();

    /* JADX INFO: renamed from: i */
    private static SparseIntArray f14395i = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public String f14396a = "";

    /* JADX INFO: renamed from: b */
    private String[] f14397b = new String[0];

    /* JADX INFO: renamed from: c */
    public int f14398c = 0;

    /* JADX INFO: renamed from: d */
    private HashMap f14399d = new HashMap();

    /* JADX INFO: renamed from: e */
    private boolean f14400e = true;

    /* JADX INFO: renamed from: f */
    private HashMap f14401f = new HashMap();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f14402a;

        /* JADX INFO: renamed from: b */
        String f14403b;

        /* JADX INFO: renamed from: c */
        public final d f14404c = new d();

        /* JADX INFO: renamed from: d */
        public final c f14405d = new c();

        /* JADX INFO: renamed from: e */
        public final b f14406e = new b();

        /* JADX INFO: renamed from: f */
        public final e f14407f = new e();

        /* JADX INFO: renamed from: g */
        public HashMap f14408g = new HashMap();

        /* JADX INFO: renamed from: h */
        C8086a f14409h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class C8086a {

            /* JADX INFO: renamed from: a */
            int[] f14410a = new int[10];

            /* JADX INFO: renamed from: b */
            int[] f14411b = new int[10];

            /* JADX INFO: renamed from: c */
            int f14412c = 0;

            /* JADX INFO: renamed from: d */
            int[] f14413d = new int[10];

            /* JADX INFO: renamed from: e */
            float[] f14414e = new float[10];

            /* JADX INFO: renamed from: f */
            int f14415f = 0;

            /* JADX INFO: renamed from: g */
            int[] f14416g = new int[5];

            /* JADX INFO: renamed from: h */
            String[] f14417h = new String[5];

            /* JADX INFO: renamed from: i */
            int f14418i = 0;

            /* JADX INFO: renamed from: j */
            int[] f14419j = new int[4];

            /* JADX INFO: renamed from: k */
            boolean[] f14420k = new boolean[4];

            /* JADX INFO: renamed from: l */
            int f14421l = 0;

            C8086a() {
            }

            /* JADX INFO: renamed from: a */
            void m15703a(int i8, float f9) {
                int i9 = this.f14415f;
                int[] iArr = this.f14413d;
                if (i9 >= iArr.length) {
                    this.f14413d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f14414e;
                    this.f14414e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f14413d;
                int i10 = this.f14415f;
                iArr2[i10] = i8;
                float[] fArr2 = this.f14414e;
                this.f14415f = i10 + 1;
                fArr2[i10] = f9;
            }

            /* JADX INFO: renamed from: b */
            void m15704b(int i8, int i9) {
                int i10 = this.f14412c;
                int[] iArr = this.f14410a;
                if (i10 >= iArr.length) {
                    this.f14410a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f14411b;
                    this.f14411b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f14410a;
                int i11 = this.f14412c;
                iArr3[i11] = i8;
                int[] iArr4 = this.f14411b;
                this.f14412c = i11 + 1;
                iArr4[i11] = i9;
            }

            /* JADX INFO: renamed from: c */
            void m15705c(int i8, String str) {
                int i9 = this.f14418i;
                int[] iArr = this.f14416g;
                if (i9 >= iArr.length) {
                    this.f14416g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f14417h;
                    this.f14417h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f14416g;
                int i10 = this.f14418i;
                iArr2[i10] = i8;
                String[] strArr2 = this.f14417h;
                this.f14418i = i10 + 1;
                strArr2[i10] = str;
            }

            /* JADX INFO: renamed from: d */
            void m15706d(int i8, boolean z8) {
                int i9 = this.f14421l;
                int[] iArr = this.f14419j;
                if (i9 >= iArr.length) {
                    this.f14419j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f14420k;
                    this.f14420k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f14419j;
                int i10 = this.f14421l;
                iArr2[i10] = i8;
                boolean[] zArr2 = this.f14420k;
                this.f14421l = i10 + 1;
                zArr2[i10] = z8;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m15700d(int i8, ConstraintLayout.C3444b c3444b) {
            this.f14402a = i8;
            b bVar = this.f14406e;
            bVar.f14467j = c3444b.f14298e;
            bVar.f14469k = c3444b.f14300f;
            bVar.f14471l = c3444b.f14302g;
            bVar.f14473m = c3444b.f14304h;
            bVar.f14475n = c3444b.f14306i;
            bVar.f14477o = c3444b.f14308j;
            bVar.f14479p = c3444b.f14310k;
            bVar.f14481q = c3444b.f14312l;
            bVar.f14483r = c3444b.f14314m;
            bVar.f14484s = c3444b.f14316n;
            bVar.f14485t = c3444b.f14318o;
            bVar.f14486u = c3444b.f14326s;
            bVar.f14487v = c3444b.f14328t;
            bVar.f14488w = c3444b.f14330u;
            bVar.f14489x = c3444b.f14332v;
            bVar.f14490y = c3444b.f14270G;
            bVar.f14491z = c3444b.f14271H;
            bVar.f14423A = c3444b.f14272I;
            bVar.f14424B = c3444b.f14320p;
            bVar.f14425C = c3444b.f14322q;
            bVar.f14426D = c3444b.f14324r;
            bVar.f14427E = c3444b.f14287X;
            bVar.f14428F = c3444b.f14288Y;
            bVar.f14429G = c3444b.f14289Z;
            bVar.f14463h = c3444b.f14294c;
            bVar.f14459f = c3444b.f14290a;
            bVar.f14461g = c3444b.f14292b;
            bVar.f14455d = ((ViewGroup.MarginLayoutParams) c3444b).width;
            bVar.f14457e = ((ViewGroup.MarginLayoutParams) c3444b).height;
            bVar.f14430H = ((ViewGroup.MarginLayoutParams) c3444b).leftMargin;
            bVar.f14431I = ((ViewGroup.MarginLayoutParams) c3444b).rightMargin;
            bVar.f14432J = ((ViewGroup.MarginLayoutParams) c3444b).topMargin;
            bVar.f14433K = ((ViewGroup.MarginLayoutParams) c3444b).bottomMargin;
            bVar.f14436N = c3444b.f14267D;
            bVar.f14444V = c3444b.f14276M;
            bVar.f14445W = c3444b.f14275L;
            bVar.f14447Y = c3444b.f14278O;
            bVar.f14446X = c3444b.f14277N;
            bVar.f14476n0 = c3444b.f14291a0;
            bVar.f14478o0 = c3444b.f14293b0;
            bVar.f14448Z = c3444b.f14279P;
            bVar.f14450a0 = c3444b.f14280Q;
            bVar.f14452b0 = c3444b.f14283T;
            bVar.f14454c0 = c3444b.f14284U;
            bVar.f14456d0 = c3444b.f14281R;
            bVar.f14458e0 = c3444b.f14282S;
            bVar.f14460f0 = c3444b.f14285V;
            bVar.f14462g0 = c3444b.f14286W;
            bVar.f14474m0 = c3444b.f14295c0;
            bVar.f14438P = c3444b.f14336x;
            bVar.f14440R = c3444b.f14338z;
            bVar.f14437O = c3444b.f14334w;
            bVar.f14439Q = c3444b.f14337y;
            bVar.f14442T = c3444b.f14264A;
            bVar.f14441S = c3444b.f14265B;
            bVar.f14443U = c3444b.f14266C;
            bVar.f14482q0 = c3444b.f14297d0;
            bVar.f14434L = c3444b.getMarginEnd();
            this.f14406e.f14435M = c3444b.getMarginStart();
        }

        /* JADX INFO: renamed from: b */
        public void m15701b(ConstraintLayout.C3444b c3444b) {
            b bVar = this.f14406e;
            c3444b.f14298e = bVar.f14467j;
            c3444b.f14300f = bVar.f14469k;
            c3444b.f14302g = bVar.f14471l;
            c3444b.f14304h = bVar.f14473m;
            c3444b.f14306i = bVar.f14475n;
            c3444b.f14308j = bVar.f14477o;
            c3444b.f14310k = bVar.f14479p;
            c3444b.f14312l = bVar.f14481q;
            c3444b.f14314m = bVar.f14483r;
            c3444b.f14316n = bVar.f14484s;
            c3444b.f14318o = bVar.f14485t;
            c3444b.f14326s = bVar.f14486u;
            c3444b.f14328t = bVar.f14487v;
            c3444b.f14330u = bVar.f14488w;
            c3444b.f14332v = bVar.f14489x;
            ((ViewGroup.MarginLayoutParams) c3444b).leftMargin = bVar.f14430H;
            ((ViewGroup.MarginLayoutParams) c3444b).rightMargin = bVar.f14431I;
            ((ViewGroup.MarginLayoutParams) c3444b).topMargin = bVar.f14432J;
            ((ViewGroup.MarginLayoutParams) c3444b).bottomMargin = bVar.f14433K;
            c3444b.f14264A = bVar.f14442T;
            c3444b.f14265B = bVar.f14441S;
            c3444b.f14336x = bVar.f14438P;
            c3444b.f14338z = bVar.f14440R;
            c3444b.f14270G = bVar.f14490y;
            c3444b.f14271H = bVar.f14491z;
            c3444b.f14320p = bVar.f14424B;
            c3444b.f14322q = bVar.f14425C;
            c3444b.f14324r = bVar.f14426D;
            c3444b.f14272I = bVar.f14423A;
            c3444b.f14287X = bVar.f14427E;
            c3444b.f14288Y = bVar.f14428F;
            c3444b.f14276M = bVar.f14444V;
            c3444b.f14275L = bVar.f14445W;
            c3444b.f14278O = bVar.f14447Y;
            c3444b.f14277N = bVar.f14446X;
            c3444b.f14291a0 = bVar.f14476n0;
            c3444b.f14293b0 = bVar.f14478o0;
            c3444b.f14279P = bVar.f14448Z;
            c3444b.f14280Q = bVar.f14450a0;
            c3444b.f14283T = bVar.f14452b0;
            c3444b.f14284U = bVar.f14454c0;
            c3444b.f14281R = bVar.f14456d0;
            c3444b.f14282S = bVar.f14458e0;
            c3444b.f14285V = bVar.f14460f0;
            c3444b.f14286W = bVar.f14462g0;
            c3444b.f14289Z = bVar.f14429G;
            c3444b.f14294c = bVar.f14463h;
            c3444b.f14290a = bVar.f14459f;
            c3444b.f14292b = bVar.f14461g;
            ((ViewGroup.MarginLayoutParams) c3444b).width = bVar.f14455d;
            ((ViewGroup.MarginLayoutParams) c3444b).height = bVar.f14457e;
            String str = bVar.f14474m0;
            if (str != null) {
                c3444b.f14295c0 = str;
            }
            c3444b.f14297d0 = bVar.f14482q0;
            c3444b.setMarginStart(bVar.f14435M);
            c3444b.setMarginEnd(this.f14406e.f14434L);
            c3444b.m15653a();
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f14406e.m15707a(this.f14406e);
            aVar.f14405d.m15709a(this.f14405d);
            aVar.f14404c.m15711a(this.f14404c);
            aVar.f14407f.m15713a(this.f14407f);
            aVar.f14402a = this.f14402a;
            aVar.f14409h = this.f14409h;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: r0 */
        private static SparseIntArray f14422r0;

        /* JADX INFO: renamed from: d */
        public int f14455d;

        /* JADX INFO: renamed from: e */
        public int f14457e;

        /* JADX INFO: renamed from: k0 */
        public int[] f14470k0;

        /* JADX INFO: renamed from: l0 */
        public String f14472l0;

        /* JADX INFO: renamed from: m0 */
        public String f14474m0;

        /* JADX INFO: renamed from: a */
        public boolean f14449a = false;

        /* JADX INFO: renamed from: b */
        public boolean f14451b = false;

        /* JADX INFO: renamed from: c */
        public boolean f14453c = false;

        /* JADX INFO: renamed from: f */
        public int f14459f = -1;

        /* JADX INFO: renamed from: g */
        public int f14461g = -1;

        /* JADX INFO: renamed from: h */
        public float f14463h = -1.0f;

        /* JADX INFO: renamed from: i */
        public boolean f14465i = true;

        /* JADX INFO: renamed from: j */
        public int f14467j = -1;

        /* JADX INFO: renamed from: k */
        public int f14469k = -1;

        /* JADX INFO: renamed from: l */
        public int f14471l = -1;

        /* JADX INFO: renamed from: m */
        public int f14473m = -1;

        /* JADX INFO: renamed from: n */
        public int f14475n = -1;

        /* JADX INFO: renamed from: o */
        public int f14477o = -1;

        /* JADX INFO: renamed from: p */
        public int f14479p = -1;

        /* JADX INFO: renamed from: q */
        public int f14481q = -1;

        /* JADX INFO: renamed from: r */
        public int f14483r = -1;

        /* JADX INFO: renamed from: s */
        public int f14484s = -1;

        /* JADX INFO: renamed from: t */
        public int f14485t = -1;

        /* JADX INFO: renamed from: u */
        public int f14486u = -1;

        /* JADX INFO: renamed from: v */
        public int f14487v = -1;

        /* JADX INFO: renamed from: w */
        public int f14488w = -1;

        /* JADX INFO: renamed from: x */
        public int f14489x = -1;

        /* JADX INFO: renamed from: y */
        public float f14490y = 0.5f;

        /* JADX INFO: renamed from: z */
        public float f14491z = 0.5f;

        /* JADX INFO: renamed from: A */
        public String f14423A = null;

        /* JADX INFO: renamed from: B */
        public int f14424B = -1;

        /* JADX INFO: renamed from: C */
        public int f14425C = 0;

        /* JADX INFO: renamed from: D */
        public float f14426D = 0.0f;

        /* JADX INFO: renamed from: E */
        public int f14427E = -1;

        /* JADX INFO: renamed from: F */
        public int f14428F = -1;

        /* JADX INFO: renamed from: G */
        public int f14429G = -1;

        /* JADX INFO: renamed from: H */
        public int f14430H = 0;

        /* JADX INFO: renamed from: I */
        public int f14431I = 0;

        /* JADX INFO: renamed from: J */
        public int f14432J = 0;

        /* JADX INFO: renamed from: K */
        public int f14433K = 0;

        /* JADX INFO: renamed from: L */
        public int f14434L = 0;

        /* JADX INFO: renamed from: M */
        public int f14435M = 0;

        /* JADX INFO: renamed from: N */
        public int f14436N = 0;

        /* JADX INFO: renamed from: O */
        public int f14437O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f14438P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f14439Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f14440R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f14441S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f14442T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public int f14443U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V */
        public float f14444V = -1.0f;

        /* JADX INFO: renamed from: W */
        public float f14445W = -1.0f;

        /* JADX INFO: renamed from: X */
        public int f14446X = 0;

        /* JADX INFO: renamed from: Y */
        public int f14447Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f14448Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f14450a0 = 0;

        /* JADX INFO: renamed from: b0 */
        public int f14452b0 = 0;

        /* JADX INFO: renamed from: c0 */
        public int f14454c0 = 0;

        /* JADX INFO: renamed from: d0 */
        public int f14456d0 = 0;

        /* JADX INFO: renamed from: e0 */
        public int f14458e0 = 0;

        /* JADX INFO: renamed from: f0 */
        public float f14460f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public float f14462g0 = 1.0f;

        /* JADX INFO: renamed from: h0 */
        public int f14464h0 = -1;

        /* JADX INFO: renamed from: i0 */
        public int f14466i0 = 0;

        /* JADX INFO: renamed from: j0 */
        public int f14468j0 = -1;

        /* JADX INFO: renamed from: n0 */
        public boolean f14476n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f14478o0 = false;

        /* JADX INFO: renamed from: p0 */
        public boolean f14480p0 = true;

        /* JADX INFO: renamed from: q0 */
        public int f14482q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14422r0 = sparseIntArray;
            sparseIntArray.append(AbstractC3453h.f14549C5, 24);
            f14422r0.append(AbstractC3453h.f14557D5, 25);
            f14422r0.append(AbstractC3453h.f14573F5, 28);
            f14422r0.append(AbstractC3453h.f14581G5, 29);
            f14422r0.append(AbstractC3453h.f14621L5, 35);
            f14422r0.append(AbstractC3453h.f14613K5, 34);
            f14422r0.append(AbstractC3453h.f14831l5, 4);
            f14422r0.append(AbstractC3453h.f14823k5, 3);
            f14422r0.append(AbstractC3453h.f14807i5, 1);
            f14422r0.append(AbstractC3453h.f14685T5, 6);
            f14422r0.append(AbstractC3453h.f14693U5, 7);
            f14422r0.append(AbstractC3453h.f14887s5, 17);
            f14422r0.append(AbstractC3453h.f14895t5, 18);
            f14422r0.append(AbstractC3453h.f14903u5, 19);
            f14422r0.append(AbstractC3453h.f14775e5, 90);
            f14422r0.append(AbstractC3453h.f14660Q4, 26);
            f14422r0.append(AbstractC3453h.f14589H5, 31);
            f14422r0.append(AbstractC3453h.f14597I5, 32);
            f14422r0.append(AbstractC3453h.f14879r5, 10);
            f14422r0.append(AbstractC3453h.f14871q5, 9);
            f14422r0.append(AbstractC3453h.f14717X5, 13);
            f14422r0.append(AbstractC3453h.f14742a6, 16);
            f14422r0.append(AbstractC3453h.f14725Y5, 14);
            f14422r0.append(AbstractC3453h.f14701V5, 11);
            f14422r0.append(AbstractC3453h.f14733Z5, 15);
            f14422r0.append(AbstractC3453h.f14709W5, 12);
            f14422r0.append(AbstractC3453h.f14645O5, 38);
            f14422r0.append(AbstractC3453h.f14533A5, 37);
            f14422r0.append(AbstractC3453h.f14943z5, 39);
            f14422r0.append(AbstractC3453h.f14637N5, 40);
            f14422r0.append(AbstractC3453h.f14935y5, 20);
            f14422r0.append(AbstractC3453h.f14629M5, 36);
            f14422r0.append(AbstractC3453h.f14863p5, 5);
            f14422r0.append(AbstractC3453h.f14541B5, 91);
            f14422r0.append(AbstractC3453h.f14605J5, 91);
            f14422r0.append(AbstractC3453h.f14565E5, 91);
            f14422r0.append(AbstractC3453h.f14815j5, 91);
            f14422r0.append(AbstractC3453h.f14799h5, 91);
            f14422r0.append(AbstractC3453h.f14684T4, 23);
            f14422r0.append(AbstractC3453h.f14700V4, 27);
            f14422r0.append(AbstractC3453h.f14716X4, 30);
            f14422r0.append(AbstractC3453h.f14724Y4, 8);
            f14422r0.append(AbstractC3453h.f14692U4, 33);
            f14422r0.append(AbstractC3453h.f14708W4, 2);
            f14422r0.append(AbstractC3453h.f14668R4, 22);
            f14422r0.append(AbstractC3453h.f14676S4, 21);
            f14422r0.append(AbstractC3453h.f14653P5, 41);
            f14422r0.append(AbstractC3453h.f14911v5, 42);
            f14422r0.append(AbstractC3453h.f14791g5, 87);
            f14422r0.append(AbstractC3453h.f14783f5, 88);
            f14422r0.append(AbstractC3453h.f14751b6, 76);
            f14422r0.append(AbstractC3453h.f14839m5, 61);
            f14422r0.append(AbstractC3453h.f14855o5, 62);
            f14422r0.append(AbstractC3453h.f14847n5, 63);
            f14422r0.append(AbstractC3453h.f14677S5, 69);
            f14422r0.append(AbstractC3453h.f14927x5, 70);
            f14422r0.append(AbstractC3453h.f14759c5, 71);
            f14422r0.append(AbstractC3453h.f14741a5, 72);
            f14422r0.append(AbstractC3453h.f14750b5, 73);
            f14422r0.append(AbstractC3453h.f14767d5, 74);
            f14422r0.append(AbstractC3453h.f14732Z4, 75);
            f14422r0.append(AbstractC3453h.f14661Q5, 84);
            f14422r0.append(AbstractC3453h.f14669R5, 86);
            f14422r0.append(AbstractC3453h.f14661Q5, 83);
            f14422r0.append(AbstractC3453h.f14919w5, 85);
            f14422r0.append(AbstractC3453h.f14653P5, 87);
            f14422r0.append(AbstractC3453h.f14911v5, 88);
            f14422r0.append(AbstractC3453h.f14884s2, 89);
            f14422r0.append(AbstractC3453h.f14775e5, 90);
        }

        /* JADX INFO: renamed from: a */
        public void m15707a(b bVar) {
            this.f14449a = bVar.f14449a;
            this.f14455d = bVar.f14455d;
            this.f14451b = bVar.f14451b;
            this.f14457e = bVar.f14457e;
            this.f14459f = bVar.f14459f;
            this.f14461g = bVar.f14461g;
            this.f14463h = bVar.f14463h;
            this.f14465i = bVar.f14465i;
            this.f14467j = bVar.f14467j;
            this.f14469k = bVar.f14469k;
            this.f14471l = bVar.f14471l;
            this.f14473m = bVar.f14473m;
            this.f14475n = bVar.f14475n;
            this.f14477o = bVar.f14477o;
            this.f14479p = bVar.f14479p;
            this.f14481q = bVar.f14481q;
            this.f14483r = bVar.f14483r;
            this.f14484s = bVar.f14484s;
            this.f14485t = bVar.f14485t;
            this.f14486u = bVar.f14486u;
            this.f14487v = bVar.f14487v;
            this.f14488w = bVar.f14488w;
            this.f14489x = bVar.f14489x;
            this.f14490y = bVar.f14490y;
            this.f14491z = bVar.f14491z;
            this.f14423A = bVar.f14423A;
            this.f14424B = bVar.f14424B;
            this.f14425C = bVar.f14425C;
            this.f14426D = bVar.f14426D;
            this.f14427E = bVar.f14427E;
            this.f14428F = bVar.f14428F;
            this.f14429G = bVar.f14429G;
            this.f14430H = bVar.f14430H;
            this.f14431I = bVar.f14431I;
            this.f14432J = bVar.f14432J;
            this.f14433K = bVar.f14433K;
            this.f14434L = bVar.f14434L;
            this.f14435M = bVar.f14435M;
            this.f14436N = bVar.f14436N;
            this.f14437O = bVar.f14437O;
            this.f14438P = bVar.f14438P;
            this.f14439Q = bVar.f14439Q;
            this.f14440R = bVar.f14440R;
            this.f14441S = bVar.f14441S;
            this.f14442T = bVar.f14442T;
            this.f14443U = bVar.f14443U;
            this.f14444V = bVar.f14444V;
            this.f14445W = bVar.f14445W;
            this.f14446X = bVar.f14446X;
            this.f14447Y = bVar.f14447Y;
            this.f14448Z = bVar.f14448Z;
            this.f14450a0 = bVar.f14450a0;
            this.f14452b0 = bVar.f14452b0;
            this.f14454c0 = bVar.f14454c0;
            this.f14456d0 = bVar.f14456d0;
            this.f14458e0 = bVar.f14458e0;
            this.f14460f0 = bVar.f14460f0;
            this.f14462g0 = bVar.f14462g0;
            this.f14464h0 = bVar.f14464h0;
            this.f14466i0 = bVar.f14466i0;
            this.f14468j0 = bVar.f14468j0;
            this.f14474m0 = bVar.f14474m0;
            int[] iArr = bVar.f14470k0;
            if (iArr == null || bVar.f14472l0 != null) {
                this.f14470k0 = null;
            } else {
                this.f14470k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f14472l0 = bVar.f14472l0;
            this.f14476n0 = bVar.f14476n0;
            this.f14478o0 = bVar.f14478o0;
            this.f14480p0 = bVar.f14480p0;
            this.f14482q0 = bVar.f14482q0;
        }

        /* JADX INFO: renamed from: b */
        void m15708b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3453h.f14652P4);
            this.f14451b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                int i9 = f14422r0.get(index);
                switch (i9) {
                    case 1:
                        this.f14483r = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14483r);
                        break;
                    case 2:
                        this.f14433K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14433K);
                        break;
                    case 3:
                        this.f14481q = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14481q);
                        break;
                    case 4:
                        this.f14479p = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14479p);
                        break;
                    case 5:
                        this.f14423A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f14427E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14427E);
                        break;
                    case 7:
                        this.f14428F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14428F);
                        break;
                    case 8:
                        this.f14434L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14434L);
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        this.f14489x = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14489x);
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        this.f14488w = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14488w);
                        break;
                    case DateTimeConstants.NOVEMBER /* 11 */:
                        this.f14440R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14440R);
                        break;
                    case DateTimeConstants.DECEMBER /* 12 */:
                        this.f14441S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14441S);
                        break;
                    case 13:
                        this.f14437O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14437O);
                        break;
                    case 14:
                        this.f14439Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14439Q);
                        break;
                    case 15:
                        this.f14442T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14442T);
                        break;
                    case 16:
                        this.f14438P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14438P);
                        break;
                    case 17:
                        this.f14459f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14459f);
                        break;
                    case 18:
                        this.f14461g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14461g);
                        break;
                    case 19:
                        this.f14463h = typedArrayObtainStyledAttributes.getFloat(index, this.f14463h);
                        break;
                    case 20:
                        this.f14490y = typedArrayObtainStyledAttributes.getFloat(index, this.f14490y);
                        break;
                    case 21:
                        this.f14457e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f14457e);
                        break;
                    case 22:
                        this.f14455d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f14455d);
                        break;
                    case 23:
                        this.f14430H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14430H);
                        break;
                    case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                        this.f14467j = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14467j);
                        break;
                    case 25:
                        this.f14469k = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14469k);
                        break;
                    case 26:
                        this.f14429G = typedArrayObtainStyledAttributes.getInt(index, this.f14429G);
                        break;
                    case 27:
                        this.f14431I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14431I);
                        break;
                    case 28:
                        this.f14471l = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14471l);
                        break;
                    case 29:
                        this.f14473m = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14473m);
                        break;
                    case 30:
                        this.f14435M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14435M);
                        break;
                    case 31:
                        this.f14486u = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14486u);
                        break;
                    case 32:
                        this.f14487v = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14487v);
                        break;
                    case 33:
                        this.f14432J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14432J);
                        break;
                    case 34:
                        this.f14477o = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14477o);
                        break;
                    case 35:
                        this.f14475n = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14475n);
                        break;
                    case 36:
                        this.f14491z = typedArrayObtainStyledAttributes.getFloat(index, this.f14491z);
                        break;
                    case 37:
                        this.f14445W = typedArrayObtainStyledAttributes.getFloat(index, this.f14445W);
                        break;
                    case 38:
                        this.f14444V = typedArrayObtainStyledAttributes.getFloat(index, this.f14444V);
                        break;
                    case 39:
                        this.f14446X = typedArrayObtainStyledAttributes.getInt(index, this.f14446X);
                        break;
                    case 40:
                        this.f14447Y = typedArrayObtainStyledAttributes.getInt(index, this.f14447Y);
                        break;
                    case 41:
                        C3450e.m15687n(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C3450e.m15687n(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i9) {
                            case 61:
                                this.f14424B = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14424B);
                                break;
                            case 62:
                                this.f14425C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14425C);
                                break;
                            case 63:
                                this.f14426D = typedArrayObtainStyledAttributes.getFloat(index, this.f14426D);
                                break;
                            default:
                                switch (i9) {
                                    case 69:
                                        this.f14460f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f14462g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f14464h0 = typedArrayObtainStyledAttributes.getInt(index, this.f14464h0);
                                        break;
                                    case 73:
                                        this.f14466i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14466i0);
                                        break;
                                    case 74:
                                        this.f14472l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f14480p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14480p0);
                                        break;
                                    case 76:
                                        this.f14482q0 = typedArrayObtainStyledAttributes.getInt(index, this.f14482q0);
                                        break;
                                    case 77:
                                        this.f14484s = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14484s);
                                        break;
                                    case 78:
                                        this.f14485t = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14485t);
                                        break;
                                    case 79:
                                        this.f14443U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14443U);
                                        break;
                                    case 80:
                                        this.f14436N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14436N);
                                        break;
                                    case 81:
                                        this.f14448Z = typedArrayObtainStyledAttributes.getInt(index, this.f14448Z);
                                        break;
                                    case 82:
                                        this.f14450a0 = typedArrayObtainStyledAttributes.getInt(index, this.f14450a0);
                                        break;
                                    case 83:
                                        this.f14454c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14454c0);
                                        break;
                                    case 84:
                                        this.f14452b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14452b0);
                                        break;
                                    case 85:
                                        this.f14458e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14458e0);
                                        break;
                                    case 86:
                                        this.f14456d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14456d0);
                                        break;
                                    case 87:
                                        this.f14476n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14476n0);
                                        break;
                                    case 88:
                                        this.f14478o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14478o0);
                                        break;
                                    case 89:
                                        this.f14474m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f14465i = typedArrayObtainStyledAttributes.getBoolean(index, this.f14465i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f14422r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f14422r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f14492o;

        /* JADX INFO: renamed from: a */
        public boolean f14493a = false;

        /* JADX INFO: renamed from: b */
        public int f14494b = -1;

        /* JADX INFO: renamed from: c */
        public int f14495c = 0;

        /* JADX INFO: renamed from: d */
        public String f14496d = null;

        /* JADX INFO: renamed from: e */
        public int f14497e = -1;

        /* JADX INFO: renamed from: f */
        public int f14498f = 0;

        /* JADX INFO: renamed from: g */
        public float f14499g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public int f14500h = -1;

        /* JADX INFO: renamed from: i */
        public float f14501i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f14502j = Float.NaN;

        /* JADX INFO: renamed from: k */
        public int f14503k = -1;

        /* JADX INFO: renamed from: l */
        public String f14504l = null;

        /* JADX INFO: renamed from: m */
        public int f14505m = -3;

        /* JADX INFO: renamed from: n */
        public int f14506n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14492o = sparseIntArray;
            sparseIntArray.append(AbstractC3453h.f14800h6, 1);
            f14492o.append(AbstractC3453h.f14816j6, 2);
            f14492o.append(AbstractC3453h.f14848n6, 3);
            f14492o.append(AbstractC3453h.f14792g6, 4);
            f14492o.append(AbstractC3453h.f14784f6, 5);
            f14492o.append(AbstractC3453h.f14776e6, 6);
            f14492o.append(AbstractC3453h.f14808i6, 7);
            f14492o.append(AbstractC3453h.f14840m6, 8);
            f14492o.append(AbstractC3453h.f14832l6, 9);
            f14492o.append(AbstractC3453h.f14824k6, 10);
        }

        /* JADX INFO: renamed from: a */
        public void m15709a(c cVar) {
            this.f14493a = cVar.f14493a;
            this.f14494b = cVar.f14494b;
            this.f14496d = cVar.f14496d;
            this.f14497e = cVar.f14497e;
            this.f14498f = cVar.f14498f;
            this.f14501i = cVar.f14501i;
            this.f14499g = cVar.f14499g;
            this.f14500h = cVar.f14500h;
        }

        /* JADX INFO: renamed from: b */
        void m15710b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3453h.f14768d6);
            this.f14493a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                switch (f14492o.get(index)) {
                    case 1:
                        this.f14501i = typedArrayObtainStyledAttributes.getFloat(index, this.f14501i);
                        break;
                    case 2:
                        this.f14497e = typedArrayObtainStyledAttributes.getInt(index, this.f14497e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f14496d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f14496d = C7482a.f32537c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f14498f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f14494b = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14494b);
                        break;
                    case 6:
                        this.f14495c = typedArrayObtainStyledAttributes.getInteger(index, this.f14495c);
                        break;
                    case 7:
                        this.f14499g = typedArrayObtainStyledAttributes.getFloat(index, this.f14499g);
                        break;
                    case 8:
                        this.f14503k = typedArrayObtainStyledAttributes.getInteger(index, this.f14503k);
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        this.f14502j = typedArrayObtainStyledAttributes.getFloat(index, this.f14502j);
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i9 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f14506n = resourceId;
                            if (resourceId != -1) {
                                this.f14505m = -2;
                            }
                        } else if (i9 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f14504l = string;
                            if (string.indexOf("/") > 0) {
                                this.f14506n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f14505m = -2;
                            } else {
                                this.f14505m = -1;
                            }
                        } else {
                            this.f14505m = typedArrayObtainStyledAttributes.getInteger(index, this.f14506n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f14507a = false;

        /* JADX INFO: renamed from: b */
        public int f14508b = 0;

        /* JADX INFO: renamed from: c */
        public int f14509c = 0;

        /* JADX INFO: renamed from: d */
        public float f14510d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f14511e = Float.NaN;

        /* JADX INFO: renamed from: a */
        public void m15711a(d dVar) {
            this.f14507a = dVar.f14507a;
            this.f14508b = dVar.f14508b;
            this.f14510d = dVar.f14510d;
            this.f14511e = dVar.f14511e;
            this.f14509c = dVar.f14509c;
        }

        /* JADX INFO: renamed from: b */
        void m15712b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3453h.f14920w6);
            this.f14507a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14936y6) {
                    this.f14510d = typedArrayObtainStyledAttributes.getFloat(index, this.f14510d);
                } else if (index == AbstractC3453h.f14928x6) {
                    this.f14508b = typedArrayObtainStyledAttributes.getInt(index, this.f14508b);
                    this.f14508b = C3450e.f14393g[this.f14508b];
                } else if (index == AbstractC3453h.f14534A6) {
                    this.f14509c = typedArrayObtainStyledAttributes.getInt(index, this.f14509c);
                } else if (index == AbstractC3453h.f14944z6) {
                    this.f14511e = typedArrayObtainStyledAttributes.getFloat(index, this.f14511e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f14512o;

        /* JADX INFO: renamed from: a */
        public boolean f14513a = false;

        /* JADX INFO: renamed from: b */
        public float f14514b = 0.0f;

        /* JADX INFO: renamed from: c */
        public float f14515c = 0.0f;

        /* JADX INFO: renamed from: d */
        public float f14516d = 0.0f;

        /* JADX INFO: renamed from: e */
        public float f14517e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f14518f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f14519g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public float f14520h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public int f14521i = -1;

        /* JADX INFO: renamed from: j */
        public float f14522j = 0.0f;

        /* JADX INFO: renamed from: k */
        public float f14523k = 0.0f;

        /* JADX INFO: renamed from: l */
        public float f14524l = 0.0f;

        /* JADX INFO: renamed from: m */
        public boolean f14525m = false;

        /* JADX INFO: renamed from: n */
        public float f14526n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14512o = sparseIntArray;
            sparseIntArray.append(AbstractC3453h.f14638N6, 1);
            f14512o.append(AbstractC3453h.f14646O6, 2);
            f14512o.append(AbstractC3453h.f14654P6, 3);
            f14512o.append(AbstractC3453h.f14622L6, 4);
            f14512o.append(AbstractC3453h.f14630M6, 5);
            f14512o.append(AbstractC3453h.f14590H6, 6);
            f14512o.append(AbstractC3453h.f14598I6, 7);
            f14512o.append(AbstractC3453h.f14606J6, 8);
            f14512o.append(AbstractC3453h.f14614K6, 9);
            f14512o.append(AbstractC3453h.f14662Q6, 10);
            f14512o.append(AbstractC3453h.f14670R6, 11);
            f14512o.append(AbstractC3453h.f14678S6, 12);
        }

        /* JADX INFO: renamed from: a */
        public void m15713a(e eVar) {
            this.f14513a = eVar.f14513a;
            this.f14514b = eVar.f14514b;
            this.f14515c = eVar.f14515c;
            this.f14516d = eVar.f14516d;
            this.f14517e = eVar.f14517e;
            this.f14518f = eVar.f14518f;
            this.f14519g = eVar.f14519g;
            this.f14520h = eVar.f14520h;
            this.f14521i = eVar.f14521i;
            this.f14522j = eVar.f14522j;
            this.f14523k = eVar.f14523k;
            this.f14524l = eVar.f14524l;
            this.f14525m = eVar.f14525m;
            this.f14526n = eVar.f14526n;
        }

        /* JADX INFO: renamed from: b */
        void m15714b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3453h.f14582G6);
            this.f14513a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                switch (f14512o.get(index)) {
                    case 1:
                        this.f14514b = typedArrayObtainStyledAttributes.getFloat(index, this.f14514b);
                        break;
                    case 2:
                        this.f14515c = typedArrayObtainStyledAttributes.getFloat(index, this.f14515c);
                        break;
                    case 3:
                        this.f14516d = typedArrayObtainStyledAttributes.getFloat(index, this.f14516d);
                        break;
                    case 4:
                        this.f14517e = typedArrayObtainStyledAttributes.getFloat(index, this.f14517e);
                        break;
                    case 5:
                        this.f14518f = typedArrayObtainStyledAttributes.getFloat(index, this.f14518f);
                        break;
                    case 6:
                        this.f14519g = typedArrayObtainStyledAttributes.getDimension(index, this.f14519g);
                        break;
                    case 7:
                        this.f14520h = typedArrayObtainStyledAttributes.getDimension(index, this.f14520h);
                        break;
                    case 8:
                        this.f14522j = typedArrayObtainStyledAttributes.getDimension(index, this.f14522j);
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        this.f14523k = typedArrayObtainStyledAttributes.getDimension(index, this.f14523k);
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        this.f14524l = typedArrayObtainStyledAttributes.getDimension(index, this.f14524l);
                        break;
                    case DateTimeConstants.NOVEMBER /* 11 */:
                        this.f14525m = true;
                        this.f14526n = typedArrayObtainStyledAttributes.getDimension(index, this.f14526n);
                        break;
                    case DateTimeConstants.DECEMBER /* 12 */:
                        this.f14521i = C3450e.m15686m(typedArrayObtainStyledAttributes, index, this.f14521i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f14394h.append(AbstractC3453h.f14802i0, 25);
        f14394h.append(AbstractC3453h.f14810j0, 26);
        f14394h.append(AbstractC3453h.f14826l0, 29);
        f14394h.append(AbstractC3453h.f14834m0, 30);
        f14394h.append(AbstractC3453h.f14882s0, 36);
        f14394h.append(AbstractC3453h.f14874r0, 35);
        f14394h.append(AbstractC3453h.f14647P, 4);
        f14394h.append(AbstractC3453h.f14639O, 3);
        f14394h.append(AbstractC3453h.f14607K, 1);
        f14394h.append(AbstractC3453h.f14623M, 91);
        f14394h.append(AbstractC3453h.f14615L, 92);
        f14394h.append(AbstractC3453h.f14536B0, 6);
        f14394h.append(AbstractC3453h.f14544C0, 7);
        f14394h.append(AbstractC3453h.f14703W, 17);
        f14394h.append(AbstractC3453h.f14711X, 18);
        f14394h.append(AbstractC3453h.f14719Y, 19);
        f14394h.append(AbstractC3453h.f14575G, 99);
        f14394h.append(AbstractC3453h.f14753c, 27);
        f14394h.append(AbstractC3453h.f14842n0, 32);
        f14394h.append(AbstractC3453h.f14850o0, 33);
        f14394h.append(AbstractC3453h.f14695V, 10);
        f14394h.append(AbstractC3453h.f14687U, 9);
        f14394h.append(AbstractC3453h.f14568F0, 13);
        f14394h.append(AbstractC3453h.f14592I0, 16);
        f14394h.append(AbstractC3453h.f14576G0, 14);
        f14394h.append(AbstractC3453h.f14552D0, 11);
        f14394h.append(AbstractC3453h.f14584H0, 15);
        f14394h.append(AbstractC3453h.f14560E0, 12);
        f14394h.append(AbstractC3453h.f14906v0, 40);
        f14394h.append(AbstractC3453h.f14786g0, 39);
        f14394h.append(AbstractC3453h.f14778f0, 41);
        f14394h.append(AbstractC3453h.f14898u0, 42);
        f14394h.append(AbstractC3453h.f14770e0, 20);
        f14394h.append(AbstractC3453h.f14890t0, 37);
        f14394h.append(AbstractC3453h.f14679T, 5);
        f14394h.append(AbstractC3453h.f14794h0, 87);
        f14394h.append(AbstractC3453h.f14866q0, 87);
        f14394h.append(AbstractC3453h.f14818k0, 87);
        f14394h.append(AbstractC3453h.f14631N, 87);
        f14394h.append(AbstractC3453h.f14599J, 87);
        f14394h.append(AbstractC3453h.f14793h, 24);
        f14394h.append(AbstractC3453h.f14809j, 28);
        f14394h.append(AbstractC3453h.f14905v, 31);
        f14394h.append(AbstractC3453h.f14913w, 8);
        f14394h.append(AbstractC3453h.f14801i, 34);
        f14394h.append(AbstractC3453h.f14817k, 2);
        f14394h.append(AbstractC3453h.f14777f, 23);
        f14394h.append(AbstractC3453h.f14785g, 21);
        f14394h.append(AbstractC3453h.f14914w0, 95);
        f14394h.append(AbstractC3453h.f14727Z, 96);
        f14394h.append(AbstractC3453h.f14769e, 22);
        f14394h.append(AbstractC3453h.f14825l, 43);
        f14394h.append(AbstractC3453h.f14929y, 44);
        f14394h.append(AbstractC3453h.f14889t, 45);
        f14394h.append(AbstractC3453h.f14897u, 46);
        f14394h.append(AbstractC3453h.f14881s, 60);
        f14394h.append(AbstractC3453h.f14865q, 47);
        f14394h.append(AbstractC3453h.f14873r, 48);
        f14394h.append(AbstractC3453h.f14833m, 49);
        f14394h.append(AbstractC3453h.f14841n, 50);
        f14394h.append(AbstractC3453h.f14849o, 51);
        f14394h.append(AbstractC3453h.f14857p, 52);
        f14394h.append(AbstractC3453h.f14921x, 53);
        f14394h.append(AbstractC3453h.f14922x0, 54);
        f14394h.append(AbstractC3453h.f14736a0, 55);
        f14394h.append(AbstractC3453h.f14930y0, 56);
        f14394h.append(AbstractC3453h.f14745b0, 57);
        f14394h.append(AbstractC3453h.f14938z0, 58);
        f14394h.append(AbstractC3453h.f14754c0, 59);
        f14394h.append(AbstractC3453h.f14655Q, 61);
        f14394h.append(AbstractC3453h.f14671S, 62);
        f14394h.append(AbstractC3453h.f14663R, 63);
        f14394h.append(AbstractC3453h.f14937z, 64);
        f14394h.append(AbstractC3453h.f14672S0, 65);
        f14394h.append(AbstractC3453h.f14567F, 66);
        f14394h.append(AbstractC3453h.f14680T0, 67);
        f14394h.append(AbstractC3453h.f14616L0, 79);
        f14394h.append(AbstractC3453h.f14761d, 38);
        f14394h.append(AbstractC3453h.f14608K0, 68);
        f14394h.append(AbstractC3453h.f14528A0, 69);
        f14394h.append(AbstractC3453h.f14762d0, 70);
        f14394h.append(AbstractC3453h.f14600J0, 97);
        f14394h.append(AbstractC3453h.f14551D, 71);
        f14394h.append(AbstractC3453h.f14535B, 72);
        f14394h.append(AbstractC3453h.f14543C, 73);
        f14394h.append(AbstractC3453h.f14559E, 74);
        f14394h.append(AbstractC3453h.f14527A, 75);
        f14394h.append(AbstractC3453h.f14624M0, 76);
        f14394h.append(AbstractC3453h.f14858p0, 77);
        f14394h.append(AbstractC3453h.f14688U0, 78);
        f14394h.append(AbstractC3453h.f14591I, 80);
        f14394h.append(AbstractC3453h.f14583H, 81);
        f14394h.append(AbstractC3453h.f14632N0, 82);
        f14394h.append(AbstractC3453h.f14664R0, 83);
        f14394h.append(AbstractC3453h.f14656Q0, 84);
        f14394h.append(AbstractC3453h.f14648P0, 85);
        f14394h.append(AbstractC3453h.f14640O0, 86);
        f14395i.append(AbstractC3453h.f14723Y3, 6);
        f14395i.append(AbstractC3453h.f14723Y3, 7);
        f14395i.append(AbstractC3453h.f14682T2, 27);
        f14395i.append(AbstractC3453h.f14749b4, 13);
        f14395i.append(AbstractC3453h.f14774e4, 16);
        f14395i.append(AbstractC3453h.f14758c4, 14);
        f14395i.append(AbstractC3453h.f14731Z3, 11);
        f14395i.append(AbstractC3453h.f14766d4, 15);
        f14395i.append(AbstractC3453h.f14740a4, 12);
        f14395i.append(AbstractC3453h.f14675S3, 40);
        f14395i.append(AbstractC3453h.f14619L3, 39);
        f14395i.append(AbstractC3453h.f14611K3, 41);
        f14395i.append(AbstractC3453h.f14667R3, 42);
        f14395i.append(AbstractC3453h.f14603J3, 20);
        f14395i.append(AbstractC3453h.f14659Q3, 37);
        f14395i.append(AbstractC3453h.f14555D3, 5);
        f14395i.append(AbstractC3453h.f14627M3, 87);
        f14395i.append(AbstractC3453h.f14651P3, 87);
        f14395i.append(AbstractC3453h.f14635N3, 87);
        f14395i.append(AbstractC3453h.f14531A3, 87);
        f14395i.append(AbstractC3453h.f14941z3, 87);
        f14395i.append(AbstractC3453h.f14722Y2, 24);
        f14395i.append(AbstractC3453h.f14739a3, 28);
        f14395i.append(AbstractC3453h.f14837m3, 31);
        f14395i.append(AbstractC3453h.f14845n3, 8);
        f14395i.append(AbstractC3453h.f14730Z2, 34);
        f14395i.append(AbstractC3453h.f14748b3, 2);
        f14395i.append(AbstractC3453h.f14706W2, 23);
        f14395i.append(AbstractC3453h.f14714X2, 21);
        f14395i.append(AbstractC3453h.f14683T3, 95);
        f14395i.append(AbstractC3453h.f14563E3, 96);
        f14395i.append(AbstractC3453h.f14698V2, 22);
        f14395i.append(AbstractC3453h.f14757c3, 43);
        f14395i.append(AbstractC3453h.f14861p3, 44);
        f14395i.append(AbstractC3453h.f14821k3, 45);
        f14395i.append(AbstractC3453h.f14829l3, 46);
        f14395i.append(AbstractC3453h.f14813j3, 60);
        f14395i.append(AbstractC3453h.f14797h3, 47);
        f14395i.append(AbstractC3453h.f14805i3, 48);
        f14395i.append(AbstractC3453h.f14765d3, 49);
        f14395i.append(AbstractC3453h.f14773e3, 50);
        f14395i.append(AbstractC3453h.f14781f3, 51);
        f14395i.append(AbstractC3453h.f14789g3, 52);
        f14395i.append(AbstractC3453h.f14853o3, 53);
        f14395i.append(AbstractC3453h.f14691U3, 54);
        f14395i.append(AbstractC3453h.f14571F3, 55);
        f14395i.append(AbstractC3453h.f14699V3, 56);
        f14395i.append(AbstractC3453h.f14579G3, 57);
        f14395i.append(AbstractC3453h.f14707W3, 58);
        f14395i.append(AbstractC3453h.f14587H3, 59);
        f14395i.append(AbstractC3453h.f14547C3, 62);
        f14395i.append(AbstractC3453h.f14539B3, 63);
        f14395i.append(AbstractC3453h.f14869q3, 64);
        f14395i.append(AbstractC3453h.f14862p4, 65);
        f14395i.append(AbstractC3453h.f14917w3, 66);
        f14395i.append(AbstractC3453h.f14870q4, 67);
        f14395i.append(AbstractC3453h.f14798h4, 79);
        f14395i.append(AbstractC3453h.f14690U2, 38);
        f14395i.append(AbstractC3453h.f14806i4, 98);
        f14395i.append(AbstractC3453h.f14790g4, 68);
        f14395i.append(AbstractC3453h.f14715X3, 69);
        f14395i.append(AbstractC3453h.f14595I3, 70);
        f14395i.append(AbstractC3453h.f14901u3, 71);
        f14395i.append(AbstractC3453h.f14885s3, 72);
        f14395i.append(AbstractC3453h.f14893t3, 73);
        f14395i.append(AbstractC3453h.f14909v3, 74);
        f14395i.append(AbstractC3453h.f14877r3, 75);
        f14395i.append(AbstractC3453h.f14814j4, 76);
        f14395i.append(AbstractC3453h.f14643O3, 77);
        f14395i.append(AbstractC3453h.f14878r4, 78);
        f14395i.append(AbstractC3453h.f14933y3, 80);
        f14395i.append(AbstractC3453h.f14925x3, 81);
        f14395i.append(AbstractC3453h.f14822k4, 82);
        f14395i.append(AbstractC3453h.f14854o4, 83);
        f14395i.append(AbstractC3453h.f14846n4, 84);
        f14395i.append(AbstractC3453h.f14838m4, 85);
        f14395i.append(AbstractC3453h.f14830l4, 86);
        f14395i.append(AbstractC3453h.f14782f4, 97);
    }

    /* JADX INFO: renamed from: h */
    private int[] m15683h(View view, String str) {
        int iIntValue;
        Object objM15645o;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i8 = 0;
        int i9 = 0;
        while (i8 < strArrSplit.length) {
            String strTrim = strArrSplit[i8].trim();
            try {
                iIntValue = AbstractC3452g.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM15645o = ((ConstraintLayout) view.getParent()).m15645o(0, strTrim)) != null && (objM15645o instanceof Integer)) {
                iIntValue = ((Integer) objM15645o).intValue();
            }
            iArr[i9] = iIntValue;
            i8++;
            i9++;
        }
        return i9 != strArrSplit.length ? Arrays.copyOf(iArr, i9) : iArr;
    }

    /* JADX INFO: renamed from: i */
    private a m15684i(Context context, AttributeSet attributeSet, boolean z8) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z8 ? AbstractC3453h.f14674S2 : AbstractC3453h.f14744b);
        m15690q(aVar, typedArrayObtainStyledAttributes, z8);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: j */
    private a m15685j(int i8) {
        if (!this.f14401f.containsKey(Integer.valueOf(i8))) {
            this.f14401f.put(Integer.valueOf(i8), new a());
        }
        return (a) this.f14401f.get(Integer.valueOf(i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static int m15686m(TypedArray typedArray, int i8, int i9) {
        int resourceId = typedArray.getResourceId(i8, i9);
        return resourceId == -1 ? typedArray.getInt(i8, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    static void m15687n(Object obj, TypedArray typedArray, int i8, int i9) {
        int dimensionPixelSize;
        boolean z8;
        a.C8086a c8086a;
        b bVar;
        ConstraintLayout.C3444b c3444b;
        if (obj == null) {
            return;
        }
        int i10 = typedArray.peekValue(i8).type;
        if (i10 == 3) {
            m15688o(obj, typedArray.getString(i8), i9);
            return;
        }
        int i11 = 0;
        if (i10 != 5) {
            dimensionPixelSize = typedArray.getInt(i8, 0);
            if (dimensionPixelSize == -4) {
                z8 = true;
                i11 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z8 = false;
            }
            if (obj instanceof ConstraintLayout.C3444b) {
                c3444b = (ConstraintLayout.C3444b) obj;
                if (i9 == 0) {
                    ((ViewGroup.MarginLayoutParams) c3444b).width = i11;
                    c3444b.f14291a0 = z8;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c3444b).height = i11;
                    c3444b.f14293b0 = z8;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i9 == 0) {
                    bVar.f14455d = i11;
                    bVar.f14476n0 = z8;
                    return;
                } else {
                    bVar.f14457e = i11;
                    bVar.f14478o0 = z8;
                    return;
                }
            }
            if (obj instanceof a.C8086a) {
                c8086a = (a.C8086a) obj;
                if (i9 == 0) {
                    c8086a.m15704b(23, i11);
                    c8086a.m15706d(80, z8);
                } else {
                    c8086a.m15704b(21, i11);
                    c8086a.m15706d(81, z8);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i8, 0);
        i11 = dimensionPixelSize;
        z8 = false;
        if (obj instanceof ConstraintLayout.C3444b) {
            c3444b = (ConstraintLayout.C3444b) obj;
            if (i9 == 0) {
                ((ViewGroup.MarginLayoutParams) c3444b).width = i11;
                c3444b.f14291a0 = z8;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) c3444b).height = i11;
                c3444b.f14293b0 = z8;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i9 == 0) {
                bVar.f14455d = i11;
                bVar.f14476n0 = z8;
                return;
            } else {
                bVar.f14457e = i11;
                bVar.f14478o0 = z8;
                return;
            }
        }
        if (obj instanceof a.C8086a) {
            c8086a = (a.C8086a) obj;
            if (i9 == 0) {
                c8086a.m15704b(23, i11);
                c8086a.m15706d(80, z8);
            } else {
                c8086a.m15704b(21, i11);
                c8086a.m15706d(81, z8);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    static void m15688o(Object obj, String str, int i8) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C3444b) {
                    ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) obj;
                    if (i8 == 0) {
                        ((ViewGroup.MarginLayoutParams) c3444b).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c3444b).height = 0;
                    }
                    m15689p(c3444b, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f14423A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C8086a) {
                        ((a.C8086a) obj).m15705c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f9 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C3444b) {
                        ConstraintLayout.C3444b c3444b2 = (ConstraintLayout.C3444b) obj;
                        if (i8 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3444b2).width = 0;
                            c3444b2.f14275L = f9;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3444b2).height = 0;
                            c3444b2.f14276M = f9;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i8 == 0) {
                            bVar.f14455d = 0;
                            bVar.f14445W = f9;
                            return;
                        } else {
                            bVar.f14457e = 0;
                            bVar.f14444V = f9;
                            return;
                        }
                    }
                    if (obj instanceof a.C8086a) {
                        a.C8086a c8086a = (a.C8086a) obj;
                        if (i8 == 0) {
                            c8086a.m15704b(23, 0);
                            c8086a.m15703a(39, f9);
                            return;
                        } else {
                            c8086a.m15704b(21, 0);
                            c8086a.m15703a(40, f9);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C3444b) {
                        ConstraintLayout.C3444b c3444b3 = (ConstraintLayout.C3444b) obj;
                        if (i8 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3444b3).width = 0;
                            c3444b3.f14285V = fMax;
                            c3444b3.f14279P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3444b3).height = 0;
                            c3444b3.f14286W = fMax;
                            c3444b3.f14280Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i8 == 0) {
                            bVar2.f14455d = 0;
                            bVar2.f14460f0 = fMax;
                            bVar2.f14448Z = 2;
                            return;
                        } else {
                            bVar2.f14457e = 0;
                            bVar2.f14462g0 = fMax;
                            bVar2.f14450a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C8086a) {
                        a.C8086a c8086a2 = (a.C8086a) obj;
                        if (i8 == 0) {
                            c8086a2.m15704b(23, 0);
                            c8086a2.m15704b(54, 2);
                        } else {
                            c8086a2.m15704b(21, 0);
                            c8086a2.m15704b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: p */
    static void m15689p(ConstraintLayout.C3444b c3444b, String str) {
        float fAbs = Float.NaN;
        int i8 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i9 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i8 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i8 = 1;
                }
                i9 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i9);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i9, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f9 = Float.parseFloat(strSubstring3);
                        float f10 = Float.parseFloat(strSubstring4);
                        if (f9 > 0.0f && f10 > 0.0f) {
                            fAbs = i8 == 1 ? Math.abs(f10 / f9) : Math.abs(f9 / f10);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c3444b.f14272I = str;
        c3444b.f14273J = fAbs;
        c3444b.f14274K = i8;
    }

    /* JADX INFO: renamed from: q */
    private void m15690q(a aVar, TypedArray typedArray, boolean z8) {
        if (z8) {
            m15691r(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArray.getIndex(i8);
            if (index != AbstractC3453h.f14761d && AbstractC3453h.f14905v != index && AbstractC3453h.f14913w != index) {
                aVar.f14405d.f14493a = true;
                aVar.f14406e.f14451b = true;
                aVar.f14404c.f14507a = true;
                aVar.f14407f.f14513a = true;
            }
            switch (f14394h.get(index)) {
                case 1:
                    b bVar = aVar.f14406e;
                    bVar.f14483r = m15686m(typedArray, index, bVar.f14483r);
                    break;
                case 2:
                    b bVar2 = aVar.f14406e;
                    bVar2.f14433K = typedArray.getDimensionPixelSize(index, bVar2.f14433K);
                    break;
                case 3:
                    b bVar3 = aVar.f14406e;
                    bVar3.f14481q = m15686m(typedArray, index, bVar3.f14481q);
                    break;
                case 4:
                    b bVar4 = aVar.f14406e;
                    bVar4.f14479p = m15686m(typedArray, index, bVar4.f14479p);
                    break;
                case 5:
                    aVar.f14406e.f14423A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f14406e;
                    bVar5.f14427E = typedArray.getDimensionPixelOffset(index, bVar5.f14427E);
                    break;
                case 7:
                    b bVar6 = aVar.f14406e;
                    bVar6.f14428F = typedArray.getDimensionPixelOffset(index, bVar6.f14428F);
                    break;
                case 8:
                    b bVar7 = aVar.f14406e;
                    bVar7.f14434L = typedArray.getDimensionPixelSize(index, bVar7.f14434L);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    b bVar8 = aVar.f14406e;
                    bVar8.f14489x = m15686m(typedArray, index, bVar8.f14489x);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    b bVar9 = aVar.f14406e;
                    bVar9.f14488w = m15686m(typedArray, index, bVar9.f14488w);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    b bVar10 = aVar.f14406e;
                    bVar10.f14440R = typedArray.getDimensionPixelSize(index, bVar10.f14440R);
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    b bVar11 = aVar.f14406e;
                    bVar11.f14441S = typedArray.getDimensionPixelSize(index, bVar11.f14441S);
                    break;
                case 13:
                    b bVar12 = aVar.f14406e;
                    bVar12.f14437O = typedArray.getDimensionPixelSize(index, bVar12.f14437O);
                    break;
                case 14:
                    b bVar13 = aVar.f14406e;
                    bVar13.f14439Q = typedArray.getDimensionPixelSize(index, bVar13.f14439Q);
                    break;
                case 15:
                    b bVar14 = aVar.f14406e;
                    bVar14.f14442T = typedArray.getDimensionPixelSize(index, bVar14.f14442T);
                    break;
                case 16:
                    b bVar15 = aVar.f14406e;
                    bVar15.f14438P = typedArray.getDimensionPixelSize(index, bVar15.f14438P);
                    break;
                case 17:
                    b bVar16 = aVar.f14406e;
                    bVar16.f14459f = typedArray.getDimensionPixelOffset(index, bVar16.f14459f);
                    break;
                case 18:
                    b bVar17 = aVar.f14406e;
                    bVar17.f14461g = typedArray.getDimensionPixelOffset(index, bVar17.f14461g);
                    break;
                case 19:
                    b bVar18 = aVar.f14406e;
                    bVar18.f14463h = typedArray.getFloat(index, bVar18.f14463h);
                    break;
                case 20:
                    b bVar19 = aVar.f14406e;
                    bVar19.f14490y = typedArray.getFloat(index, bVar19.f14490y);
                    break;
                case 21:
                    b bVar20 = aVar.f14406e;
                    bVar20.f14457e = typedArray.getLayoutDimension(index, bVar20.f14457e);
                    break;
                case 22:
                    d dVar = aVar.f14404c;
                    dVar.f14508b = typedArray.getInt(index, dVar.f14508b);
                    d dVar2 = aVar.f14404c;
                    dVar2.f14508b = f14393g[dVar2.f14508b];
                    break;
                case 23:
                    b bVar21 = aVar.f14406e;
                    bVar21.f14455d = typedArray.getLayoutDimension(index, bVar21.f14455d);
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    b bVar22 = aVar.f14406e;
                    bVar22.f14430H = typedArray.getDimensionPixelSize(index, bVar22.f14430H);
                    break;
                case 25:
                    b bVar23 = aVar.f14406e;
                    bVar23.f14467j = m15686m(typedArray, index, bVar23.f14467j);
                    break;
                case 26:
                    b bVar24 = aVar.f14406e;
                    bVar24.f14469k = m15686m(typedArray, index, bVar24.f14469k);
                    break;
                case 27:
                    b bVar25 = aVar.f14406e;
                    bVar25.f14429G = typedArray.getInt(index, bVar25.f14429G);
                    break;
                case 28:
                    b bVar26 = aVar.f14406e;
                    bVar26.f14431I = typedArray.getDimensionPixelSize(index, bVar26.f14431I);
                    break;
                case 29:
                    b bVar27 = aVar.f14406e;
                    bVar27.f14471l = m15686m(typedArray, index, bVar27.f14471l);
                    break;
                case 30:
                    b bVar28 = aVar.f14406e;
                    bVar28.f14473m = m15686m(typedArray, index, bVar28.f14473m);
                    break;
                case 31:
                    b bVar29 = aVar.f14406e;
                    bVar29.f14435M = typedArray.getDimensionPixelSize(index, bVar29.f14435M);
                    break;
                case 32:
                    b bVar30 = aVar.f14406e;
                    bVar30.f14486u = m15686m(typedArray, index, bVar30.f14486u);
                    break;
                case 33:
                    b bVar31 = aVar.f14406e;
                    bVar31.f14487v = m15686m(typedArray, index, bVar31.f14487v);
                    break;
                case 34:
                    b bVar32 = aVar.f14406e;
                    bVar32.f14432J = typedArray.getDimensionPixelSize(index, bVar32.f14432J);
                    break;
                case 35:
                    b bVar33 = aVar.f14406e;
                    bVar33.f14477o = m15686m(typedArray, index, bVar33.f14477o);
                    break;
                case 36:
                    b bVar34 = aVar.f14406e;
                    bVar34.f14475n = m15686m(typedArray, index, bVar34.f14475n);
                    break;
                case 37:
                    b bVar35 = aVar.f14406e;
                    bVar35.f14491z = typedArray.getFloat(index, bVar35.f14491z);
                    break;
                case 38:
                    aVar.f14402a = typedArray.getResourceId(index, aVar.f14402a);
                    break;
                case 39:
                    b bVar36 = aVar.f14406e;
                    bVar36.f14445W = typedArray.getFloat(index, bVar36.f14445W);
                    break;
                case 40:
                    b bVar37 = aVar.f14406e;
                    bVar37.f14444V = typedArray.getFloat(index, bVar37.f14444V);
                    break;
                case 41:
                    b bVar38 = aVar.f14406e;
                    bVar38.f14446X = typedArray.getInt(index, bVar38.f14446X);
                    break;
                case 42:
                    b bVar39 = aVar.f14406e;
                    bVar39.f14447Y = typedArray.getInt(index, bVar39.f14447Y);
                    break;
                case 43:
                    d dVar3 = aVar.f14404c;
                    dVar3.f14510d = typedArray.getFloat(index, dVar3.f14510d);
                    break;
                case 44:
                    e eVar = aVar.f14407f;
                    eVar.f14525m = true;
                    eVar.f14526n = typedArray.getDimension(index, eVar.f14526n);
                    break;
                case 45:
                    e eVar2 = aVar.f14407f;
                    eVar2.f14515c = typedArray.getFloat(index, eVar2.f14515c);
                    break;
                case 46:
                    e eVar3 = aVar.f14407f;
                    eVar3.f14516d = typedArray.getFloat(index, eVar3.f14516d);
                    break;
                case 47:
                    e eVar4 = aVar.f14407f;
                    eVar4.f14517e = typedArray.getFloat(index, eVar4.f14517e);
                    break;
                case 48:
                    e eVar5 = aVar.f14407f;
                    eVar5.f14518f = typedArray.getFloat(index, eVar5.f14518f);
                    break;
                case 49:
                    e eVar6 = aVar.f14407f;
                    eVar6.f14519g = typedArray.getDimension(index, eVar6.f14519g);
                    break;
                case 50:
                    e eVar7 = aVar.f14407f;
                    eVar7.f14520h = typedArray.getDimension(index, eVar7.f14520h);
                    break;
                case 51:
                    e eVar8 = aVar.f14407f;
                    eVar8.f14522j = typedArray.getDimension(index, eVar8.f14522j);
                    break;
                case 52:
                    e eVar9 = aVar.f14407f;
                    eVar9.f14523k = typedArray.getDimension(index, eVar9.f14523k);
                    break;
                case 53:
                    e eVar10 = aVar.f14407f;
                    eVar10.f14524l = typedArray.getDimension(index, eVar10.f14524l);
                    break;
                case 54:
                    b bVar40 = aVar.f14406e;
                    bVar40.f14448Z = typedArray.getInt(index, bVar40.f14448Z);
                    break;
                case 55:
                    b bVar41 = aVar.f14406e;
                    bVar41.f14450a0 = typedArray.getInt(index, bVar41.f14450a0);
                    break;
                case 56:
                    b bVar42 = aVar.f14406e;
                    bVar42.f14452b0 = typedArray.getDimensionPixelSize(index, bVar42.f14452b0);
                    break;
                case 57:
                    b bVar43 = aVar.f14406e;
                    bVar43.f14454c0 = typedArray.getDimensionPixelSize(index, bVar43.f14454c0);
                    break;
                case 58:
                    b bVar44 = aVar.f14406e;
                    bVar44.f14456d0 = typedArray.getDimensionPixelSize(index, bVar44.f14456d0);
                    break;
                case 59:
                    b bVar45 = aVar.f14406e;
                    bVar45.f14458e0 = typedArray.getDimensionPixelSize(index, bVar45.f14458e0);
                    break;
                case 60:
                    e eVar11 = aVar.f14407f;
                    eVar11.f14514b = typedArray.getFloat(index, eVar11.f14514b);
                    break;
                case 61:
                    b bVar46 = aVar.f14406e;
                    bVar46.f14424B = m15686m(typedArray, index, bVar46.f14424B);
                    break;
                case 62:
                    b bVar47 = aVar.f14406e;
                    bVar47.f14425C = typedArray.getDimensionPixelSize(index, bVar47.f14425C);
                    break;
                case 63:
                    b bVar48 = aVar.f14406e;
                    bVar48.f14426D = typedArray.getFloat(index, bVar48.f14426D);
                    break;
                case 64:
                    c cVar = aVar.f14405d;
                    cVar.f14494b = m15686m(typedArray, index, cVar.f14494b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f14405d.f14496d = typedArray.getString(index);
                    } else {
                        aVar.f14405d.f14496d = C7482a.f32537c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f14405d.f14498f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f14405d;
                    cVar2.f14501i = typedArray.getFloat(index, cVar2.f14501i);
                    break;
                case 68:
                    d dVar4 = aVar.f14404c;
                    dVar4.f14511e = typedArray.getFloat(index, dVar4.f14511e);
                    break;
                case 69:
                    aVar.f14406e.f14460f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f14406e.f14462g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f14406e;
                    bVar49.f14464h0 = typedArray.getInt(index, bVar49.f14464h0);
                    break;
                case 73:
                    b bVar50 = aVar.f14406e;
                    bVar50.f14466i0 = typedArray.getDimensionPixelSize(index, bVar50.f14466i0);
                    break;
                case 74:
                    aVar.f14406e.f14472l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f14406e;
                    bVar51.f14480p0 = typedArray.getBoolean(index, bVar51.f14480p0);
                    break;
                case 76:
                    c cVar3 = aVar.f14405d;
                    cVar3.f14497e = typedArray.getInt(index, cVar3.f14497e);
                    break;
                case 77:
                    aVar.f14406e.f14474m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f14404c;
                    dVar5.f14509c = typedArray.getInt(index, dVar5.f14509c);
                    break;
                case 79:
                    c cVar4 = aVar.f14405d;
                    cVar4.f14499g = typedArray.getFloat(index, cVar4.f14499g);
                    break;
                case 80:
                    b bVar52 = aVar.f14406e;
                    bVar52.f14476n0 = typedArray.getBoolean(index, bVar52.f14476n0);
                    break;
                case 81:
                    b bVar53 = aVar.f14406e;
                    bVar53.f14478o0 = typedArray.getBoolean(index, bVar53.f14478o0);
                    break;
                case 82:
                    c cVar5 = aVar.f14405d;
                    cVar5.f14495c = typedArray.getInteger(index, cVar5.f14495c);
                    break;
                case 83:
                    e eVar12 = aVar.f14407f;
                    eVar12.f14521i = m15686m(typedArray, index, eVar12.f14521i);
                    break;
                case 84:
                    c cVar6 = aVar.f14405d;
                    cVar6.f14503k = typedArray.getInteger(index, cVar6.f14503k);
                    break;
                case 85:
                    c cVar7 = aVar.f14405d;
                    cVar7.f14502j = typedArray.getFloat(index, cVar7.f14502j);
                    break;
                case 86:
                    int i9 = typedArray.peekValue(index).type;
                    if (i9 == 1) {
                        aVar.f14405d.f14506n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f14405d;
                        if (cVar8.f14506n != -1) {
                            cVar8.f14505m = -2;
                        }
                    } else if (i9 == 3) {
                        aVar.f14405d.f14504l = typedArray.getString(index);
                        if (aVar.f14405d.f14504l.indexOf("/") > 0) {
                            aVar.f14405d.f14506n = typedArray.getResourceId(index, -1);
                            aVar.f14405d.f14505m = -2;
                        } else {
                            aVar.f14405d.f14505m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f14405d;
                        cVar9.f14505m = typedArray.getInteger(index, cVar9.f14506n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f14394h.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f14394h.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f14406e;
                    bVar54.f14484s = m15686m(typedArray, index, bVar54.f14484s);
                    break;
                case 92:
                    b bVar55 = aVar.f14406e;
                    bVar55.f14485t = m15686m(typedArray, index, bVar55.f14485t);
                    break;
                case 93:
                    b bVar56 = aVar.f14406e;
                    bVar56.f14436N = typedArray.getDimensionPixelSize(index, bVar56.f14436N);
                    break;
                case 94:
                    b bVar57 = aVar.f14406e;
                    bVar57.f14443U = typedArray.getDimensionPixelSize(index, bVar57.f14443U);
                    break;
                case 95:
                    m15687n(aVar.f14406e, typedArray, index, 0);
                    break;
                case 96:
                    m15687n(aVar.f14406e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f14406e;
                    bVar58.f14482q0 = typedArray.getInt(index, bVar58.f14482q0);
                    break;
            }
        }
        b bVar59 = aVar.f14406e;
        if (bVar59.f14472l0 != null) {
            bVar59.f14470k0 = null;
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m15691r(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C8086a c8086a = new a.C8086a();
        aVar.f14409h = c8086a;
        aVar.f14405d.f14493a = false;
        aVar.f14406e.f14451b = false;
        aVar.f14404c.f14507a = false;
        aVar.f14407f.f14513a = false;
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArray.getIndex(i8);
            switch (f14395i.get(index)) {
                case 2:
                    c8086a.m15704b(2, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14433K));
                    break;
                case 3:
                case 4:
                case DateTimeConstants.SEPTEMBER /* 9 */:
                case DateTimeConstants.OCTOBER /* 10 */:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f14394h.get(index));
                    break;
                case 5:
                    c8086a.m15705c(5, typedArray.getString(index));
                    break;
                case 6:
                    c8086a.m15704b(6, typedArray.getDimensionPixelOffset(index, aVar.f14406e.f14427E));
                    break;
                case 7:
                    c8086a.m15704b(7, typedArray.getDimensionPixelOffset(index, aVar.f14406e.f14428F));
                    break;
                case 8:
                    c8086a.m15704b(8, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14434L));
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    c8086a.m15704b(11, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14440R));
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    c8086a.m15704b(12, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14441S));
                    break;
                case 13:
                    c8086a.m15704b(13, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14437O));
                    break;
                case 14:
                    c8086a.m15704b(14, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14439Q));
                    break;
                case 15:
                    c8086a.m15704b(15, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14442T));
                    break;
                case 16:
                    c8086a.m15704b(16, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14438P));
                    break;
                case 17:
                    c8086a.m15704b(17, typedArray.getDimensionPixelOffset(index, aVar.f14406e.f14459f));
                    break;
                case 18:
                    c8086a.m15704b(18, typedArray.getDimensionPixelOffset(index, aVar.f14406e.f14461g));
                    break;
                case 19:
                    c8086a.m15703a(19, typedArray.getFloat(index, aVar.f14406e.f14463h));
                    break;
                case 20:
                    c8086a.m15703a(20, typedArray.getFloat(index, aVar.f14406e.f14490y));
                    break;
                case 21:
                    c8086a.m15704b(21, typedArray.getLayoutDimension(index, aVar.f14406e.f14457e));
                    break;
                case 22:
                    c8086a.m15704b(22, f14393g[typedArray.getInt(index, aVar.f14404c.f14508b)]);
                    break;
                case 23:
                    c8086a.m15704b(23, typedArray.getLayoutDimension(index, aVar.f14406e.f14455d));
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    c8086a.m15704b(24, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14430H));
                    break;
                case 27:
                    c8086a.m15704b(27, typedArray.getInt(index, aVar.f14406e.f14429G));
                    break;
                case 28:
                    c8086a.m15704b(28, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14431I));
                    break;
                case 31:
                    c8086a.m15704b(31, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14435M));
                    break;
                case 34:
                    c8086a.m15704b(34, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14432J));
                    break;
                case 37:
                    c8086a.m15703a(37, typedArray.getFloat(index, aVar.f14406e.f14491z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f14402a);
                    aVar.f14402a = resourceId;
                    c8086a.m15704b(38, resourceId);
                    break;
                case 39:
                    c8086a.m15703a(39, typedArray.getFloat(index, aVar.f14406e.f14445W));
                    break;
                case 40:
                    c8086a.m15703a(40, typedArray.getFloat(index, aVar.f14406e.f14444V));
                    break;
                case 41:
                    c8086a.m15704b(41, typedArray.getInt(index, aVar.f14406e.f14446X));
                    break;
                case 42:
                    c8086a.m15704b(42, typedArray.getInt(index, aVar.f14406e.f14447Y));
                    break;
                case 43:
                    c8086a.m15703a(43, typedArray.getFloat(index, aVar.f14404c.f14510d));
                    break;
                case 44:
                    c8086a.m15706d(44, true);
                    c8086a.m15703a(44, typedArray.getDimension(index, aVar.f14407f.f14526n));
                    break;
                case 45:
                    c8086a.m15703a(45, typedArray.getFloat(index, aVar.f14407f.f14515c));
                    break;
                case 46:
                    c8086a.m15703a(46, typedArray.getFloat(index, aVar.f14407f.f14516d));
                    break;
                case 47:
                    c8086a.m15703a(47, typedArray.getFloat(index, aVar.f14407f.f14517e));
                    break;
                case 48:
                    c8086a.m15703a(48, typedArray.getFloat(index, aVar.f14407f.f14518f));
                    break;
                case 49:
                    c8086a.m15703a(49, typedArray.getDimension(index, aVar.f14407f.f14519g));
                    break;
                case 50:
                    c8086a.m15703a(50, typedArray.getDimension(index, aVar.f14407f.f14520h));
                    break;
                case 51:
                    c8086a.m15703a(51, typedArray.getDimension(index, aVar.f14407f.f14522j));
                    break;
                case 52:
                    c8086a.m15703a(52, typedArray.getDimension(index, aVar.f14407f.f14523k));
                    break;
                case 53:
                    c8086a.m15703a(53, typedArray.getDimension(index, aVar.f14407f.f14524l));
                    break;
                case 54:
                    c8086a.m15704b(54, typedArray.getInt(index, aVar.f14406e.f14448Z));
                    break;
                case 55:
                    c8086a.m15704b(55, typedArray.getInt(index, aVar.f14406e.f14450a0));
                    break;
                case 56:
                    c8086a.m15704b(56, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14452b0));
                    break;
                case 57:
                    c8086a.m15704b(57, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14454c0));
                    break;
                case 58:
                    c8086a.m15704b(58, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14456d0));
                    break;
                case 59:
                    c8086a.m15704b(59, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14458e0));
                    break;
                case 60:
                    c8086a.m15703a(60, typedArray.getFloat(index, aVar.f14407f.f14514b));
                    break;
                case 62:
                    c8086a.m15704b(62, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14425C));
                    break;
                case 63:
                    c8086a.m15703a(63, typedArray.getFloat(index, aVar.f14406e.f14426D));
                    break;
                case 64:
                    c8086a.m15704b(64, m15686m(typedArray, index, aVar.f14405d.f14494b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c8086a.m15705c(65, typedArray.getString(index));
                    } else {
                        c8086a.m15705c(65, C7482a.f32537c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c8086a.m15704b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c8086a.m15703a(67, typedArray.getFloat(index, aVar.f14405d.f14501i));
                    break;
                case 68:
                    c8086a.m15703a(68, typedArray.getFloat(index, aVar.f14404c.f14511e));
                    break;
                case 69:
                    c8086a.m15703a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c8086a.m15703a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c8086a.m15704b(72, typedArray.getInt(index, aVar.f14406e.f14464h0));
                    break;
                case 73:
                    c8086a.m15704b(73, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14466i0));
                    break;
                case 74:
                    c8086a.m15705c(74, typedArray.getString(index));
                    break;
                case 75:
                    c8086a.m15706d(75, typedArray.getBoolean(index, aVar.f14406e.f14480p0));
                    break;
                case 76:
                    c8086a.m15704b(76, typedArray.getInt(index, aVar.f14405d.f14497e));
                    break;
                case 77:
                    c8086a.m15705c(77, typedArray.getString(index));
                    break;
                case 78:
                    c8086a.m15704b(78, typedArray.getInt(index, aVar.f14404c.f14509c));
                    break;
                case 79:
                    c8086a.m15703a(79, typedArray.getFloat(index, aVar.f14405d.f14499g));
                    break;
                case 80:
                    c8086a.m15706d(80, typedArray.getBoolean(index, aVar.f14406e.f14476n0));
                    break;
                case 81:
                    c8086a.m15706d(81, typedArray.getBoolean(index, aVar.f14406e.f14478o0));
                    break;
                case 82:
                    c8086a.m15704b(82, typedArray.getInteger(index, aVar.f14405d.f14495c));
                    break;
                case 83:
                    c8086a.m15704b(83, m15686m(typedArray, index, aVar.f14407f.f14521i));
                    break;
                case 84:
                    c8086a.m15704b(84, typedArray.getInteger(index, aVar.f14405d.f14503k));
                    break;
                case 85:
                    c8086a.m15703a(85, typedArray.getFloat(index, aVar.f14405d.f14502j));
                    break;
                case 86:
                    int i9 = typedArray.peekValue(index).type;
                    if (i9 == 1) {
                        aVar.f14405d.f14506n = typedArray.getResourceId(index, -1);
                        c8086a.m15704b(89, aVar.f14405d.f14506n);
                        c cVar = aVar.f14405d;
                        if (cVar.f14506n != -1) {
                            cVar.f14505m = -2;
                            c8086a.m15704b(88, -2);
                        }
                    } else if (i9 == 3) {
                        aVar.f14405d.f14504l = typedArray.getString(index);
                        c8086a.m15705c(90, aVar.f14405d.f14504l);
                        if (aVar.f14405d.f14504l.indexOf("/") > 0) {
                            aVar.f14405d.f14506n = typedArray.getResourceId(index, -1);
                            c8086a.m15704b(89, aVar.f14405d.f14506n);
                            aVar.f14405d.f14505m = -2;
                            c8086a.m15704b(88, -2);
                        } else {
                            aVar.f14405d.f14505m = -1;
                            c8086a.m15704b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f14405d;
                        cVar2.f14505m = typedArray.getInteger(index, cVar2.f14506n);
                        c8086a.m15704b(88, aVar.f14405d.f14505m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f14394h.get(index));
                    break;
                case 93:
                    c8086a.m15704b(93, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14436N));
                    break;
                case 94:
                    c8086a.m15704b(94, typedArray.getDimensionPixelSize(index, aVar.f14406e.f14443U));
                    break;
                case 95:
                    m15687n(c8086a, typedArray, index, 0);
                    break;
                case 96:
                    m15687n(c8086a, typedArray, index, 1);
                    break;
                case 97:
                    c8086a.m15704b(97, typedArray.getInt(index, aVar.f14406e.f14482q0));
                    break;
                case 98:
                    if (AbstractC7946b.f35219M) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f14402a);
                        aVar.f14402a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f14403b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f14403b = typedArray.getString(index);
                    } else {
                        aVar.f14402a = typedArray.getResourceId(index, aVar.f14402a);
                    }
                    break;
                case 99:
                    c8086a.m15706d(99, typedArray.getBoolean(index, aVar.f14406e.f14465i));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15692c(ConstraintLayout constraintLayout) {
        m15693d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: d */
    void m15693d(ConstraintLayout constraintLayout, boolean z8) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f14401f.keySet());
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            int id = childAt.getId();
            if (!this.f14401f.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + AbstractC7945a.m37274a(childAt));
            } else {
                if (this.f14400e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f14401f.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f14401f.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof C3446a) {
                                aVar.f14406e.f14468j0 = 1;
                                C3446a c3446a = (C3446a) childAt;
                                c3446a.setId(id);
                                c3446a.setType(aVar.f14406e.f14464h0);
                                c3446a.setMargin(aVar.f14406e.f14466i0);
                                c3446a.setAllowsGoneWidget(aVar.f14406e.f14480p0);
                                b bVar = aVar.f14406e;
                                int[] iArr = bVar.f14470k0;
                                if (iArr != null) {
                                    c3446a.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f14472l0;
                                    if (str != null) {
                                        bVar.f14470k0 = m15683h(c3446a, str);
                                        c3446a.setReferencedIds(aVar.f14406e.f14470k0);
                                    }
                                }
                            }
                            ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) childAt.getLayoutParams();
                            c3444b.m15653a();
                            aVar.m15701b(c3444b);
                            if (z8) {
                                C3447b.m15661c(childAt, aVar.f14408g);
                            }
                            childAt.setLayoutParams(c3444b);
                            d dVar = aVar.f14404c;
                            if (dVar.f14509c == 0) {
                                childAt.setVisibility(dVar.f14508b);
                            }
                            childAt.setAlpha(aVar.f14404c.f14510d);
                            childAt.setRotation(aVar.f14407f.f14514b);
                            childAt.setRotationX(aVar.f14407f.f14515c);
                            childAt.setRotationY(aVar.f14407f.f14516d);
                            childAt.setScaleX(aVar.f14407f.f14517e);
                            childAt.setScaleY(aVar.f14407f.f14518f);
                            e eVar = aVar.f14407f;
                            if (eVar.f14521i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f14407f.f14521i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f14519g)) {
                                    childAt.setPivotX(aVar.f14407f.f14519g);
                                }
                                if (!Float.isNaN(aVar.f14407f.f14520h)) {
                                    childAt.setPivotY(aVar.f14407f.f14520h);
                                }
                            }
                            childAt.setTranslationX(aVar.f14407f.f14522j);
                            childAt.setTranslationY(aVar.f14407f.f14523k);
                            childAt.setTranslationZ(aVar.f14407f.f14524l);
                            e eVar2 = aVar.f14407f;
                            if (eVar2.f14525m) {
                                childAt.setElevation(eVar2.f14526n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = (a) this.f14401f.get(num);
            if (aVar2 != null) {
                if (aVar2.f14406e.f14468j0 == 1) {
                    C3446a c3446a2 = new C3446a(constraintLayout.getContext());
                    c3446a2.setId(num.intValue());
                    b bVar2 = aVar2.f14406e;
                    int[] iArr2 = bVar2.f14470k0;
                    if (iArr2 != null) {
                        c3446a2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f14472l0;
                        if (str2 != null) {
                            bVar2.f14470k0 = m15683h(c3446a2, str2);
                            c3446a2.setReferencedIds(aVar2.f14406e.f14470k0);
                        }
                    }
                    c3446a2.setType(aVar2.f14406e.f14464h0);
                    c3446a2.setMargin(aVar2.f14406e.f14466i0);
                    ConstraintLayout.C3444b c3444bM15643m = constraintLayout.generateDefaultLayoutParams();
                    c3446a2.m15676o();
                    aVar2.m15701b(c3444bM15643m);
                    constraintLayout.addView(c3446a2, c3444bM15643m);
                }
                if (aVar2.f14406e.f14449a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.C3444b c3444bM15643m2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m15701b(c3444bM15643m2);
                    constraintLayout.addView(guideline, c3444bM15643m2);
                }
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = constraintLayout.getChildAt(i9);
            if (childAt2 instanceof AbstractC3448c) {
                ((AbstractC3448c) childAt2).mo15671f(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m15694e(Context context, int i8) {
        m15695f((ConstraintLayout) LayoutInflater.from(context).inflate(i8, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: f */
    public void m15695f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f14401f.clear();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f14400e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f14401f.containsKey(Integer.valueOf(id))) {
                this.f14401f.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f14401f.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.f14408g = C3447b.m15659a(this.f14399d, childAt);
                aVar.m15700d(id, c3444b);
                aVar.f14404c.f14508b = childAt.getVisibility();
                aVar.f14404c.f14510d = childAt.getAlpha();
                aVar.f14407f.f14514b = childAt.getRotation();
                aVar.f14407f.f14515c = childAt.getRotationX();
                aVar.f14407f.f14516d = childAt.getRotationY();
                aVar.f14407f.f14517e = childAt.getScaleX();
                aVar.f14407f.f14518f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f14407f;
                    eVar.f14519g = pivotX;
                    eVar.f14520h = pivotY;
                }
                aVar.f14407f.f14522j = childAt.getTranslationX();
                aVar.f14407f.f14523k = childAt.getTranslationY();
                aVar.f14407f.f14524l = childAt.getTranslationZ();
                e eVar2 = aVar.f14407f;
                if (eVar2.f14525m) {
                    eVar2.f14526n = childAt.getElevation();
                }
                if (childAt instanceof C3446a) {
                    C3446a c3446a = (C3446a) childAt;
                    aVar.f14406e.f14480p0 = c3446a.getAllowsGoneWidget();
                    aVar.f14406e.f14470k0 = c3446a.getReferencedIds();
                    aVar.f14406e.f14464h0 = c3446a.getType();
                    aVar.f14406e.f14466i0 = c3446a.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m15696g(int i8, int i9, int i10, float f9) {
        b bVar = m15685j(i8).f14406e;
        bVar.f14424B = i9;
        bVar.f14425C = i10;
        bVar.f14426D = f9;
    }

    /* JADX INFO: renamed from: k */
    public void m15697k(Context context, int i8) {
        XmlResourceParser xml = context.getResources().getXml(i8);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM15684i = m15684i(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM15684i.f14406e.f14449a = true;
                    }
                    this.f14401f.put(Integer.valueOf(aVarM15684i.f14402a), aVarM15684i);
                }
            }
        } catch (IOException e9) {
            Log.e("ConstraintSet", "Error parsing resource: " + i8, e9);
        } catch (XmlPullParserException e10) {
            Log.e("ConstraintSet", "Error parsing resource: " + i8, e10);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: l */
    public void m15698l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarM15684i = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarM15684i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM15684i.f14406e.m15708b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarM15684i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM15684i.f14405d.m15710b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarM15684i = m15684i(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarM15684i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM15684i.f14404c.m15712b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarM15684i == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM15684i.f14407f.m15714b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarM15684i = m15684i(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarM15684i.f14406e;
                                bVar.f14449a = true;
                                bVar.f14451b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarM15684i = m15684i(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarM15684i.f14406e.f14468j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarM15684i = m15684i(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarM15684i == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    C3447b.m15660b(context, xmlPullParser, aVarM15684i.f14408g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f14401f.put(Integer.valueOf(aVarM15684i.f14402a), aVarM15684i);
                    aVarM15684i = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e9) {
            Log.e("ConstraintSet", "Error parsing XML resource", e9);
        } catch (XmlPullParserException e10) {
            Log.e("ConstraintSet", "Error parsing XML resource", e10);
        }
    }
}
