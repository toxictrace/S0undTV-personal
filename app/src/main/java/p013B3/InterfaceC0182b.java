package p013B3;

import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import java.util.List;
import p049F3.C0484c;
import p448w3.C7720e;
import p448w3.C7724i;
import p457x3.AbstractC7772h;
import p457x3.C7773i;
import p466y3.InterfaceC7920g;

/* JADX INFO: renamed from: B3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0182b {

    /* JADX INFO: renamed from: B3.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ C7773i m703a(InterfaceC0182b interfaceC0182b, float f9, float f10, AbstractC7772h.a aVar, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEntryForXValue");
            }
            if ((i8 & 2) != 0) {
                f10 = Float.NaN;
            }
            if ((i8 & 4) != 0) {
                aVar = AbstractC7772h.a.CLOSEST;
            }
            return interfaceC0182b.mo692e0(f9, f10, aVar);
        }
    }

    /* JADX INFO: renamed from: A */
    boolean mo668A();

    /* JADX INFO: renamed from: B */
    float mo669B();

    /* JADX INFO: renamed from: C */
    C7773i mo670C(int i8);

    /* JADX INFO: renamed from: F */
    float mo671F();

    /* JADX INFO: renamed from: H */
    int mo672H(int i8);

    /* JADX INFO: renamed from: J */
    Typeface mo673J();

    /* JADX INFO: renamed from: K */
    int mo674K(int i8);

    /* JADX INFO: renamed from: M */
    List mo675M();

    /* JADX INFO: renamed from: N */
    boolean mo676N(C7773i c7773i);

    /* JADX INFO: renamed from: O */
    void mo677O(float f9, float f10);

    /* JADX INFO: renamed from: P */
    List mo678P(float f9);

    /* JADX INFO: renamed from: Q */
    float mo679Q();

    /* JADX INFO: renamed from: R */
    boolean mo680R();

    /* JADX INFO: renamed from: S */
    void mo681S(InterfaceC7920g interfaceC7920g);

    /* JADX INFO: renamed from: U */
    boolean mo682U();

    /* JADX INFO: renamed from: V */
    C7724i.a mo683V();

    /* JADX INFO: renamed from: W */
    boolean mo684W(int i8);

    /* JADX INFO: renamed from: X */
    int mo685X();

    /* JADX INFO: renamed from: Y */
    C0484c mo686Y();

    /* JADX INFO: renamed from: Z */
    int mo687Z();

    /* JADX INFO: renamed from: b */
    int mo688b(float f9, float f10, AbstractC7772h.a aVar);

    /* JADX INFO: renamed from: b0 */
    boolean mo689b0(C7773i c7773i);

    /* JADX INFO: renamed from: c0 */
    boolean mo690c0();

    /* JADX INFO: renamed from: d */
    int mo691d(C7773i c7773i);

    /* JADX INFO: renamed from: e0 */
    C7773i mo692e0(float f9, float f10, AbstractC7772h.a aVar);

    /* JADX INFO: renamed from: h0 */
    void mo693h0(String str);

    /* JADX INFO: renamed from: i */
    float mo694i();

    boolean isVisible();

    /* JADX INFO: renamed from: k */
    float mo695k();

    /* JADX INFO: renamed from: m */
    DashPathEffect mo696m();

    /* JADX INFO: renamed from: p */
    boolean mo697p();

    /* JADX INFO: renamed from: q */
    C7720e.b mo698q();

    /* JADX INFO: renamed from: s */
    String mo699s();

    /* JADX INFO: renamed from: u */
    float mo700u();

    /* JADX INFO: renamed from: y */
    float mo701y();

    /* JADX INFO: renamed from: z */
    InterfaceC7920g mo702z();
}
