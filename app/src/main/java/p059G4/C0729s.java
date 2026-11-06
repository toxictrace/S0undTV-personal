package p059G4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: G4.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0729s {

    /* JADX INFO: renamed from: a */
    int f3161a;

    /* JADX INFO: renamed from: b */
    private a f3162b;

    /* JADX INFO: renamed from: c */
    int[][] f3163c = new int[10][];

    /* JADX INFO: renamed from: d */
    a[] f3164d = new a[10];

    /* JADX INFO: renamed from: G4.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public b f3165a;

        a(b bVar) {
            this.f3165a = bVar;
        }
    }

    /* JADX INFO: renamed from: G4.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        c f3166a;

        /* JADX INFO: renamed from: b */
        float f3167b;

        b(c cVar, float f9) {
            this.f3166a = cVar;
            this.f3167b = f9;
        }

        /* JADX INFO: renamed from: a */
        public int m3439a(int i8) {
            c cVar = this.f3166a;
            if (cVar == c.PERCENT) {
                return (int) (this.f3167b * i8);
            }
            if (cVar == c.PIXELS) {
                return (int) this.f3167b;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: G4.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        PERCENT,
        PIXELS
    }

    /* JADX INFO: renamed from: a */
    private void m3431a(int[] iArr, a aVar) {
        int i8 = this.f3161a;
        if (i8 == 0 || iArr.length == 0) {
            this.f3162b = aVar;
        }
        if (i8 >= this.f3163c.length) {
            m3434f(i8, i8 + 10);
        }
        int[][] iArr2 = this.f3163c;
        int i9 = this.f3161a;
        iArr2[i9] = iArr;
        this.f3164d[i9] = aVar;
        this.f3161a = i9 + 1;
    }

    /* JADX INFO: renamed from: b */
    public static C0729s m3432b(Context context, TypedArray typedArray, int i8) {
        int next;
        int resourceId = typedArray.getResourceId(i8, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C0729s c0729s = new C0729s();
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
                    c0729s.m3436h(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c0729s;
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
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private b m3433d(TypedArray typedArray, int i8, b bVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i8);
        if (typedValuePeekValue != null) {
            int i9 = typedValuePeekValue.type;
            if (i9 == 5) {
                return new b(c.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i9 == 6) {
                return new b(c.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: f */
    private void m3434f(int i8, int i9) {
        int[][] iArr = new int[i9][];
        System.arraycopy(this.f3163c, 0, iArr, 0, i8);
        this.f3163c = iArr;
        a[] aVarArr = new a[i9];
        System.arraycopy(this.f3164d, 0, aVarArr, 0, i8);
        this.f3164d = aVarArr;
    }

    /* JADX INFO: renamed from: g */
    private int m3435g(int[] iArr) {
        int[][] iArr2 = this.f3163c;
        for (int i8 = 0; i8 < this.f3161a; i8++) {
            if (StateSet.stateSetMatches(iArr2[i8], iArr)) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private void m3436h(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC6960j.f30452c4) : theme.obtainStyledAttributes(attributeSet, AbstractC6960j.f30452c4, 0, 0);
                b bVarM3433d = m3433d(typedArrayObtainAttributes, AbstractC6960j.f30459d4, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i8 = 0;
                for (int i9 = 0; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != AbstractC6951a.f30069K) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                m3431a(StateSet.trimStateSet(iArr, i8), new a(bVarM3433d));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public int m3437c(int i8) {
        float fMax;
        int i9 = -i8;
        for (int i10 = 0; i10 < this.f3161a; i10++) {
            b bVar = this.f3164d[i10].f3165a;
            c cVar = bVar.f3166a;
            if (cVar == c.PIXELS) {
                fMax = Math.max(i9, bVar.f3167b);
            } else {
                if (cVar == c.PERCENT) {
                    fMax = Math.max(i9, i8 * bVar.f3167b);
                }
            }
            i9 = (int) fMax;
        }
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public a m3438e(int[] iArr) {
        int iM3435g = m3435g(iArr);
        if (iM3435g < 0) {
            iM3435g = m3435g(StateSet.WILD_CARD);
        }
        return iM3435g < 0 ? this.f3162b : this.f3164d[iM3435g];
    }
}
