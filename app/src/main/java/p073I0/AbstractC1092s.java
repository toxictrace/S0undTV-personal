package p073I0;

import android.media.AudioDescriptor;
import android.os.Build;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: I0.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1092s {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m4834a(Integer num, Integer num2) {
        return Integer.bitCount(num2.intValue()) - Integer.bitCount(num.intValue());
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1451w m4835b(List list) {
        if (Build.VERSION.SDK_INT < 34 || list == null) {
            return AbstractC1451w.m6715B();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorM4823a = AbstractC1076k.m4823a(it.next());
            if (audioDescriptorM4823a.getStandard() == 2) {
                byte[] descriptor = audioDescriptorM4823a.getDescriptor();
                if (descriptor.length != 3) {
                    AbstractC0172u.m613h("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                } else {
                    arrayList.add(Integer.valueOf(m4837d(descriptor)));
                }
            }
        }
        arrayList.sort(new Comparator() { // from class: I0.q
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC1092s.m4834a((Integer) obj, (Integer) obj2);
            }
        });
        return AbstractC1451w.m6729x(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1451w m4836c(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return AbstractC1451w.m6715B();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C1090r()).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorM4823a = AbstractC1076k.m4823a(it.next());
            if (audioDescriptorM4823a.getStandard() == 1) {
                byte[] descriptor = audioDescriptorM4823a.getDescriptor();
                if (descriptor.length != 3) {
                    AbstractC0172u.m613h("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b9 = descriptor[0];
                    int i8 = (b9 & 7) + 1;
                    if (((b9 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(AbstractC0144e0.m344M(i8)));
                    }
                }
            }
        }
        return AbstractC1451w.m6729x(treeSet);
    }

    /* JADX INFO: renamed from: d */
    static int m4837d(byte[] bArr) {
        int i8 = 0;
        if (Build.VERSION.SDK_INT >= 34 && bArr.length == 3) {
            byte b9 = bArr[0];
            i8 = (b9 & 1) != 0 ? 12 : 0;
            if ((b9 & 2) != 0) {
                i8 |= 32;
            }
            if ((b9 & 4) != 0) {
                i8 |= 16;
            }
            if ((b9 & 8) != 0) {
                i8 |= 192;
            }
            if ((b9 & 16) != 0) {
                i8 |= 1024;
            }
            if ((b9 & 32) != 0) {
                i8 |= 768;
            }
            if ((b9 & 128) != 0) {
                i8 |= 201326592;
            }
            byte b10 = bArr[1];
            if ((b10 & 1) != 0) {
                i8 |= 81920;
            }
            if ((b10 & 2) != 0) {
                i8 |= 8192;
            }
            if ((b10 & 4) != 0) {
                i8 |= 32768;
            }
            if ((b10 & 8) != 0) {
                i8 |= 6144;
            }
            if ((b10 & 16) != 0) {
                i8 |= 33554432;
            }
            if ((b10 & 32) != 0) {
                i8 |= 262144;
            }
            if ((b10 & 64) != 0) {
                i8 |= 6144;
            }
            if ((b10 & 128) != 0) {
                i8 |= 3145728;
            }
            byte b11 = bArr[2];
            if ((b11 & 1) != 0) {
                i8 |= 655360;
            }
            if ((b11 & 2) != 0) {
                i8 |= 8388608;
            }
            if ((b11 & 4) != 0) {
                return 20971520 | i8;
            }
        }
        return i8;
    }
}
