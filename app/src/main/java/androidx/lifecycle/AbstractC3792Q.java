package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3792Q {

    /* JADX INFO: renamed from: a */
    private static final List f17247a = AbstractC2370p.m11039m(Application.class, C3784I.class);

    /* JADX INFO: renamed from: b */
    private static final List f17248b = AbstractC2370p.m11030d(C3784I.class);

    /* JADX INFO: renamed from: c */
    public static final Constructor m18949c(Class cls, List list) {
        AbstractC6232n.m31003e(cls, "modelClass");
        AbstractC6232n.m31003e(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC6232n.m31002d(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC6232n.m31002d(parameterTypes, "getParameterTypes(...)");
            List listT = AbstractC2364j.m11020T(parameterTypes);
            if (AbstractC6232n.m30999a(list, listT)) {
                AbstractC6232n.m31001c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == listT.size() && listT.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC3795U m18950d(Class cls, Constructor constructor, Object... objArr) {
        AbstractC6232n.m31003e(cls, "modelClass");
        AbstractC6232n.m31003e(constructor, "constructor");
        AbstractC6232n.m31003e(objArr, "params");
        try {
            return (AbstractC3795U) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Failed to access " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e11.getCause());
        }
    }
}
