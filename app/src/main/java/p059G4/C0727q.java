package p059G4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: G4.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0727q {

    /* JADX INFO: renamed from: a */
    int f3141a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0714d f3142b;

    /* JADX INFO: renamed from: c */
    int[][] f3143c = new int[10][];

    /* JADX INFO: renamed from: d */
    InterfaceC0714d[] f3144d = new InterfaceC0714d[10];

    /* JADX INFO: renamed from: a */
    private void m3402a(int[] iArr, InterfaceC0714d interfaceC0714d) {
        int i8 = this.f3141a;
        if (i8 == 0 || iArr.length == 0) {
            this.f3142b = interfaceC0714d;
        }
        if (i8 >= this.f3143c.length) {
            m3405f(i8, i8 + 10);
        }
        int[][] iArr2 = this.f3143c;
        int i9 = this.f3141a;
        iArr2[i9] = iArr;
        this.f3144d[i9] = interfaceC0714d;
        this.f3141a = i9 + 1;
    }

    /* JADX INFO: renamed from: b */
    public static C0727q m3403b(InterfaceC0714d interfaceC0714d) {
        C0727q c0727q = new C0727q();
        c0727q.m3402a(StateSet.WILD_CARD, interfaceC0714d);
        return c0727q;
    }

    /* JADX INFO: renamed from: c */
    public static C0727q m3404c(Context context, TypedArray typedArray, int i8, InterfaceC0714d interfaceC0714d) {
        int next;
        int resourceId = typedArray.getResourceId(i8, 0);
        if (resourceId == 0) {
            return m3403b(C0723m.m3288u(typedArray, i8, interfaceC0714d));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return m3403b(C0723m.m3288u(typedArray, i8, interfaceC0714d));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C0727q c0727q = new C0727q();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    c0727q.m3407i(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c0727q;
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
            return m3403b(interfaceC0714d);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m3405f(int i8, int i9) {
        int[][] iArr = new int[i9][];
        System.arraycopy(this.f3143c, 0, iArr, 0, i8);
        this.f3143c = iArr;
        InterfaceC0714d[] interfaceC0714dArr = new InterfaceC0714d[i9];
        System.arraycopy(this.f3144d, 0, interfaceC0714dArr, 0, i8);
        this.f3144d = interfaceC0714dArr;
    }

    /* JADX INFO: renamed from: g */
    private int m3406g(int[] iArr) {
        int[][] iArr2 = this.f3143c;
        for (int i8 = 0; i8 < this.f3141a; i8++) {
            if (StateSet.stateSetMatches(iArr2[i8], iArr)) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    private void m3407i(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC6960j.f30598x3) : theme.obtainStyledAttributes(attributeSet, AbstractC6960j.f30598x3, 0, 0);
                InterfaceC0714d interfaceC0714dM3288u = C0723m.m3288u(typedArrayObtainAttributes, AbstractC6960j.f30292D3, new C0711a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i8 = 0;
                for (int i9 = 0; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != AbstractC6951a.f30075f) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                m3402a(StateSet.trimStateSet(iArr, i8), interfaceC0714dM3288u);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0714d m3408d(int[] iArr) {
        int iM3406g = m3406g(iArr);
        if (iM3406g < 0) {
            iM3406g = m3406g(StateSet.WILD_CARD);
        }
        return iM3406g < 0 ? this.f3142b : this.f3144d[iM3406g];
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC0714d m3409e() {
        return this.f3142b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m3410h() {
        return this.f3141a > 1;
    }
}
