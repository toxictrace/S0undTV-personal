package p454x0;

import androidx.lifecycle.AbstractC3795U;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7752c {

    /* JADX INFO: renamed from: a */
    public static final C7752c f33550a = new C7752c();

    private C7752c() {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC3795U m35920a(Class cls) throws InvocationTargetException {
        AbstractC6232n.m31003e(cls, "modelClass");
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                AbstractC6232n.m31000b(objNewInstance);
                return (AbstractC3795U) objNewInstance;
            } catch (IllegalAccessException e9) {
                throw new RuntimeException("Cannot create an instance of " + cls, e9);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            }
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        }
    }
}
