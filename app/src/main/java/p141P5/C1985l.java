package p141P5;

import java.util.Map;
import org.joda.time.DateTimeConstants;
import p150Q5.C2191c;
import p204W5.C2698b;
import p231Z5.C3120b;
import p294f6.C6085B;
import p294f6.C6087b;
import p294f6.C6089d;
import p294f6.C6091f;
import p294f6.C6093h;
import p294f6.C6095j;
import p294f6.C6097l;
import p294f6.C6100o;
import p294f6.C6106u;
import p333j6.C6499d;
import p378o6.C6798b;

/* JADX INFO: renamed from: P5.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1985l implements InterfaceC1994u {

    /* JADX INFO: renamed from: P5.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f8472a;

        static {
            int[] iArr = new int[EnumC1974a.values().length];
            f8472a = iArr;
            try {
                iArr[EnumC1974a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8472a[EnumC1974a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8472a[EnumC1974a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8472a[EnumC1974a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8472a[EnumC1974a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8472a[EnumC1974a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8472a[EnumC1974a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8472a[EnumC1974a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8472a[EnumC1974a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8472a[EnumC1974a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8472a[EnumC1974a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8472a[EnumC1974a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8472a[EnumC1974a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        InterfaceC1994u c6097l;
        switch (a.f8472a[enumC1974a.ordinal()]) {
            case 1:
                c6097l = new C6097l();
                break;
            case 2:
                c6097l = new C6085B();
                break;
            case 3:
                c6097l = new C6095j();
                break;
            case 4:
                c6097l = new C6106u();
                break;
            case 5:
                c6097l = new C6798b();
                break;
            case 6:
                c6097l = new C6091f();
                break;
            case 7:
                c6097l = new C6093h();
                break;
            case 8:
                c6097l = new C6089d();
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                c6097l = new C6100o();
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                c6097l = new C6499d();
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                c6097l = new C6087b();
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                c6097l = new C3120b();
                break;
            case 13:
                c6097l = new C2191c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + enumC1974a);
        }
        return c6097l.mo9435a(str, enumC1974a, i8, i9, map);
    }
}
