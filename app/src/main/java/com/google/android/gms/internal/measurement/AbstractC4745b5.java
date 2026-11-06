package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4745b5 extends AbstractC4897s4 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected C4720Y5 zzc = C4720Y5.m24181a();

    /* JADX INFO: renamed from: A */
    protected static InterfaceC4790g5 m24392A(InterfaceC4790g5 interfaceC4790g5) {
        int size = interfaceC4790g5.size();
        return interfaceC4790g5.mo23754s(size + size);
    }

    /* JADX INFO: renamed from: B */
    protected static InterfaceC4799h5 m24393B() {
        return C4600K5.m23749d();
    }

    /* JADX INFO: renamed from: C */
    protected static InterfaceC4799h5 m24394C(InterfaceC4799h5 interfaceC4799h5) {
        int size = interfaceC4799h5.size();
        return interfaceC4799h5.mo23754s(size + size);
    }

    /* JADX INFO: renamed from: D */
    private static final boolean m24395D(AbstractC4745b5 abstractC4745b5, boolean z8) {
        byte bByteValue = ((Byte) abstractC4745b5.mo23509E(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo23637e = C4591J5.m23727a().m23728b(abstractC4745b5.getClass()).mo23637e(abstractC4745b5);
        if (z8) {
            abstractC4745b5.mo23509E(2, true != zMo23637e ? null : abstractC4745b5, null);
        }
        return zMo23637e;
    }

    /* JADX INFO: renamed from: h */
    private final int m24396h(InterfaceC4618M5 interfaceC4618M5) {
        return C4591J5.m23727a().m23728b(getClass()).mo23634b(this);
    }

    /* JADX INFO: renamed from: t */
    static AbstractC4745b5 m24397t(Class cls) {
        Map map = zzd;
        AbstractC4745b5 abstractC4745b5 = (AbstractC4745b5) map.get(cls);
        if (abstractC4745b5 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC4745b5 = (AbstractC4745b5) map.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC4745b5 != null) {
            return abstractC4745b5;
        }
        AbstractC4745b5 abstractC4745b6 = (AbstractC4745b5) ((AbstractC4745b5) AbstractC4773e6.m24511h(cls)).mo23509E(6, null, null);
        if (abstractC4745b6 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC4745b6);
        return abstractC4745b6;
    }

    /* JADX INFO: renamed from: u */
    protected static void m24398u(Class cls, AbstractC4745b5 abstractC4745b5) {
        abstractC4745b5.m24406k();
        zzd.put(cls, abstractC4745b5);
    }

    /* JADX INFO: renamed from: w */
    protected static Object m24399w(InterfaceC4519B5 interfaceC4519B5, String str, Object[] objArr) {
        return new C4609L5(interfaceC4519B5, str, objArr);
    }

    /* JADX INFO: renamed from: x */
    static Object m24400x(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: y */
    protected static InterfaceC4781f5 m24401y() {
        return C4754c5.m24439d();
    }

    /* JADX INFO: renamed from: z */
    protected static InterfaceC4790g5 m24402z() {
        return C4871p5.m24707d();
    }

    /* JADX INFO: renamed from: E */
    protected abstract Object mo23509E(int i8, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC4519B5
    /* JADX INFO: renamed from: a */
    public final int mo23559a() {
        if (m24405j()) {
            int iM24396h = m24396h(null);
            if (iM24396h >= 0) {
                return iM24396h;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iM24396h).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iM24396h);
            throw new IllegalStateException(sb.toString());
        }
        int i8 = this.zzb & Integer.MAX_VALUE;
        if (i8 != Integer.MAX_VALUE) {
            return i8;
        }
        int iM24396h2 = m24396h(null);
        if (iM24396h2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iM24396h2;
            return iM24396h2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM24396h2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iM24396h2);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4519B5
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4510A5 mo23560b() {
        return (AbstractC4727Z4) mo23509E(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4519B5
    /* JADX INFO: renamed from: c */
    public final void mo23561c(AbstractC4608L4 abstractC4608L4) {
        C4591J5.m23727a().m23728b(getClass()).mo23640h(this, C4617M4.m23808L(abstractC4608L4));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4528C5
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519B5 mo23569d() {
        return (AbstractC4745b5) mo23509E(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C4591J5.m23727a().m23728b(getClass()).mo23641i(this, (AbstractC4745b5) obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4897s4
    /* JADX INFO: renamed from: f */
    final int mo24403f(InterfaceC4618M5 interfaceC4618M5) {
        if (m24405j()) {
            int iMo23634b = interfaceC4618M5.mo23634b(this);
            if (iMo23634b >= 0) {
                return iMo23634b;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iMo23634b).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iMo23634b);
            throw new IllegalStateException(sb.toString());
        }
        int i8 = this.zzb & Integer.MAX_VALUE;
        if (i8 != Integer.MAX_VALUE) {
            return i8;
        }
        int iMo23634b2 = interfaceC4618M5.mo23634b(this);
        if (iMo23634b2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo23634b2;
            return iMo23634b2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo23634b2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iMo23634b2);
        throw new IllegalStateException(sb2.toString());
    }

    public final int hashCode() {
        if (m24405j()) {
            return m24408o();
        }
        int i8 = this.zza;
        if (i8 != 0) {
            return i8;
        }
        int iM24408o = m24408o();
        this.zza = iM24408o;
        return iM24408o;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m24404i() {
        return m24395D(this, true);
    }

    /* JADX INFO: renamed from: j */
    final boolean m24405j() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: k */
    final void m24406k() {
        this.zzb &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    final AbstractC4745b5 m24407l() {
        return (AbstractC4745b5) mo23509E(4, null, null);
    }

    /* JADX INFO: renamed from: o */
    final int m24408o() {
        return C4591J5.m23727a().m23728b(getClass()).mo23636d(this);
    }

    /* JADX INFO: renamed from: p */
    protected final void m24409p() {
        C4591J5.m23727a().m23728b(getClass()).mo23638f(this);
        m24406k();
    }

    /* JADX INFO: renamed from: q */
    protected final AbstractC4727Z4 m24410q() {
        return (AbstractC4727Z4) mo23509E(5, null, null);
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC4727Z4 m24411r() {
        AbstractC4727Z4 abstractC4727Z4 = (AbstractC4727Z4) mo23509E(5, null, null);
        abstractC4727Z4.m24374t(this);
        return abstractC4727Z4;
    }

    /* JADX INFO: renamed from: s */
    final void m24412s(int i8) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        return AbstractC4537D5.m23578a(this, super.toString());
    }
}
