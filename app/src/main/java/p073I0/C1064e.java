package p073I0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1435h0;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;
import p131O4.AbstractC1798h;
import p463y0.AbstractC7844B;
import p463y0.AbstractC7848F;
import p463y0.C7869d;
import p463y0.C7889x;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: I0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1064e {

    /* JADX INFO: renamed from: e */
    private static final AbstractC1451w f4236e;

    /* JADX INFO: renamed from: f */
    private static final AbstractC1451w f4237f;

    /* JADX INFO: renamed from: g */
    public static final C1064e f4238g;

    /* JADX INFO: renamed from: h */
    private static final AbstractC1451w f4239h;

    /* JADX INFO: renamed from: i */
    static final AbstractC1453y f4240i;

    /* JADX INFO: renamed from: a */
    private final SparseArray f4241a;

    /* JADX INFO: renamed from: b */
    private final int f4242b;

    /* JADX INFO: renamed from: c */
    private final AbstractC1451w f4243c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1451w f4244d;

    /* JADX INFO: renamed from: I0.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static AbstractC1451w m4792a(C7869d c7869d) {
            AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
            AbstractC1435h0 it = C1064e.f4240i.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= AbstractC0144e0.m340K(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c7869d.m36957a())) {
                    aVarM6726u.mo6354a(num);
                }
            }
            aVarM6726u.mo6354a(2);
            return aVarM6726u.m6738k();
        }

        /* JADX INFO: renamed from: b */
        public static int m4793b(int i8, int i9, C7869d c7869d) {
            for (int i10 = 10; i10 > 0; i10--) {
                int iM344M = AbstractC0144e0.m344M(i10);
                if (iM344M != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i8).setSampleRate(i9).setChannelMask(iM344M).build(), c7869d.m36957a())) {
                    return i10;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: I0.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {
        /* JADX INFO: renamed from: a */
        public static C1064e m4794a(AudioManager audioManager, C7869d c7869d, List list, List list2) {
            return new C1064e(C1064e.m4780c(audioManager.getDirectProfilesForAttributes(c7869d.m36957a())), list, list2);
        }

        /* JADX INFO: renamed from: b */
        public static AudioDeviceInfo m4795b(AudioManager audioManager, C7869d c7869d) {
            List audioDevicesForAttributes = ((AudioManager) AbstractC1315o.m5662p(audioManager)).getAudioDevicesForAttributes(c7869d.m36957a());
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return (AudioDeviceInfo) audioDevicesForAttributes.get(0);
        }
    }

    static {
        AbstractC1451w abstractC1451wM6716C = AbstractC1451w.m6716C(12);
        f4236e = abstractC1451wM6716C;
        AbstractC1451w abstractC1451wM6715B = AbstractC1451w.m6715B();
        f4237f = abstractC1451wM6715B;
        f4238g = new C1064e(AbstractC1451w.m6716C(d.f4245d), abstractC1451wM6716C, abstractC1451wM6715B);
        f4239h = AbstractC1451w.m6718E(2, 5, 6);
        f4240i = new AbstractC1453y.a().m6765g(5, 6).m6765g(17, 6).m6765g(7, 6).m6765g(30, 10).m6765g(18, 6).m6765g(6, 8).m6765g(8, 8).m6765g(14, 8).m6764d();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m4779b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static AbstractC1451w m4780c(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(AbstractC1798h.m8560c(12)));
        for (int i8 = 0; i8 < list.size(); i8++) {
            AudioProfile audioProfileM4771a = AbstractC1056a.m4771a(list.get(i8));
            if (audioProfileM4771a.getEncapsulationType() != 1) {
                int format = audioProfileM4771a.getFormat();
                if (AbstractC0144e0.m345M0(format) || f4240i.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) AbstractC1315o.m5662p((Set) map.get(Integer.valueOf(format)))).addAll(AbstractC1798h.m8560c(audioProfileM4771a.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(AbstractC1798h.m8560c(audioProfileM4771a.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (Map.Entry entry : map.entrySet()) {
            aVarM6726u.mo6354a(new d(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: d */
    private static AbstractC1451w m4781d(int[] iArr, int i8) {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i9 : iArr) {
            aVarM6726u.mo6354a(new d(i9, i8));
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: e */
    static C1064e m4782e(Context context, Intent intent, C7869d c7869d, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerM37385c = AbstractC7970u.m37385c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? c.m4795b(audioManagerM37385c, c7869d) : null;
        }
        AbstractC1451w abstractC1451wM4713g = audioDeviceInfo != null ? AbstractC1044P0.m4713g(audioDeviceInfo) : f4236e;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33 && (AbstractC0144e0.m355R0(context) || AbstractC0144e0.m339J0(context))) {
            return c.m4794a(audioManagerM37385c, c7869d, abstractC1451wM4713g, list);
        }
        if (m4786l(audioManagerM37385c, audioDeviceInfo)) {
            return new C1064e(AbstractC1451w.m6716C(d.f4245d), abstractC1451wM4713g, list);
        }
        AbstractC1397C.a aVar = new AbstractC1397C.a();
        aVar.mo6354a(2);
        if (i8 >= 29 && (AbstractC0144e0.m355R0(context) || AbstractC0144e0.m339J0(context))) {
            aVar.m6380i(b.m4792a(c7869d));
            return new C1064e(m4781d(AbstractC1798h.m8572o(aVar.m6381k()), 10), abstractC1451wM4713g, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z8 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z8 || m4779b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.m6380i(f4239h);
        }
        if (intent == null || z8 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C1064e(m4781d(AbstractC1798h.m8572o(aVar.m6381k()), 10), abstractC1451wM4713g, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.m6380i(AbstractC1798h.m8560c(intArrayExtra));
        }
        return new C1064e(m4781d(AbstractC1798h.m8572o(aVar.m6381k()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), abstractC1451wM4713g, list);
    }

    /* JADX INFO: renamed from: f */
    static C1064e m4783f(Context context, C7869d c7869d, AudioDeviceInfo audioDeviceInfo, List list) {
        return m4782e(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c7869d, audioDeviceInfo, list);
    }

    /* JADX INFO: renamed from: g */
    private static int m4784g(int i8, C7889x c7889x) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 <= 28) {
            if (i8 == 7) {
                i8 = 8;
            } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                i8 = 6;
            }
        }
        if (AbstractC7844B.m36653a() && i9 <= 26 && "fugu".equals(Build.DEVICE) && i8 == 1) {
            i8 = 2;
        }
        int i10 = c7889x.f34866L;
        return (i10 == -1 || c7889x.f34865K != i8) ? AbstractC0144e0.m344M(i8) : i10;
    }

    /* JADX INFO: renamed from: i */
    static Uri m4785i() {
        if (m4779b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m4786l(AudioManager audioManager, AudioDeviceInfo audioDeviceInfo) {
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? ((AudioManager) AbstractC1315o.m5662p(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (AbstractC1024F0.m4532a(audioDeviceInfo2.getType())) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064e)) {
            return false;
        }
        C1064e c1064e = (C1064e) obj;
        return AbstractC0144e0.m429t(this.f4241a, c1064e.f4241a) && this.f4242b == c1064e.f4242b && Objects.equals(this.f4243c, c1064e.f4243c) && Objects.equals(this.f4244d, c1064e.f4244d);
    }

    /* JADX INFO: renamed from: h */
    public Pair m4787h(C7889x c7889x, C7869d c7869d) {
        int iM36754f = AbstractC7848F.m36754f((String) AbstractC1315o.m5662p(c7889x.f34893q), c7889x.f34888l);
        if (!f4240i.containsKey(Integer.valueOf(iM36754f))) {
            return null;
        }
        if (iM36754f == 18 && !m4791n(18)) {
            iM36754f = 6;
        } else if ((iM36754f == 8 && !m4791n(8)) || (iM36754f == 30 && !m4791n(30))) {
            iM36754f = 7;
        }
        if (!m4791n(iM36754f)) {
            return null;
        }
        d dVar = (d) AbstractC1315o.m5662p((d) this.f4241a.get(iM36754f));
        int iM4799c = c7889x.f34865K;
        if (iM4799c == -1 || iM36754f == 18) {
            int i8 = c7889x.f34867M;
            if (i8 == -1) {
                i8 = 48000;
            }
            iM4799c = dVar.m4799c(i8, c7869d);
        } else if (!c7889x.f34893q.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!dVar.m4798d(iM4799c, c7889x)) {
                return null;
            }
        } else if (iM4799c > 10) {
            return null;
        }
        int iM4784g = m4784g(iM4799c, c7889x);
        if (iM4784g == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM36754f), Integer.valueOf(iM4784g));
    }

    public int hashCode() {
        return (((((this.f4242b * 31) + AbstractC0144e0.m432u(this.f4241a)) * 31) + Objects.hashCode(this.f4243c)) * 31) + Objects.hashCode(this.f4244d);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC1451w m4788j() {
        return this.f4244d;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC1451w m4789k() {
        return this.f4243c;
    }

    /* JADX INFO: renamed from: m */
    public boolean m4790m(C7889x c7889x, C7869d c7869d) {
        return m4787h(c7889x, c7869d) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m4791n(int i8) {
        return AbstractC0144e0.m423r(this.f4241a, i8);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f4242b + ", audioProfiles=" + this.f4241a + ", speakerLayoutChannelMasks=" + this.f4243c + ", spatializerChannelMasks=" + this.f4244d + "]";
    }

    private C1064e(List list, List list2, List list3) {
        this.f4241a = new SparseArray();
        for (int i8 = 0; i8 < list.size(); i8++) {
            d dVar = (d) list.get(i8);
            this.f4241a.put(dVar.f4246a, dVar);
        }
        int iMax = 0;
        for (int i9 = 0; i9 < this.f4241a.size(); i9++) {
            iMax = Math.max(iMax, ((d) this.f4241a.valueAt(i9)).f4247b);
        }
        this.f4242b = iMax;
        this.f4243c = AbstractC1451w.m6729x(list2);
        this.f4244d = AbstractC1451w.m6729x(list3);
    }

    /* JADX INFO: renamed from: I0.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: d */
        public static final d f4245d;

        /* JADX INFO: renamed from: a */
        public final int f4246a;

        /* JADX INFO: renamed from: b */
        public final int f4247b;

        /* JADX INFO: renamed from: c */
        private final AbstractC1397C f4248c;

        static {
            f4245d = Build.VERSION.SDK_INT >= 33 ? new d(2, m4797b(10)) : new d(2, 10);
        }

        public d(int i8, Set set) {
            this.f4246a = i8;
            AbstractC1397C abstractC1397CM6374x = AbstractC1397C.m6374x(set);
            this.f4248c = abstractC1397CM6374x;
            AbstractC1435h0 it = abstractC1397CM6374x.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f4247b = iMax;
        }

        /* JADX INFO: renamed from: b */
        private static AbstractC1397C m4797b(int i8) {
            AbstractC1397C.a aVar = new AbstractC1397C.a();
            for (int i9 = 1; i9 <= i8; i9++) {
                aVar.mo6354a(Integer.valueOf(AbstractC0144e0.m344M(i9)));
            }
            return aVar.m6381k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public boolean m4798d(int i8, C7889x c7889x) {
            if (this.f4248c == null) {
                return i8 <= this.f4247b;
            }
            int iM344M = c7889x.f34866L;
            if (iM344M == -1 || c7889x.f34865K != i8) {
                iM344M = AbstractC0144e0.m344M(i8);
            }
            if (iM344M == 0) {
                return false;
            }
            return this.f4248c.contains(Integer.valueOf(iM344M));
        }

        /* JADX INFO: renamed from: c */
        public int m4799c(int i8, C7869d c7869d) {
            if (this.f4248c != null) {
                return this.f4247b;
            }
            return Build.VERSION.SDK_INT >= 29 ? b.m4793b(this.f4246a, i8, c7869d) : ((Integer) AbstractC1315o.m5662p((Integer) C1064e.f4240i.getOrDefault(Integer.valueOf(this.f4246a), 0))).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f4246a == dVar.f4246a && this.f4247b == dVar.f4247b && Objects.equals(this.f4248c, dVar.f4248c);
        }

        public int hashCode() {
            int i8 = ((this.f4246a * 31) + this.f4247b) * 31;
            AbstractC1397C abstractC1397C = this.f4248c;
            return i8 + (abstractC1397C == null ? 0 : abstractC1397C.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f4246a + ", maxChannelCount=" + this.f4247b + ", channelMasks=" + this.f4248c + "]";
        }

        public d(int i8, int i9) {
            this.f4246a = i8;
            this.f4247b = i9;
            this.f4248c = null;
        }
    }
}
