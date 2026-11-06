package p200W1;

import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2671g {
    /* JADX INFO: renamed from: a */
    public static final Object m12606a(Class cls, String str) {
        String name;
        String str2;
        AbstractC6232n.m31003e(cls, "klass");
        AbstractC6232n.m31003e(str, "suffix");
        Package r8 = cls.getPackage();
        if (r8 == null || (name = r8.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        AbstractC6232n.m31000b(canonicalName);
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            AbstractC6232n.m31002d(canonicalName, "substring(...)");
        }
        String str3 = AbstractC6817n.m32628I(canonicalName, '.', '_', false, 4, null) + str;
        try {
            if (name.length() == 0) {
                str2 = str3;
            } else {
                str2 = name + '.' + str3;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            AbstractC6232n.m31001c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            return cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist. Is Room annotation processor correctly configured?", e9);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName(), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName(), e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m12607b(Class cls, String str, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str = "_Impl";
        }
        return m12606a(cls, str);
    }
}
