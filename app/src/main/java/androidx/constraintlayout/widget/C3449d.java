package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3449d {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f14378a;

    /* JADX INFO: renamed from: b */
    int f14379b = -1;

    /* JADX INFO: renamed from: c */
    int f14380c = -1;

    /* JADX INFO: renamed from: d */
    private SparseArray f14381d = new SparseArray();

    /* JADX INFO: renamed from: e */
    private SparseArray f14382e = new SparseArray();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f14383a;

        /* JADX INFO: renamed from: b */
        ArrayList f14384b = new ArrayList();

        /* JADX INFO: renamed from: c */
        int f14385c;

        /* JADX INFO: renamed from: d */
        C3450e f14386d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f14385c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC3453h.f14542B6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14550C6) {
                    this.f14383a = typedArrayObtainStyledAttributes.getResourceId(index, this.f14383a);
                } else if (index == AbstractC3453h.f14558D6) {
                    this.f14385c = typedArrayObtainStyledAttributes.getResourceId(index, this.f14385c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f14385c);
                    context.getResources().getResourceName(this.f14385c);
                    if ("layout".equals(resourceTypeName)) {
                        C3450e c3450e = new C3450e();
                        this.f14386d = c3450e;
                        c3450e.m15694e(context, this.f14385c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        void m15680a(b bVar) {
            this.f14384b.add(bVar);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        float f14387a;

        /* JADX INFO: renamed from: b */
        float f14388b;

        /* JADX INFO: renamed from: c */
        float f14389c;

        /* JADX INFO: renamed from: d */
        float f14390d;

        /* JADX INFO: renamed from: e */
        int f14391e;

        /* JADX INFO: renamed from: f */
        C3450e f14392f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f14387a = Float.NaN;
            this.f14388b = Float.NaN;
            this.f14389c = Float.NaN;
            this.f14390d = Float.NaN;
            this.f14391e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC3453h.f14694U6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14702V6) {
                    this.f14391e = typedArrayObtainStyledAttributes.getResourceId(index, this.f14391e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f14391e);
                    context.getResources().getResourceName(this.f14391e);
                    if ("layout".equals(resourceTypeName)) {
                        C3450e c3450e = new C3450e();
                        this.f14392f = c3450e;
                        c3450e.m15694e(context, this.f14391e);
                    }
                } else if (index == AbstractC3453h.f14710W6) {
                    this.f14390d = typedArrayObtainStyledAttributes.getDimension(index, this.f14390d);
                } else if (index == AbstractC3453h.f14718X6) {
                    this.f14388b = typedArrayObtainStyledAttributes.getDimension(index, this.f14388b);
                } else if (index == AbstractC3453h.f14726Y6) {
                    this.f14389c = typedArrayObtainStyledAttributes.getDimension(index, this.f14389c);
                } else if (index == AbstractC3453h.f14734Z6) {
                    this.f14387a = typedArrayObtainStyledAttributes.getDimension(index, this.f14387a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    C3449d(Context context, ConstraintLayout constraintLayout, int i8) {
        this.f14378a = constraintLayout;
        m15677a(context, i8);
    }

    /* JADX INFO: renamed from: a */
    private void m15677a(Context context, int i8) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i8);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m15678b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                a aVar2 = new a(context, xml);
                                this.f14381d.put(aVar2.f14383a, aVar2);
                                aVar = aVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.m15680a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e9) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i8, e9);
        } catch (XmlPullParserException e10) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i8, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15678b(Context context, XmlPullParser xmlPullParser) {
        C3450e c3450e = new C3450e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeName = xmlPullParser.getAttributeName(i8);
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c3450e.m15698l(context, xmlPullParser);
                this.f14382e.put(identifier, c3450e);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15679c(AbstractC3451f abstractC3451f) {
    }
}
