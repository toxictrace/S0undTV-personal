package p446w1;

import java.util.List;
import p010B0.InterfaceC0157l;

/* JADX INFO: renamed from: w1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7668i {
    /* JADX INFO: renamed from: a */
    private static int m35336a(InterfaceC7670k interfaceC7670k, long j8) {
        if (j8 == -9223372036854775807L) {
            return 0;
        }
        int iMo1059b = interfaceC7670k.mo1059b(j8);
        if (iMo1059b == -1) {
            iMo1059b = interfaceC7670k.mo1062j();
        }
        return (iMo1059b <= 0 || interfaceC7670k.mo1060f(iMo1059b + (-1)) != j8) ? iMo1059b : iMo1059b - 1;
    }

    /* JADX INFO: renamed from: b */
    private static void m35337b(InterfaceC7670k interfaceC7670k, int i8, InterfaceC0157l interfaceC0157l) {
        long jMo1060f = interfaceC7670k.mo1060f(i8);
        List listMo1061i = interfaceC7670k.mo1061i(jMo1060f);
        if (listMo1061i.isEmpty()) {
            return;
        }
        if (i8 == interfaceC7670k.mo1062j() - 1) {
            throw new IllegalStateException();
        }
        long jMo1060f2 = interfaceC7670k.mo1060f(i8 + 1) - interfaceC7670k.mo1060f(i8);
        if (jMo1060f2 > 0) {
            interfaceC0157l.accept(new C7664e(listMo1061i, jMo1060f, jMo1060f2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX INFO: renamed from: c */
    public static void m35338c(InterfaceC7670k interfaceC7670k, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        boolean z8;
        int iM35336a = m35336a(interfaceC7670k, bVar.f32966a);
        if (bVar.f32966a == -9223372036854775807L || iM35336a >= interfaceC7670k.mo1062j()) {
            z8 = false;
        } else {
            List listMo1061i = interfaceC7670k.mo1061i(bVar.f32966a);
            long jMo1060f = interfaceC7670k.mo1060f(iM35336a);
            if (listMo1061i.isEmpty()) {
                z8 = false;
            } else {
                long j8 = bVar.f32966a;
                if (j8 < jMo1060f) {
                    interfaceC0157l.accept(new C7664e(listMo1061i, j8, jMo1060f - j8));
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
        }
        for (int i8 = iM35336a; i8 < interfaceC7670k.mo1062j(); i8++) {
            m35337b(interfaceC7670k, i8, interfaceC0157l);
        }
        if (bVar.f32967b) {
            if (z8) {
                iM35336a--;
            }
            for (int i9 = 0; i9 < iM35336a; i9++) {
                m35337b(interfaceC7670k, i9, interfaceC0157l);
            }
            if (z8) {
                interfaceC0157l.accept(new C7664e(interfaceC7670k.mo1061i(bVar.f32966a), interfaceC7670k.mo1060f(iM35336a), bVar.f32966a - interfaceC7670k.mo1060f(iM35336a)));
            }
        }
    }
}
