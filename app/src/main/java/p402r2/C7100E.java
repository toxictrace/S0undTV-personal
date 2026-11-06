package p402r2;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p160R6.C2267A;
import p160R6.C2280l;
import p264c7.AbstractC4373c;
import p305g7.AbstractC6232n;
import p320i2.C6322d;
import p320i2.EnumC6300E;
import p320i2.EnumC6309N;
import p320i2.EnumC6319a;
import p320i2.EnumC6341w;
import p411s2.AbstractC7229y;
import p411s2.C7224t;
import p411s2.C7228x;

/* JADX INFO: renamed from: r2.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7100E {

    /* JADX INFO: renamed from: a */
    public static final C7100E f30973a = new C7100E();

    /* JADX INFO: renamed from: r2.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30974a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30975b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f30976c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f30977d;

        static {
            int[] iArr = new int[EnumC6309N.values().length];
            try {
                iArr[EnumC6309N.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6309N.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6309N.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6309N.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6309N.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC6309N.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f30974a = iArr;
            int[] iArr2 = new int[EnumC6319a.values().length];
            try {
                iArr2[EnumC6319a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC6319a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f30975b = iArr2;
            int[] iArr3 = new int[EnumC6341w.values().length];
            try {
                iArr3[EnumC6341w.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC6341w.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC6341w.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC6341w.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC6341w.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f30976c = iArr3;
            int[] iArr4 = new int[EnumC6300E.values().length];
            try {
                iArr4[EnumC6300E.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[EnumC6300E.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f30977d = iArr4;
        }
    }

    private C7100E() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m33500a(EnumC6319a enumC6319a) {
        AbstractC6232n.m31003e(enumC6319a, "backoffPolicy");
        int i8 = a.f30975b[enumC6319a.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        throw new C2280l();
    }

    /* JADX INFO: renamed from: b */
    public static final Set m33501b(byte[] bArr) throws IOException {
        AbstractC6232n.m31003e(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i8 = objectInputStream.readInt();
                    for (int i9 = 0; i9 < i8; i9++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z8 = objectInputStream.readBoolean();
                        AbstractC6232n.m31002d(uri, "uri");
                        linkedHashSet.add(new C6322d.b(uri, z8));
                    }
                    C2267A c2267a = C2267A.f9604a;
                    AbstractC4373c.m22937a(objectInputStream, null);
                    C2267A c2267a2 = C2267A.f9604a;
                    AbstractC4373c.m22937a(byteArrayInputStream, null);
                    return linkedHashSet;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC4373c.m22937a(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC4373c.m22937a(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m33502c(C7228x c7228x) throws IOException {
        AbstractC6232n.m31003e(c7228x, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequestM34020b = c7228x.m34020b();
        if (networkRequestM34020b == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrM34024c = AbstractC7229y.m34024c(networkRequestM34020b);
                int[] iArrM34023b = AbstractC7229y.m34023b(networkRequestM34020b);
                objectOutputStream.writeInt(iArrM34024c.length);
                for (int i8 : iArrM34024c) {
                    objectOutputStream.writeInt(i8);
                }
                objectOutputStream.writeInt(iArrM34023b.length);
                for (int i9 : iArrM34023b) {
                    objectOutputStream.writeInt(i9);
                }
                C2267A c2267a = C2267A.f9604a;
                AbstractC4373c.m22937a(objectOutputStream, null);
                AbstractC4373c.m22937a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6232n.m31002d(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC4373c.m22937a(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC6319a m33503d(int i8) {
        if (i8 == 0) {
            return EnumC6319a.EXPONENTIAL;
        }
        if (i8 == 1) {
            return EnumC6319a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i8 + " to BackoffPolicy");
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC6341w m33504e(int i8) {
        if (i8 == 0) {
            return EnumC6341w.NOT_REQUIRED;
        }
        if (i8 == 1) {
            return EnumC6341w.CONNECTED;
        }
        if (i8 == 2) {
            return EnumC6341w.UNMETERED;
        }
        if (i8 == 3) {
            return EnumC6341w.NOT_ROAMING;
        }
        if (i8 == 4) {
            return EnumC6341w.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i8 == 5) {
            return EnumC6341w.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i8 + " to NetworkType");
    }

    /* JADX INFO: renamed from: f */
    public static final EnumC6300E m33505f(int i8) {
        if (i8 == 0) {
            return EnumC6300E.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i8 == 1) {
            return EnumC6300E.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i8 + " to OutOfQuotaPolicy");
    }

    /* JADX INFO: renamed from: g */
    public static final EnumC6309N m33506g(int i8) {
        if (i8 == 0) {
            return EnumC6309N.ENQUEUED;
        }
        if (i8 == 1) {
            return EnumC6309N.RUNNING;
        }
        if (i8 == 2) {
            return EnumC6309N.SUCCEEDED;
        }
        if (i8 == 3) {
            return EnumC6309N.FAILED;
        }
        if (i8 == 4) {
            return EnumC6309N.BLOCKED;
        }
        if (i8 == 5) {
            return EnumC6309N.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i8 + " to State");
    }

    /* JADX INFO: renamed from: h */
    public static final int m33507h(EnumC6341w enumC6341w) {
        AbstractC6232n.m31003e(enumC6341w, "networkType");
        int i8 = a.f30976c[enumC6341w.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 3) {
            return 2;
        }
        if (i8 == 4) {
            return 3;
        }
        if (i8 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && enumC6341w == EnumC6341w.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + enumC6341w + " to int");
    }

    /* JADX INFO: renamed from: i */
    public static final int m33508i(EnumC6300E enumC6300E) {
        AbstractC6232n.m31003e(enumC6300E, "policy");
        int i8 = a.f30977d[enumC6300E.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        throw new C2280l();
    }

    /* JADX INFO: renamed from: j */
    public static final byte[] m33509j(Set set) throws IOException {
        AbstractC6232n.m31003e(set, "triggers");
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C6322d.b bVar = (C6322d.b) it.next();
                    objectOutputStream.writeUTF(bVar.m31289a().toString());
                    objectOutputStream.writeBoolean(bVar.m31290b());
                }
                C2267A c2267a = C2267A.f9604a;
                AbstractC4373c.m22937a(objectOutputStream, null);
                AbstractC4373c.m22937a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6232n.m31002d(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC4373c.m22937a(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final int m33510k(EnumC6309N enumC6309N) {
        AbstractC6232n.m31003e(enumC6309N, "state");
        switch (a.f30974a[enumC6309N.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new C2280l();
        }
    }

    /* JADX INFO: renamed from: l */
    public static final C7228x m33511l(byte[] bArr) throws IOException {
        AbstractC6232n.m31003e(bArr, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new C7228x(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i8 = objectInputStream.readInt();
                int[] iArr = new int[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    iArr[i9] = objectInputStream.readInt();
                }
                int i10 = objectInputStream.readInt();
                int[] iArr2 = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr2[i11] = objectInputStream.readInt();
                }
                C7228x c7228xM34012b = C7224t.f31373a.m34012b(iArr2, iArr);
                AbstractC4373c.m22937a(objectInputStream, null);
                AbstractC4373c.m22937a(byteArrayInputStream, null);
                return c7228xM34012b;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC4373c.m22937a(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }
}
