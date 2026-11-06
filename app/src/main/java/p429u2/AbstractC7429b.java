package p429u2;

import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p402r2.AbstractC7126z;
import p402r2.C7109i;
import p402r2.C7123w;
import p402r2.InterfaceC7098C;
import p402r2.InterfaceC7111k;
import p402r2.InterfaceC7116p;

/* JADX INFO: renamed from: u2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7429b {

    /* JADX INFO: renamed from: a */
    private static final String f32240a;

    static {
        String strM31331i = AbstractC6340v.m31331i("DiagnosticsWrkr");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f32240a = strM31331i;
    }

    /* JADX INFO: renamed from: c */
    private static final String m34990c(C7123w c7123w, String str, Integer num, String str2) {
        return '\n' + c7123w.f31015a + "\t " + c7123w.f31017c + "\t " + num + "\t " + c7123w.f31016b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final String m34991d(InterfaceC7116p interfaceC7116p, InterfaceC7098C interfaceC7098C, InterfaceC7111k interfaceC7111k, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7123w c7123w = (C7123w) it.next();
            C7109i c7109iMo33532c = interfaceC7111k.mo33532c(AbstractC7126z.m33605a(c7123w));
            sb.append(m34990c(c7123w, AbstractC2370p.m11073U(interfaceC7116p.mo33545b(c7123w.f31015a), ",", null, null, 0, null, null, 62, null), c7109iMo33532c != null ? Integer.valueOf(c7109iMo33532c.f30990c) : null, AbstractC2370p.m11073U(interfaceC7098C.mo33494a(c7123w.f31015a), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
