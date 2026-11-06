package p320i2;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6333o {

    /* JADX INFO: renamed from: a */
    private static final String f28155a;

    static {
        String strM31331i = AbstractC6340v.m31331i("InputMerger");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"InputMerger\")");
        f28155a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC6331m m31315a(String str) {
        AbstractC6232n.m31003e(str, "className");
        try {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            AbstractC6232n.m31001c(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (AbstractC6331m) objNewInstance;
        } catch (Exception e9) {
            AbstractC6340v.m31329e().mo31335d(f28155a, "Trouble instantiating " + str, e9);
            return null;
        }
    }
}
