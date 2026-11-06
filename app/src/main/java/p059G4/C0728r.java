package p059G4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: G4.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0728r implements InterfaceC0722l {

    /* JADX INFO: renamed from: a */
    final int f3145a;

    /* JADX INFO: renamed from: b */
    final C0723m f3146b;

    /* JADX INFO: renamed from: c */
    final int[][] f3147c;

    /* JADX INFO: renamed from: d */
    final C0723m[] f3148d;

    /* JADX INFO: renamed from: e */
    final C0727q f3149e;

    /* JADX INFO: renamed from: f */
    final C0727q f3150f;

    /* JADX INFO: renamed from: g */
    final C0727q f3151g;

    /* JADX INFO: renamed from: h */
    final C0727q f3152h;

    /* JADX INFO: renamed from: G4.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f3153a;

        /* JADX INFO: renamed from: b */
        private C0723m f3154b;

        /* JADX INFO: renamed from: c */
        private int[][] f3155c;

        /* JADX INFO: renamed from: d */
        private C0723m[] f3156d;

        /* JADX INFO: renamed from: e */
        private C0727q f3157e;

        /* JADX INFO: renamed from: f */
        private C0727q f3158f;

        /* JADX INFO: renamed from: g */
        private C0727q f3159g;

        /* JADX INFO: renamed from: h */
        private C0727q f3160h;

        /* JADX INFO: renamed from: k */
        private void m3426k(int i8, int i9) {
            int[][] iArr = new int[i9][];
            System.arraycopy(this.f3155c, 0, iArr, 0, i8);
            this.f3155c = iArr;
            C0723m[] c0723mArr = new C0723m[i9];
            System.arraycopy(this.f3156d, 0, c0723mArr, 0, i8);
            this.f3156d = c0723mArr;
        }

        /* JADX INFO: renamed from: l */
        private void m3427l() {
            this.f3154b = new C0723m();
            this.f3155c = new int[10][];
            this.f3156d = new C0723m[10];
        }

        /* JADX INFO: renamed from: i */
        public b m3428i(int[] iArr, C0723m c0723m) {
            int i8 = this.f3153a;
            if (i8 == 0 || iArr.length == 0) {
                this.f3154b = c0723m;
            }
            if (i8 >= this.f3155c.length) {
                m3426k(i8, i8 + 10);
            }
            int[][] iArr2 = this.f3155c;
            int i9 = this.f3153a;
            iArr2[i9] = iArr;
            this.f3156d[i9] = c0723m;
            this.f3153a = i9 + 1;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public C0728r m3429j() {
            if (this.f3153a == 0) {
                return null;
            }
            return new C0728r(this);
        }

        /* JADX INFO: renamed from: m */
        public b m3430m(C0727q c0727q, int i8) {
            if (C0723m.m3287o(i8, 1)) {
                this.f3157e = c0727q;
            }
            if (C0723m.m3287o(i8, 2)) {
                this.f3158f = c0727q;
            }
            if (C0723m.m3287o(i8, 4)) {
                this.f3159g = c0727q;
            }
            if (C0723m.m3287o(i8, 8)) {
                this.f3160h = c0727q;
            }
            return this;
        }

        public b(C0728r c0728r) {
            int i8 = c0728r.f3145a;
            this.f3153a = i8;
            this.f3154b = c0728r.f3146b;
            int[][] iArr = c0728r.f3147c;
            int[][] iArr2 = new int[iArr.length][];
            this.f3155c = iArr2;
            this.f3156d = new C0723m[c0728r.f3148d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            System.arraycopy(c0728r.f3148d, 0, this.f3156d, 0, this.f3153a);
            this.f3157e = c0728r.f3149e;
            this.f3158f = c0728r.f3150f;
            this.f3159g = c0728r.f3151g;
            this.f3160h = c0728r.f3152h;
        }

        public b(C0723m c0723m) {
            m3427l();
            m3428i(StateSet.WILD_CARD, c0723m);
        }

        private b(Context context, int i8) {
            int next;
            m3427l();
            try {
                XmlResourceParser xml = context.getResources().getXml(i8);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            C0728r.m3414j(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
                } catch (Throwable th) {
                    if (xml != null) {
                        try {
                            xml.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                m3427l();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static C0728r m3412g(Context context, TypedArray typedArray, int i8) {
        int resourceId = typedArray.getResourceId(i8, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).m3429j();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private int m3413i(int[] iArr) {
        int[][] iArr2 = this.f3147c;
        for (int i8 = 0; i8 < this.f3145a; i8++) {
            if (StateSet.stateSetMatches(iArr2[i8], iArr)) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static void m3414j(b bVar, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC6960j.f30376Q2) : theme.obtainStyledAttributes(attributeSet, AbstractC6960j.f30376Q2, 0, 0);
                C0723m c0723mM3326m = C0723m.m3279g(context, typedArrayObtainAttributes.getResourceId(AbstractC6960j.f30382R2, 0), typedArrayObtainAttributes.getResourceId(AbstractC6960j.f30388S2, 0)).m3326m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i8 = 0;
                for (int i9 = 0; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != AbstractC6951a.f30065G && attributeNameResource != AbstractC6951a.f30066H) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                bVar.m3428i(StateSet.trimStateSet(iArr, i8), c0723mM3326m);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m3415k(int i8) {
        int i9 = i8 & 5;
        return ((i8 & 10) >> 1) | (i9 << 1);
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: a */
    public C0723m mo3273a(float f9) {
        return mo3276d().mo3273a(f9);
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: b */
    public C0723m mo3274b(int[] iArr) {
        int iM3413i = m3413i(iArr);
        if (iM3413i < 0) {
            iM3413i = m3413i(StateSet.WILD_CARD);
        }
        if (this.f3149e == null && this.f3150f == null && this.f3151g == null && this.f3152h == null) {
            return this.f3148d[iM3413i];
        }
        C0723m.b bVarM3293E = this.f3148d[iM3413i].m3293E();
        C0727q c0727q = this.f3149e;
        if (c0727q != null) {
            bVarM3293E.m3321D(c0727q.m3408d(iArr));
        }
        C0727q c0727q2 = this.f3150f;
        if (c0727q2 != null) {
            bVarM3293E.m3325H(c0727q2.m3408d(iArr));
        }
        C0727q c0727q3 = this.f3151g;
        if (c0727q3 != null) {
            bVarM3293E.m3334v(c0727q3.m3408d(iArr));
        }
        C0727q c0727q4 = this.f3152h;
        if (c0727q4 != null) {
            bVarM3293E.m3338z(c0727q4.m3408d(iArr));
        }
        return bVarM3293E.m3326m();
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: c */
    public C0723m mo3275c(InterfaceC0714d interfaceC0714d) {
        return mo3276d().mo3275c(interfaceC0714d);
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: d */
    public C0723m mo3276d() {
        return m3416h(true);
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: e */
    public boolean mo3277e() {
        C0727q c0727q;
        C0727q c0727q2;
        C0727q c0727q3;
        C0727q c0727q4;
        return this.f3145a > 1 || ((c0727q = this.f3149e) != null && c0727q.m3410h()) || (((c0727q2 = this.f3150f) != null && c0727q2.m3410h()) || (((c0727q3 = this.f3151g) != null && c0727q3.m3410h()) || ((c0727q4 = this.f3152h) != null && c0727q4.m3410h())));
    }

    /* JADX INFO: renamed from: h */
    public C0723m m3416h(boolean z8) {
        if (!z8 || (this.f3149e == null && this.f3150f == null && this.f3151g == null && this.f3152h == null)) {
            return this.f3146b;
        }
        C0723m.b bVarM3293E = this.f3146b.m3293E();
        C0727q c0727q = this.f3149e;
        if (c0727q != null) {
            bVarM3293E.m3321D(c0727q.m3409e());
        }
        C0727q c0727q2 = this.f3150f;
        if (c0727q2 != null) {
            bVarM3293E.m3325H(c0727q2.m3409e());
        }
        C0727q c0727q3 = this.f3151g;
        if (c0727q3 != null) {
            bVarM3293E.m3334v(c0727q3.m3409e());
        }
        C0727q c0727q4 = this.f3152h;
        if (c0727q4 != null) {
            bVarM3293E.m3338z(c0727q4.m3409e());
        }
        return bVarM3293E.m3326m();
    }

    /* JADX INFO: renamed from: l */
    public b m3417l() {
        return new b(this);
    }

    private C0728r(b bVar) {
        this.f3145a = bVar.f3153a;
        this.f3146b = bVar.f3154b;
        this.f3147c = bVar.f3155c;
        this.f3148d = bVar.f3156d;
        this.f3149e = bVar.f3157e;
        this.f3150f = bVar.f3158f;
        this.f3151g = bVar.f3159g;
        this.f3152h = bVar.f3160h;
    }
}
