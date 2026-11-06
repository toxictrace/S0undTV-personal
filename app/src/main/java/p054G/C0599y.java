package p054G;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: G.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0599y extends C0598x {
    @Override // p054G.C0598x
    /* JADX INFO: renamed from: j */
    protected Typeface mo2789j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f2467g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f2473m.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    @Override // p054G.C0598x
    /* JADX INFO: renamed from: v */
    protected Method mo2793v(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
