package p239a4;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p211X3.C2835b;
import p331j4.HandlerC6480f;

/* JADX INFO: renamed from: a4.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class HandlerC3231W extends HandlerC6480f {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractC3239c f13096b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3231W(AbstractC3239c abstractC3239c, Looper looper) {
        super(looper);
        this.f13096b = abstractC3239c;
    }

    /* JADX INFO: renamed from: a */
    private static final void m14515a(Message message) {
        AbstractC3232X abstractC3232X = (AbstractC3232X) message.obj;
        abstractC3232X.mo14503b();
        abstractC3232X.m14519e();
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m14516b(Message message) {
        int i8 = message.what;
        return i8 == 2 || i8 == 1 || i8 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f13096b.f13111C.get() != message.arg1) {
            if (m14516b(message)) {
                m14515a(message);
                return;
            }
            return;
        }
        int i8 = message.what;
        if ((i8 == 1 || i8 == 7 || ((i8 == 4 && !this.f13096b.m14574t()) || message.what == 5)) && !this.f13096b.m14564f()) {
            m14515a(message);
            return;
        }
        int i9 = message.what;
        if (i9 == 4) {
            this.f13096b.f13137z = new C2835b(message.arg2);
            if (AbstractC3239c.m14537h0(this.f13096b)) {
                AbstractC3239c abstractC3239c = this.f13096b;
                if (!abstractC3239c.f13109A) {
                    abstractC3239c.m14538i0(3, null);
                    return;
                }
            }
            AbstractC3239c abstractC3239c2 = this.f13096b;
            C2835b c2835b = abstractC3239c2.f13137z != null ? abstractC3239c2.f13137z : new C2835b(8);
            this.f13096b.f13127p.mo14050b(c2835b);
            this.f13096b.m14550L(c2835b);
            return;
        }
        if (i9 == 5) {
            AbstractC3239c abstractC3239c3 = this.f13096b;
            C2835b c2835b2 = abstractC3239c3.f13137z != null ? abstractC3239c3.f13137z : new C2835b(8);
            this.f13096b.f13127p.mo14050b(c2835b2);
            this.f13096b.m14550L(c2835b2);
            return;
        }
        if (i9 == 3) {
            Object obj = message.obj;
            C2835b c2835b3 = new C2835b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f13096b.f13127p.mo14050b(c2835b3);
            this.f13096b.m14550L(c2835b3);
            return;
        }
        if (i9 == 6) {
            this.f13096b.m14538i0(5, null);
            AbstractC3239c abstractC3239c4 = this.f13096b;
            if (abstractC3239c4.f13132u != null) {
                abstractC3239c4.f13132u.mo14494a(message.arg2);
            }
            this.f13096b.m14551M(message.arg2);
            AbstractC3239c.m14536g0(this.f13096b, 5, 1, null);
            return;
        }
        if (i9 == 2 && !this.f13096b.m14567i()) {
            m14515a(message);
            return;
        }
        if (m14516b(message)) {
            ((AbstractC3232X) message.obj).m14517c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
