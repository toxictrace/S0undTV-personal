package p098K7;

import java.text.Normalizer;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: K7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1488i {
    /* JADX INFO: renamed from: a */
    public static final String m6911a(String str) {
        AbstractC6232n.m31003e(str, "string");
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        AbstractC6232n.m31002d(strNormalize, "normalize(...)");
        return strNormalize;
    }
}
