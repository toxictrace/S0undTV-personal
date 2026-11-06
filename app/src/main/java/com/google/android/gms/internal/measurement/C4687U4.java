package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.U4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4687U4 {

    /* JADX INFO: renamed from: d */
    private static final C4687U4 f21180d = new C4687U4(true);

    /* JADX INFO: renamed from: a */
    final AbstractC4688U5 f21181a = new C4654Q5();

    /* JADX INFO: renamed from: b */
    private boolean f21182b;

    /* JADX INFO: renamed from: c */
    private boolean f21183c;

    private C4687U4() {
    }

    /* JADX INFO: renamed from: c */
    static void m24021c(AbstractC4608L4 abstractC4608L4, EnumC4809i6 enumC4809i6, int i8, Object obj) {
        if (enumC4809i6 == EnumC4809i6.f21399y) {
            InterfaceC4519B5 interfaceC4519B5 = (InterfaceC4519B5) obj;
            AbstractC4808i5.m24645d(interfaceC4519B5);
            abstractC4608L4.mo23709i(i8, 3);
            interfaceC4519B5.mo23561c(abstractC4608L4);
            abstractC4608L4.mo23709i(i8, 4);
            return;
        }
        abstractC4608L4.mo23709i(i8, enumC4809i6.m24647f());
        EnumC4818j6 enumC4818j6 = EnumC4818j6.INT;
        switch (enumC4809i6.ordinal()) {
            case 0:
                abstractC4608L4.mo23704A(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC4608L4.mo23725y(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC4608L4.mo23726z(((Long) obj).longValue());
                break;
            case 3:
                abstractC4608L4.mo23726z(((Long) obj).longValue());
                break;
            case 4:
                abstractC4608L4.mo23723w(((Integer) obj).intValue());
                break;
            case 5:
                abstractC4608L4.mo23704A(((Long) obj).longValue());
                break;
            case 6:
                abstractC4608L4.mo23725y(((Integer) obj).intValue());
                break;
            case 7:
                abstractC4608L4.mo23722v(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC4563G4)) {
                    abstractC4608L4.mo23706C((String) obj);
                } else {
                    abstractC4608L4.mo23718r((AbstractC4563G4) obj);
                }
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                ((InterfaceC4519B5) obj).mo23561c(abstractC4608L4);
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                abstractC4608L4.mo23721u((InterfaceC4519B5) obj);
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (!(obj instanceof AbstractC4563G4)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC4608L4.mo23719s(bArr, 0, bArr.length);
                } else {
                    abstractC4608L4.mo23718r((AbstractC4563G4) obj);
                }
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                abstractC4608L4.mo23724x(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC4763d5)) {
                    abstractC4608L4.mo23723w(((Integer) obj).intValue());
                } else {
                    abstractC4608L4.mo23723w(((InterfaceC4763d5) obj).mo24464a());
                }
                break;
            case 14:
                abstractC4608L4.mo23725y(((Integer) obj).intValue());
                break;
            case 15:
                abstractC4608L4.mo23704A(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC4608L4.mo23724x((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC4608L4.mo23726z((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    static int m24022d(EnumC4809i6 enumC4809i6, int i8, Object obj) {
        int iM23771E = AbstractC4608L4.m23771E(i8 << 3);
        if (enumC4809i6 == EnumC4809i6.f21399y) {
            AbstractC4808i5.m24645d((InterfaceC4519B5) obj);
            iM23771E += iM23771E;
        }
        return iM23771E + m24023e(enumC4809i6, obj);
    }

    /* JADX INFO: renamed from: e */
    static int m24023e(EnumC4809i6 enumC4809i6, Object obj) {
        int iMo23557e;
        int iM23771E;
        EnumC4809i6 enumC4809i7 = EnumC4809i6.f21390p;
        EnumC4818j6 enumC4818j6 = EnumC4818j6.INT;
        switch (enumC4809i6.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i8 = AbstractC4608L4.f21020d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i9 = AbstractC4608L4.f21020d;
                return 4;
            case 2:
                return AbstractC4608L4.m23772a(((Long) obj).longValue());
            case 3:
                return AbstractC4608L4.m23772a(((Long) obj).longValue());
            case 4:
                return AbstractC4608L4.m23772a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i10 = AbstractC4608L4.f21020d;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i11 = AbstractC4608L4.f21020d;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i12 = AbstractC4608L4.f21020d;
                return 1;
            case 8:
                if (!(obj instanceof AbstractC4563G4)) {
                    return AbstractC4608L4.m23773b((String) obj);
                }
                int i13 = AbstractC4608L4.f21020d;
                iMo23557e = ((AbstractC4563G4) obj).mo23557e();
                iM23771E = AbstractC4608L4.m23771E(iMo23557e);
                break;
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return ((InterfaceC4519B5) obj).mo23559a();
            case DateTimeConstants.OCTOBER /* 10 */:
                return AbstractC4608L4.m23774c((InterfaceC4519B5) obj);
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (!(obj instanceof AbstractC4563G4)) {
                    int i14 = AbstractC4608L4.f21020d;
                    iMo23557e = ((byte[]) obj).length;
                    iM23771E = AbstractC4608L4.m23771E(iMo23557e);
                } else {
                    int i15 = AbstractC4608L4.f21020d;
                    iMo23557e = ((AbstractC4563G4) obj).mo23557e();
                    iM23771E = AbstractC4608L4.m23771E(iMo23557e);
                }
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                return AbstractC4608L4.m23771E(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC4763d5 ? AbstractC4608L4.m23772a(((InterfaceC4763d5) obj).mo24464a()) : AbstractC4608L4.m23772a(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i16 = AbstractC4608L4.f21020d;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i17 = AbstractC4608L4.f21020d;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC4608L4.m23771E((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC4608L4.m23772a((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM23771E + iMo23557e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[RETURN] */
    /* JADX INFO: renamed from: f */
    private static final void m24024f(InterfaceC4679T4 interfaceC4679T4, Object obj) {
        boolean z8;
        EnumC4809i6 enumC4809i6M24007c = interfaceC4679T4.m24007c();
        byte[] bArr = AbstractC4808i5.f21381b;
        obj.getClass();
        EnumC4809i6 enumC4809i6 = EnumC4809i6.f21390p;
        EnumC4818j6 enumC4818j6 = EnumC4818j6.INT;
        switch (enumC4809i6M24007c.m24646b().ordinal()) {
            case 0:
                z8 = obj instanceof Integer;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 1:
                z8 = obj instanceof Long;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 2:
                z8 = obj instanceof Float;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 3:
                z8 = obj instanceof Double;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 4:
                z8 = obj instanceof Boolean;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 5:
                z8 = obj instanceof String;
                if (z8) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 6:
                if ((obj instanceof AbstractC4563G4) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 7:
                if ((obj instanceof Integer) || (obj instanceof InterfaceC4763d5)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            case 8:
                if (obj instanceof InterfaceC4519B5) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC4679T4.m24006a()), interfaceC4679T4.m24007c().m24646b(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24025a() {
        if (this.f21182b) {
            return;
        }
        AbstractC4688U5 abstractC4688U5 = this.f21181a;
        int iM24032c = abstractC4688U5.m24032c();
        for (int i8 = 0; i8 < iM24032c; i8++) {
            Object value = abstractC4688U5.m24033d(i8).getValue();
            if (value instanceof AbstractC4745b5) {
                ((AbstractC4745b5) value).m24409p();
            }
        }
        Iterator it = abstractC4688U5.m24034e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC4745b5) {
                ((AbstractC4745b5) value2).m24409p();
            }
        }
        abstractC4688U5.mo23951a();
        this.f21182b = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m24026b(InterfaceC4679T4 interfaceC4679T4, Object obj) {
        if (!interfaceC4679T4.m24008d()) {
            m24024f(interfaceC4679T4, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                Object obj2 = list.get(i8);
                m24024f(interfaceC4679T4, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        this.f21181a.put(interfaceC4679T4, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C4687U4 c4687u4 = new C4687U4();
        AbstractC4688U5 abstractC4688U5 = this.f21181a;
        int iM24032c = abstractC4688U5.m24032c();
        for (int i8 = 0; i8 < iM24032c; i8++) {
            Map.Entry entryM24033d = abstractC4688U5.m24033d(i8);
            AbstractC3307b.m14783a(((C4662R5) entryM24033d).m23980b());
            c4687u4.m24026b(null, entryM24033d.getValue());
        }
        for (Map.Entry entry : abstractC4688U5.m24034e()) {
            AbstractC3307b.m14783a(entry.getKey());
            c4687u4.m24026b(null, entry.getValue());
        }
        c4687u4.f21183c = this.f21183c;
        return c4687u4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4687U4) {
            return this.f21181a.equals(((C4687U4) obj).f21181a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21181a.hashCode();
    }

    private C4687U4(boolean z8) {
        m24025a();
        m24025a();
    }
}
