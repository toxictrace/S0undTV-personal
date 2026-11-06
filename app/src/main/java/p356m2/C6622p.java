package p356m2;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p320i2.AbstractC6340v;
import p320i2.C6322d;
import p320i2.EnumC6319a;
import p320i2.EnumC6341w;
import p320i2.InterfaceC6320b;
import p402r2.C7123w;

/* JADX INFO: renamed from: m2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6622p {

    /* JADX INFO: renamed from: d */
    private static final String f29296d = AbstractC6340v.m31331i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    private final ComponentName f29297a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6320b f29298b;

    /* JADX INFO: renamed from: c */
    private final boolean f29299c;

    /* JADX INFO: renamed from: m2.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29300a;

        static {
            int[] iArr = new int[EnumC6341w.values().length];
            f29300a = iArr;
            try {
                iArr[EnumC6341w.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29300a[EnumC6341w.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29300a[EnumC6341w.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29300a[EnumC6341w.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29300a[EnumC6341w.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    C6622p(Context context, InterfaceC6320b interfaceC6320b, boolean z8) {
        this.f29298b = interfaceC6320b;
        this.f29297a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f29299c = z8;
    }

    /* JADX INFO: renamed from: b */
    private static JobInfo.TriggerContentUri m32139b(C6322d.b bVar) {
        boolean zM31290b = bVar.m31290b();
        AbstractC6621o.m32138a();
        return AbstractC6620n.m32137a(bVar.m31289a(), zM31290b ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    static int m32140c(EnumC6341w enumC6341w) {
        int i8 = a.f29300a[enumC6341w.ordinal()];
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 3) {
            return 2;
        }
        if (i8 != 4) {
            if (i8 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        AbstractC6340v.m31329e().mo31332a(f29296d, "API version too low. Cannot convert network type value " + enumC6341w);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    static void m32141d(JobInfo.Builder builder, EnumC6341w enumC6341w) {
        if (Build.VERSION.SDK_INT < 30 || enumC6341w != EnumC6341w.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m32140c(enumC6341w));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: a */
    JobInfo m32142a(C7123w c7123w, int i8) {
        String strM33563k;
        C6322d c6322d = c7123w.f31024j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c7123w.f31015a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c7123w.m33558f());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c7123w.m33566n());
        JobInfo.Builder extras = new JobInfo.Builder(i8, this.f29297a).setRequiresCharging(c6322d.m31286i()).setRequiresDeviceIdle(c6322d.m31287j()).setExtras(persistableBundle);
        NetworkRequest networkRequestM31281d = c6322d.m31281d();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 28 || networkRequestM31281d == null) {
            m32141d(extras, c6322d.m31283f());
        } else {
            AbstractC6623q.m32143a(extras, networkRequestM31281d);
        }
        if (!c6322d.m31287j()) {
            extras.setBackoffCriteria(c7123w.f31027m, c7123w.f31026l == EnumC6319a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c7123w.m33556c() - this.f29298b.mo31230a(), 0L);
        if (i9 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c7123w.f31031q && this.f29299c) {
            extras.setImportantWhileForeground(true);
        }
        if (i9 >= 24 && c6322d.m31284g()) {
            Iterator it = c6322d.m31280c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m32139b((C6322d.b) it.next()));
            }
            extras.setTriggerContentUpdateDelay(c6322d.m31279b());
            extras.setTriggerContentMaxDelay(c6322d.m31278a());
        }
        extras.setPersisted(false);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            extras.setRequiresBatteryNotLow(c6322d.m31285h());
            extras.setRequiresStorageNotLow(c6322d.m31288k());
        }
        boolean z8 = c7123w.f31025k > 0;
        boolean z9 = jMax > 0;
        if (i10 >= 31 && c7123w.f31031q && !z8 && !z9) {
            extras.setExpedited(true);
        }
        if (i10 >= 35 && (strM33563k = c7123w.m33563k()) != null) {
            extras.setTraceTag(strM33563k);
        }
        return extras.build();
    }
}
