package p045F;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: F.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0439d {

    /* JADX INFO: renamed from: a */
    private final Shader f1787a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f1788b;

    /* JADX INFO: renamed from: c */
    private int f1789c;

    private C0439d(Shader shader, ColorStateList colorStateList, int i8) {
        this.f1787a = shader;
        this.f1788b = colorStateList;
        this.f1789c = i8;
    }

    /* JADX INFO: renamed from: a */
    private static C0439d m2019a(Resources resources, int i8, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i8);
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
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m2022d(AbstractC0444i.m2055b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m2021c(AbstractC0438c.m2012b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* JADX INFO: renamed from: b */
    static C0439d m2020b(int i8) {
        return new C0439d(null, null, i8);
    }

    /* JADX INFO: renamed from: c */
    static C0439d m2021c(ColorStateList colorStateList) {
        return new C0439d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: d */
    static C0439d m2022d(Shader shader) {
        return new C0439d(shader, null, 0);
    }

    /* JADX INFO: renamed from: g */
    public static C0439d m2023g(Resources resources, int i8, Resources.Theme theme) {
        try {
            return m2019a(resources, i8, theme);
        } catch (Exception e9) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m2024e() {
        return this.f1789c;
    }

    /* JADX INFO: renamed from: f */
    public Shader m2025f() {
        return this.f1787a;
    }

    /* JADX INFO: renamed from: h */
    public boolean m2026h() {
        return this.f1787a != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m2027i() {
        ColorStateList colorStateList;
        return this.f1787a == null && (colorStateList = this.f1788b) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public boolean m2028j(int[] iArr) {
        if (!m2027i()) {
            return false;
        }
        ColorStateList colorStateList = this.f1788b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f1789c) {
            return false;
        }
        this.f1789c = colorForState;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public void m2029k(int i8) {
        this.f1789c = i8;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2030l() {
        return m2026h() || this.f1789c != 0;
    }
}
