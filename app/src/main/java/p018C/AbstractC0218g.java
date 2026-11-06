package p018C;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: C.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0218g {

    /* JADX INFO: renamed from: C.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        final Bundle f660a;

        /* JADX INFO: renamed from: b */
        private IconCompat f661b;

        /* JADX INFO: renamed from: c */
        private final AbstractC0226o[] f662c;

        /* JADX INFO: renamed from: d */
        private final AbstractC0226o[] f663d;

        /* JADX INFO: renamed from: e */
        private boolean f664e;

        /* JADX INFO: renamed from: f */
        boolean f665f;

        /* JADX INFO: renamed from: g */
        private final int f666g;

        /* JADX INFO: renamed from: h */
        private final boolean f667h;

        /* JADX INFO: renamed from: i */
        public int f668i;

        /* JADX INFO: renamed from: j */
        public CharSequence f669j;

        /* JADX INFO: renamed from: k */
        public PendingIntent f670k;

        /* JADX INFO: renamed from: l */
        private boolean f671l;

        public a(int i8, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i8 != 0 ? IconCompat.m15826b(null, "", i8) : null, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: a */
        public PendingIntent m783a() {
            return this.f670k;
        }

        /* JADX INFO: renamed from: b */
        public boolean m784b() {
            return this.f664e;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m785c() {
            return this.f660a;
        }

        /* JADX INFO: renamed from: d */
        public IconCompat m786d() {
            int i8;
            if (this.f661b == null && (i8 = this.f668i) != 0) {
                this.f661b = IconCompat.m15826b(null, "", i8);
            }
            return this.f661b;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC0226o[] m787e() {
            return this.f662c;
        }

        /* JADX INFO: renamed from: f */
        public int m788f() {
            return this.f666g;
        }

        /* JADX INFO: renamed from: g */
        public boolean m789g() {
            return this.f665f;
        }

        /* JADX INFO: renamed from: h */
        public CharSequence m790h() {
            return this.f669j;
        }

        /* JADX INFO: renamed from: i */
        public boolean m791i() {
            return this.f671l;
        }

        /* JADX INFO: renamed from: j */
        public boolean m792j() {
            return this.f667h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, AbstractC0226o[] abstractC0226oArr, AbstractC0226o[] abstractC0226oArr2, boolean z8, int i8, boolean z9, boolean z10, boolean z11) {
            this.f665f = true;
            this.f661b = iconCompat;
            if (iconCompat != null && iconCompat.m15830e() == 2) {
                this.f668i = iconCompat.m15828c();
            }
            this.f669j = d.m798d(charSequence);
            this.f670k = pendingIntent;
            this.f660a = bundle == null ? new Bundle() : bundle;
            this.f662c = abstractC0226oArr;
            this.f663d = abstractC0226oArr2;
            this.f664e = z8;
            this.f666g = i8;
            this.f665f = z9;
            this.f667h = z10;
            this.f671l = z11;
        }
    }

    /* JADX INFO: renamed from: C.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends e {

        /* JADX INFO: renamed from: e */
        private CharSequence f672e;

        @Override // p018C.AbstractC0218g.e
        /* JADX INFO: renamed from: a */
        public void mo793a(Bundle bundle) {
            super.mo793a(bundle);
        }

        @Override // p018C.AbstractC0218g.e
        /* JADX INFO: renamed from: b */
        public void mo794b(InterfaceC0217f interfaceC0217f) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC0217f.mo781a()).setBigContentTitle(this.f722b).bigText(this.f672e);
            if (this.f724d) {
                bigTextStyleBigText.setSummaryText(this.f723c);
            }
        }

        @Override // p018C.AbstractC0218g.e
        /* JADX INFO: renamed from: c */
        protected String mo795c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: h */
        public b m796h(CharSequence charSequence) {
            this.f672e = d.m798d(charSequence);
            return this;
        }
    }

    /* JADX INFO: renamed from: C.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static Notification.BubbleMetadata m797a(c cVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C.g$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        protected d f721a;

        /* JADX INFO: renamed from: b */
        CharSequence f722b;

        /* JADX INFO: renamed from: c */
        CharSequence f723c;

        /* JADX INFO: renamed from: d */
        boolean f724d = false;

        /* JADX INFO: renamed from: a */
        public void mo793a(Bundle bundle) {
            if (this.f724d) {
                bundle.putCharSequence("android.summaryText", this.f723c);
            }
            CharSequence charSequence = this.f722b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo795c = mo795c();
            if (strMo795c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo795c);
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo794b(InterfaceC0217f interfaceC0217f);

        /* JADX INFO: renamed from: c */
        protected abstract String mo795c();

        /* JADX INFO: renamed from: d */
        public RemoteViews m814d(InterfaceC0217f interfaceC0217f) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public RemoteViews m815e(InterfaceC0217f interfaceC0217f) {
            return null;
        }

        /* JADX INFO: renamed from: f */
        public RemoteViews m816f(InterfaceC0217f interfaceC0217f) {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public void m817g(d dVar) {
            if (this.f721a != dVar) {
                this.f721a = dVar;
                if (dVar != null) {
                    dVar.m811n(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m782a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: renamed from: C.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d {

        /* JADX INFO: renamed from: A */
        boolean f673A;

        /* JADX INFO: renamed from: B */
        boolean f674B;

        /* JADX INFO: renamed from: C */
        boolean f675C;

        /* JADX INFO: renamed from: D */
        String f676D;

        /* JADX INFO: renamed from: E */
        Bundle f677E;

        /* JADX INFO: renamed from: F */
        int f678F;

        /* JADX INFO: renamed from: G */
        int f679G;

        /* JADX INFO: renamed from: H */
        Notification f680H;

        /* JADX INFO: renamed from: I */
        RemoteViews f681I;

        /* JADX INFO: renamed from: J */
        RemoteViews f682J;

        /* JADX INFO: renamed from: K */
        RemoteViews f683K;

        /* JADX INFO: renamed from: L */
        String f684L;

        /* JADX INFO: renamed from: M */
        int f685M;

        /* JADX INFO: renamed from: N */
        String f686N;

        /* JADX INFO: renamed from: O */
        long f687O;

        /* JADX INFO: renamed from: P */
        int f688P;

        /* JADX INFO: renamed from: Q */
        int f689Q;

        /* JADX INFO: renamed from: R */
        boolean f690R;

        /* JADX INFO: renamed from: S */
        Notification f691S;

        /* JADX INFO: renamed from: T */
        boolean f692T;

        /* JADX INFO: renamed from: U */
        Object f693U;

        /* JADX INFO: renamed from: V */
        public ArrayList f694V;

        /* JADX INFO: renamed from: a */
        public Context f695a;

        /* JADX INFO: renamed from: b */
        public ArrayList f696b;

        /* JADX INFO: renamed from: c */
        public ArrayList f697c;

        /* JADX INFO: renamed from: d */
        ArrayList f698d;

        /* JADX INFO: renamed from: e */
        CharSequence f699e;

        /* JADX INFO: renamed from: f */
        CharSequence f700f;

        /* JADX INFO: renamed from: g */
        String f701g;

        /* JADX INFO: renamed from: h */
        PendingIntent f702h;

        /* JADX INFO: renamed from: i */
        PendingIntent f703i;

        /* JADX INFO: renamed from: j */
        RemoteViews f704j;

        /* JADX INFO: renamed from: k */
        IconCompat f705k;

        /* JADX INFO: renamed from: l */
        CharSequence f706l;

        /* JADX INFO: renamed from: m */
        int f707m;

        /* JADX INFO: renamed from: n */
        int f708n;

        /* JADX INFO: renamed from: o */
        boolean f709o;

        /* JADX INFO: renamed from: p */
        boolean f710p;

        /* JADX INFO: renamed from: q */
        e f711q;

        /* JADX INFO: renamed from: r */
        CharSequence f712r;

        /* JADX INFO: renamed from: s */
        CharSequence f713s;

        /* JADX INFO: renamed from: t */
        CharSequence[] f714t;

        /* JADX INFO: renamed from: u */
        int f715u;

        /* JADX INFO: renamed from: v */
        int f716v;

        /* JADX INFO: renamed from: w */
        boolean f717w;

        /* JADX INFO: renamed from: x */
        String f718x;

        /* JADX INFO: renamed from: y */
        boolean f719y;

        /* JADX INFO: renamed from: z */
        String f720z;

        public d(Context context, String str) {
            this.f696b = new ArrayList();
            this.f697c = new ArrayList();
            this.f698d = new ArrayList();
            this.f709o = true;
            this.f673A = false;
            this.f678F = 0;
            this.f679G = 0;
            this.f685M = 0;
            this.f688P = 0;
            this.f689Q = 0;
            Notification notification = new Notification();
            this.f691S = notification;
            this.f695a = context;
            this.f684L = str;
            notification.when = System.currentTimeMillis();
            this.f691S.audioStreamType = -1;
            this.f708n = 0;
            this.f694V = new ArrayList();
            this.f690R = true;
        }

        /* JADX INFO: renamed from: d */
        protected static CharSequence m798d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: j */
        private void m799j(int i8, boolean z8) {
            if (z8) {
                Notification notification = this.f691S;
                notification.flags = i8 | notification.flags;
            } else {
                Notification notification2 = this.f691S;
                notification2.flags = (~i8) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: a */
        public d m800a(int i8, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f696b.add(new a(i8, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Notification m801b() {
            return new C0219h(this).m822c();
        }

        /* JADX INFO: renamed from: c */
        public Bundle m802c() {
            if (this.f677E == null) {
                this.f677E = new Bundle();
            }
            return this.f677E;
        }

        /* JADX INFO: renamed from: e */
        public d m803e(boolean z8) {
            m799j(16, z8);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public d m804f(String str) {
            this.f684L = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public d m805g(PendingIntent pendingIntent) {
            this.f702h = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public d m806h(CharSequence charSequence) {
            this.f700f = m798d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public d m807i(CharSequence charSequence) {
            this.f699e = m798d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public d m808k(boolean z8) {
            this.f673A = z8;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public d m809l(int i8) {
            this.f708n = i8;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public d m810m(int i8) {
            this.f691S.icon = i8;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public d m811n(e eVar) {
            if (this.f711q != eVar) {
                this.f711q = eVar;
                if (eVar != null) {
                    eVar.m817g(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: o */
        public d m812o(CharSequence charSequence) {
            this.f691S.tickerText = m798d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public d m813p(long j8) {
            this.f691S.when = j8;
            return this;
        }

        public d(Context context) {
            this(context, null);
        }
    }
}
