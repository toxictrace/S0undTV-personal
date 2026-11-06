package p292f4;

import android.os.IBinder;
import java.lang.reflect.Field;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: f4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6072b extends InterfaceC6071a.a {

    /* JADX INFO: renamed from: d */
    private final Object f27210d;

    private BinderC6072b(Object obj) {
        this.f27210d = obj;
    }

    /* JADX INFO: renamed from: c0 */
    public static InterfaceC6071a m30588c0(Object obj) {
        return new BinderC6072b(obj);
    }

    /* JADX INFO: renamed from: i */
    public static Object m30589i(InterfaceC6071a interfaceC6071a) {
        if (interfaceC6071a instanceof BinderC6072b) {
            return ((BinderC6072b) interfaceC6071a).f27210d;
        }
        IBinder iBinderAsBinder = interfaceC6071a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i8 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i8++;
                field = field2;
            }
        }
        if (i8 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        AbstractC3261n.m14643j(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e9) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e9);
        } catch (NullPointerException e10) {
            throw new IllegalArgumentException("Binder object is null.", e10);
        }
    }
}
