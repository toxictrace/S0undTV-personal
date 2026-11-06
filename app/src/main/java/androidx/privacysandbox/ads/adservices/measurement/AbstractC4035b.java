package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import p110M1.C1601b;
import p110M1.C1602c;
import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;

/* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4035b {

    /* JADX INFO: renamed from: a */
    public static final a f18680a = new a(null);

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8099a extends AbstractC6233o implements InterfaceC6123l {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Context f18681o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8099a(Context context) {
                super(1);
                this.f18681o = context;
            }

            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C4037d mo103a(Context context) {
                AbstractC6232n.m31003e(context, "it");
                return new C4037d(this.f18681o);
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC4035b m20579a(Context context) {
            AbstractC6232n.m31003e(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("AdServicesInfo.version=");
            C1601b c1601b = C1601b.f6913a;
            sb.append(c1601b.m7502a());
            Log.d("MeasurementManager", sb.toString());
            if (c1601b.m7502a() >= 5) {
                return new C4040g(context);
            }
            if (c1601b.m7503b() >= 9) {
                return (AbstractC4035b) C1602c.f6916a.m7506a(context, "MeasurementManager", new C8099a(context));
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo20572a(AbstractC4034a abstractC4034a, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: b */
    public abstract Object mo20573b(InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: c */
    public abstract Object mo20574c(Uri uri, InputEvent inputEvent, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: d */
    public abstract Object mo20575d(AbstractC4046m abstractC4046m, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: e */
    public abstract Object mo20576e(Uri uri, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: f */
    public abstract Object mo20577f(AbstractC4047n abstractC4047n, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: g */
    public abstract Object mo20578g(AbstractC4048o abstractC4048o, InterfaceC2717e interfaceC2717e);
}
