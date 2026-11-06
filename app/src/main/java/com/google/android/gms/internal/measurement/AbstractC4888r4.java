package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4888r4 implements InterfaceC4510A5 {
    /* JADX INFO: renamed from: e */
    private static void m24759e(List list, int i8) {
        int size = list.size() - i8;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i8) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* JADX INFO: renamed from: i */
    protected static void m24760i(Iterable iterable, List list) {
        byte[] bArr = AbstractC4808i5.f21381b;
        iterable.getClass();
        if (iterable instanceof InterfaceC4582I5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof C4600K5) {
                ((C4600K5) list).m23753e(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    m24759e(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i8 = 0; i8 < size3; i8++) {
            Object obj2 = list2.get(i8);
            if (obj2 == null) {
                m24759e(list, size2);
            }
            list.add(obj2);
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract AbstractC4888r4 mo24367g(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC4888r4 mo24368h(byte[] bArr, int i8, int i9, C4644P4 c4644p4);

    @Override // com.google.android.gms.internal.measurement.InterfaceC4510A5
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC4510A5 mo23524m(byte[] bArr, C4644P4 c4644p4) {
        return mo24368h(bArr, 0, bArr.length, c4644p4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4510A5
    /* JADX INFO: renamed from: v */
    public final /* synthetic */ InterfaceC4510A5 mo23526v(byte[] bArr) {
        return mo24367g(bArr, 0, bArr.length);
    }
}
