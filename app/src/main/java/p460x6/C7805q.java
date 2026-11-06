package p460x6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import pl.droidsonroids.gif.C6927a;

/* JADX INFO: renamed from: x6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7805q {

    /* JADX INFO: renamed from: a */
    private C6927a f33994a;

    /* JADX INFO: renamed from: b */
    private Drawable f33995b;

    /* JADX INFO: renamed from: c */
    private int f33996c;

    /* JADX INFO: renamed from: d */
    private int f33997d;

    /* JADX INFO: renamed from: e */
    private String f33998e;

    /* JADX INFO: renamed from: f */
    private String f33999f;

    /* JADX INFO: renamed from: g */
    private String f34000g;

    /* JADX INFO: renamed from: h */
    private b f34001h;

    /* JADX INFO: renamed from: i */
    private boolean f34002i;

    /* JADX INFO: renamed from: j */
    private Bitmap f34003j;

    /* JADX INFO: renamed from: k */
    private List f34004k;

    /* JADX INFO: renamed from: l */
    private boolean f34005l;

    /* JADX INFO: renamed from: m */
    private boolean f34006m;

    /* JADX INFO: renamed from: x6.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f34007a;

        /* JADX INFO: renamed from: b */
        private String f34008b;

        /* JADX INFO: renamed from: c */
        private String f34009c;

        /* JADX INFO: renamed from: d */
        private b f34010d;

        /* JADX INFO: renamed from: e */
        private boolean f34011e = false;

        /* JADX INFO: renamed from: f */
        private List f34012f = new ArrayList();

        /* JADX INFO: renamed from: g */
        private Bitmap f34013g;

        /* JADX INFO: renamed from: h */
        private boolean f34014h;

        /* JADX INFO: renamed from: i */
        private boolean f34015i;

        /* JADX INFO: renamed from: j */
        public a m36433j(String str) {
            this.f34009c = str;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m36434k(String str) {
            this.f34007a = str;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m36435l(String str) {
            this.f34008b = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m36436m(b bVar) {
            this.f34010d = bVar;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public C7805q m36437n() {
            return new C7805q(this);
        }

        /* JADX INFO: renamed from: o */
        public a m36438o(boolean z8) {
            this.f34014h = z8;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m36439p(boolean z8) {
            this.f34011e = z8;
            this.f34014h = z8;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public a m36440q(boolean z8) {
            this.f34015i = z8;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m36441r(List list) {
            this.f34012f = list;
            return this;
        }
    }

    /* JADX INFO: renamed from: x6.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        BTTV,
        FFZ,
        TWITCH,
        SEVEN_TV
    }

    /* JADX INFO: renamed from: a */
    public void m36409a(String str) {
        List list = this.f34004k;
        if (list != null) {
            list.add(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public Drawable m36410b() {
        return this.f33995b;
    }

    /* JADX INFO: renamed from: c */
    public String m36411c() {
        return this.f33998e;
    }

    /* JADX INFO: renamed from: d */
    public List m36412d() {
        return this.f34004k;
    }

    /* JADX INFO: renamed from: e */
    public String m36413e() {
        int iOrdinal = this.f34001h.ordinal();
        if (iOrdinal == 0) {
            return "https://cdn.betterttv.net/emote/" + this.f33998e + "/" + this.f33996c + "x";
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return "https://static-cdn.jtvnw.net/emoticons/v2/" + this.f33998e + "/default/dark/" + this.f33997d + ".0";
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return this.f34000g;
    }

    /* JADX INFO: renamed from: f */
    public C6927a m36414f() {
        return this.f33994a;
    }

    /* JADX INFO: renamed from: g */
    public String m36415g() {
        return this.f33999f;
    }

    /* JADX INFO: renamed from: h */
    public b m36416h() {
        return this.f34001h;
    }

    /* JADX INFO: renamed from: i */
    public boolean m36417i() {
        return this.f34005l;
    }

    /* JADX INFO: renamed from: j */
    public boolean m36418j() {
        return this.f34002i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m36419k() {
        return this.f34006m;
    }

    /* JADX INFO: renamed from: l */
    public void m36420l(Drawable drawable) {
        this.f33995b = drawable;
    }

    /* JADX INFO: renamed from: m */
    public void m36421m(C6927a c6927a) {
        this.f33994a = c6927a;
    }

    /* JADX INFO: renamed from: n */
    public void m36422n(boolean z8) {
        this.f34005l = z8;
    }

    /* JADX INFO: renamed from: o */
    public void m36423o(boolean z8) {
        this.f34002i = z8;
    }

    private C7805q(a aVar) {
        this.f33996c = 2;
        this.f33997d = 2;
        this.f33998e = aVar.f34007a;
        this.f33999f = aVar.f34008b;
        this.f34000g = aVar.f34009c;
        this.f34001h = aVar.f34010d;
        this.f34002i = aVar.f34011e;
        this.f34003j = aVar.f34013g;
        this.f34004k = aVar.f34012f;
        this.f34005l = aVar.f34014h;
        this.f34006m = aVar.f34015i;
    }
}
