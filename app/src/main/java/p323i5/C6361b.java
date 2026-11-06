package p323i5;

import android.content.Context;
import com.google.android.datatransport.cct.C4458a;
import java.nio.charset.Charset;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;
import p058G3.InterfaceC0709i;
import p076I3.C1134u;
import p252b5.AbstractC4258D;
import p252b5.C4271Q;
import p283e5.AbstractC5992F;
import p293f5.C6083j;
import p332j5.InterfaceC6492j;
import p386p4.AbstractC6895l;

/* JADX INFO: renamed from: i5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6361b {

    /* JADX INFO: renamed from: c */
    private static final C6083j f28211c = new C6083j();

    /* JADX INFO: renamed from: d */
    private static final String f28212d = m31382d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e */
    private static final String f28213e = m31382d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: f */
    private static final InterfaceC0707g f28214f = new InterfaceC0707g() { // from class: i5.a
        @Override // p058G3.InterfaceC0707g
        public final Object apply(Object obj) {
            return C6361b.f28211c.m30627M((AbstractC5992F) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    /* JADX INFO: renamed from: a */
    private final C6364e f28215a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0707g f28216b;

    C6361b(C6364e c6364e, InterfaceC0707g interfaceC0707g) {
        this.f28215a = c6364e;
        this.f28216b = interfaceC0707g;
    }

    /* JADX INFO: renamed from: b */
    public static C6361b m31381b(Context context, InterfaceC6492j interfaceC6492j, C4271Q c4271q) {
        C1134u.m5074f(context);
        InterfaceC0709i interfaceC0709iM5076g = C1134u.m5072c().m5076g(new C4458a(f28212d, f28213e));
        C0702b c0702bM3170b = C0702b.m3170b("json");
        InterfaceC0707g interfaceC0707g = f28214f;
        return new C6361b(new C6364e(interfaceC0709iM5076g.mo3176a("FIREBASE_CRASHLYTICS_REPORT", AbstractC5992F.class, c0702bM3170b, interfaceC0707g), interfaceC6492j.mo31805b(), c4271q), interfaceC0707g);
    }

    /* JADX INFO: renamed from: d */
    private static String m31382d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i8 = 0; i8 < str.length(); i8++) {
            sb.append(str.charAt(i8));
            if (str2.length() > i8) {
                sb.append(str2.charAt(i8));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6895l m31383c(AbstractC4258D abstractC4258D, boolean z8) {
        return this.f28215a.m31397i(abstractC4258D, z8).m32783a();
    }
}
