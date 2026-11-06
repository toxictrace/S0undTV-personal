package p211X3;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.AbstractActivityC3595j;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.util.AbstractC4474i;
import com.google.android.gms.common.util.AbstractC4477l;
import p018C.AbstractC0218g;
import p202W3.AbstractC2683a;
import p202W3.AbstractC2684b;
import p229Z3.AbstractC3063E;
import p229Z3.C3064F;
import p229Z3.InterfaceC3094h;
import p239a4.AbstractC3261n;
import p239a4.AbstractC3276y;
import p239a4.AbstractDialogInterfaceOnClickListenerC3211B;
import p282e4.AbstractC5983b;
import p322i4.AbstractC6357g;
import p322i4.AbstractC6358h;

/* JADX INFO: renamed from: X3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2843j extends C2844k {

    /* JADX INFO: renamed from: c */
    private String f11885c;

    /* JADX INFO: renamed from: e */
    private static final Object f11883e = new Object();

    /* JADX INFO: renamed from: f */
    private static final C2843j f11884f = new C2843j();

    /* JADX INFO: renamed from: d */
    public static final int f11882d = C2844k.f11886a;

    /* JADX INFO: renamed from: m */
    public static C2843j m13351m() {
        return f11884f;
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: b */
    public Intent mo13352b(Context context, int i8, String str) {
        return super.mo13352b(context, i8, str);
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: c */
    public PendingIntent mo13353c(Context context, int i8, int i9) {
        return super.mo13353c(context, i8, i9);
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: e */
    public final String mo13354e(int i8) {
        return super.mo13354e(i8);
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: g */
    public int mo13355g(Context context) {
        return super.mo13355g(context);
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: h */
    public int mo13356h(Context context, int i8) {
        return super.mo13356h(context, i8);
    }

    @Override // p211X3.C2844k
    /* JADX INFO: renamed from: j */
    public final boolean mo13357j(int i8) {
        return super.mo13357j(i8);
    }

    /* JADX INFO: renamed from: k */
    public Dialog m13358k(Activity activity, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        return m13362p(activity, i8, AbstractDialogInterfaceOnClickListenerC3211B.m14492b(activity, mo13352b(activity, i8, "d"), i9), onCancelListener, null);
    }

    /* JADX INFO: renamed from: l */
    public PendingIntent m13359l(Context context, C2835b c2835b) {
        return c2835b.m13341m() ? c2835b.m13340l() : mo13353c(context, c2835b.m13338d(), 0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m13360n(Activity activity, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM13358k = m13358k(activity, i8, i9, onCancelListener);
        if (dialogM13358k == null) {
            return false;
        }
        m13365s(activity, dialogM13358k, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public void m13361o(Context context, int i8) {
        m13366t(context, i8, null, m13372d(context, i8, 0, "n"));
    }

    /* JADX INFO: renamed from: p */
    final Dialog m13362p(Context context, int i8, AbstractDialogInterfaceOnClickListenerC3211B abstractDialogInterfaceOnClickListenerC3211B, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder;
        AlertDialog.Builder builder2 = null;
        if (i8 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        if ("Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(context, 5);
        }
        if (builder2 == null) {
            builder2 = builder;
            builder2 = new AlertDialog.Builder(context);
        }
        builder2 = builder;
        builder2.setMessage(AbstractC3276y.m14673c(context, i8));
        if (onCancelListener != null) {
            builder2.setOnCancelListener(onCancelListener);
        }
        String strM14672b = AbstractC3276y.m14672b(context, i8);
        DialogInterface.OnClickListener onClickListener2 = abstractDialogInterfaceOnClickListenerC3211B;
        if (strM14672b != null) {
            if (abstractDialogInterfaceOnClickListenerC3211B == null) {
                onClickListener2 = onClickListener;
            }
            builder2.setPositiveButton(strM14672b, onClickListener2);
        }
        String strM14676f = AbstractC3276y.m14676f(context, i8);
        if (strM14676f != null) {
            builder2.setTitle(strM14676f);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i8)), new IllegalArgumentException());
        return builder2.create();
    }

    /* JADX INFO: renamed from: q */
    public final Dialog m13363q(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(AbstractC3276y.m14673c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        m13365s(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    /* JADX INFO: renamed from: r */
    public final C3064F m13364r(Context context, AbstractC3063E abstractC3063E) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C3064F c3064f = new C3064F(abstractC3063E);
        AbstractC6357g.m31379n(context, c3064f, intentFilter);
        c3064f.m14054a(context);
        if (m13373i(context, "com.google.android.gms")) {
            return c3064f;
        }
        abstractC3063E.mo14053a();
        c3064f.m14055b();
        return null;
    }

    /* JADX INFO: renamed from: s */
    final void m13365s(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC3595j) {
                C2850q.m13391k2(dialog, onCancelListener).mo13393j2(((AbstractActivityC3595j) activity).m17264M(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC2836c.m13343a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    /* JADX INFO: renamed from: t */
    final void m13366t(Context context, int i8, String str, PendingIntent pendingIntent) {
        int i9;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i8), null), new IllegalArgumentException());
        if (i8 == 18) {
            m13367u(context);
            return;
        }
        if (pendingIntent == null) {
            if (i8 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM14675e = AbstractC3276y.m14675e(context, i8);
        String strM14674d = AbstractC3276y.m14674d(context, i8);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC3261n.m14643j(context.getSystemService("notification"));
        AbstractC0218g.d dVarM811n = new AbstractC0218g.d(context).m808k(true).m803e(true).m807i(strM14675e).m811n(new AbstractC0218g.b().m796h(strM14674d));
        if (AbstractC4474i.m23451c(context)) {
            AbstractC3261n.m14646m(AbstractC4477l.m23460b());
            dVarM811n.m810m(context.getApplicationInfo().icon).m809l(2);
            if (AbstractC4474i.m23452d(context)) {
                dVarM811n.m800a(AbstractC2683a.f11292a, resources.getString(AbstractC2684b.f11307o), pendingIntent);
            } else {
                dVarM811n.m805g(pendingIntent);
            }
        } else {
            dVarM811n.m810m(R.drawable.stat_sys_warning).m812o(resources.getString(AbstractC2684b.f11300h)).m813p(System.currentTimeMillis()).m805g(pendingIntent).m806h(strM14674d);
        }
        if (AbstractC4477l.m23462d()) {
            AbstractC3261n.m14646m(AbstractC4477l.m23462d());
            synchronized (f11883e) {
                str2 = this.f11885c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(AbstractC2684b.f11299g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC2842i.m13350a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            dVarM811n.m804f(str2);
        }
        Notification notificationM801b = dVarM811n.m801b();
        if (i8 == 1 || i8 == 2 || i8 == 3) {
            AbstractC2847n.f11891b.set(false);
            i9 = 10436;
        } else {
            i9 = 39789;
        }
        notificationManager.notify(i9, notificationM801b);
    }

    /* JADX INFO: renamed from: u */
    final void m13367u(Context context) {
        new HandlerC2851r(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13368v(Activity activity, InterfaceC3094h interfaceC3094h, int i8, int i9, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM13362p = m13362p(activity, i8, AbstractDialogInterfaceOnClickListenerC3211B.m14493c(interfaceC3094h, mo13352b(activity, i8, "d"), 2), onCancelListener, null);
        if (dialogM13362p == null) {
            return false;
        }
        m13365s(activity, dialogM13362p, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13369w(Context context, C2835b c2835b, int i8) {
        PendingIntent pendingIntentM13359l;
        if (AbstractC5983b.m30030a(context) || (pendingIntentM13359l = m13359l(context, c2835b)) == null) {
            return false;
        }
        m13366t(context, c2835b.m13338d(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.m23429a(context, pendingIntentM13359l, i8, true), AbstractC6358h.f28209a | 134217728));
        return true;
    }
}
