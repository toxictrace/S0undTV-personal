package p105L5;

import com.google.gson.AbstractC5655g;
import com.google.gson.C5656h;
import com.google.gson.C5657i;
import com.google.gson.C5679n;
import com.google.gson.internal.bind.AbstractC5670m;
import java.io.EOFException;
import java.io.IOException;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.C1806d;

/* JADX INFO: renamed from: L5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1563n {
    /* JADX INFO: renamed from: a */
    public static AbstractC5655g m7369a(C1803a c1803a) {
        boolean z8;
        try {
            try {
                c1803a.mo8611S0();
                z8 = false;
                try {
                    return (AbstractC5655g) AbstractC5670m.f24647V.mo7334b(c1803a);
                } catch (EOFException e9) {
                    e = e9;
                    if (z8) {
                        return C5657i.f24555n;
                    }
                    throw new C5679n(e);
                }
            } catch (EOFException e10) {
                e = e10;
                z8 = true;
            }
        } catch (C1806d e11) {
            throw new C5679n(e11);
        } catch (IOException e12) {
            throw new C5656h(e12);
        } catch (NumberFormatException e13) {
            throw new C5679n(e13);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7370b(AbstractC5655g abstractC5655g, C1805c c1805c) {
        AbstractC5670m.f24647V.mo7335d(c1805c, abstractC5655g);
    }
}
