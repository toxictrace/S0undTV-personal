package p039E2;

import com.airbnb.lottie.C4414o;
import java.util.Arrays;
import java.util.List;
import p048F2.AbstractC0474b;
import p447w2.C7698i;
import p465y2.C7896d;
import p465y2.InterfaceC7895c;

/* JADX INFO: renamed from: E2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0391q implements InterfaceC0377c {

    /* JADX INFO: renamed from: a */
    private final String f1579a;

    /* JADX INFO: renamed from: b */
    private final List f1580b;

    /* JADX INFO: renamed from: c */
    private final boolean f1581c;

    public C0391q(String str, List list, boolean z8) {
        this.f1579a = str;
        this.f1580b = list;
        this.f1581c = z8;
    }

    @Override // p039E2.InterfaceC0377c
    /* JADX INFO: renamed from: a */
    public InterfaceC7895c mo1306a(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b) {
        return new C7896d(c4414o, abstractC0474b, this, c7698i);
    }

    /* JADX INFO: renamed from: b */
    public List m1753b() {
        return this.f1580b;
    }

    /* JADX INFO: renamed from: c */
    public String m1754c() {
        return this.f1579a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m1755d() {
        return this.f1581c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f1579a + "' Shapes: " + Arrays.toString(this.f1580b.toArray()) + '}';
    }
}
