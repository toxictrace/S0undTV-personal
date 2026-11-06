package com.google.android.gms.measurement.internal;

import java.util.EnumMap;
import p358m4.EnumC6664v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5270o {

    /* JADX INFO: renamed from: a */
    private final EnumMap f22577a;

    C5270o() {
        this.f22577a = new EnumMap(EnumC6664v.class);
    }

    /* JADX INFO: renamed from: d */
    public static C5270o m25566d(String str) {
        EnumMap enumMap = new EnumMap(EnumC6664v.class);
        if (str.length() >= EnumC6664v.values().length) {
            int i8 = 0;
            if (str.charAt(0) == '1') {
                EnumC6664v[] enumC6664vArrValues = EnumC6664v.values();
                int length = enumC6664vArrValues.length;
                int i9 = 1;
                while (i8 < length) {
                    enumMap.put(enumC6664vArrValues[i8], EnumC5262n.m25564b(str.charAt(i9)));
                    i8++;
                    i9++;
                }
                return new C5270o(enumMap);
            }
        }
        return new C5270o();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC5262n m25567a(EnumC6664v enumC6664v) {
        EnumC5262n enumC5262n = (EnumC5262n) this.f22577a.get(enumC6664v);
        return enumC5262n == null ? EnumC5262n.UNSET : enumC5262n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX INFO: renamed from: b */
    public final void m25568b(EnumC6664v enumC6664v, int i8) {
        EnumC5262n enumC5262n = EnumC5262n.UNSET;
        if (i8 == -30) {
            enumC5262n = EnumC5262n.TCF;
        } else if (i8 == -20) {
            enumC5262n = EnumC5262n.API;
        } else if (i8 == -10) {
            enumC5262n = EnumC5262n.MANIFEST;
        } else if (i8 == 0) {
            enumC5262n = EnumC5262n.API;
        } else if (i8 == 30) {
            enumC5262n = EnumC5262n.INITIALIZATION;
        }
        this.f22577a.put(enumC6664v, enumC5262n);
    }

    /* JADX INFO: renamed from: c */
    public final void m25569c(EnumC6664v enumC6664v, EnumC5262n enumC5262n) {
        this.f22577a.put(enumC6664v, enumC5262n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("1");
        for (EnumC6664v enumC6664v : EnumC6664v.values()) {
            EnumC5262n enumC5262n = (EnumC5262n) this.f22577a.get(enumC6664v);
            if (enumC5262n == null) {
                enumC5262n = EnumC5262n.UNSET;
            }
            sb.append(enumC5262n.m25565f());
        }
        return sb.toString();
    }

    private C5270o(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(EnumC6664v.class);
        this.f22577a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
