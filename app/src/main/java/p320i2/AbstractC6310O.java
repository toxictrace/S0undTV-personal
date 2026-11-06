package p320i2;

import android.content.Context;
import androidx.work.C4192a;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p329j2.C6428S;

/* JADX INFO: renamed from: i2.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6310O {

    /* JADX INFO: renamed from: a */
    public static final a f28096a = new a(null);

    /* JADX INFO: renamed from: i2.O$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public AbstractC6310O m31243a(Context context) {
            AbstractC6232n.m31003e(context, "context");
            C6428S c6428sM31566l = C6428S.m31566l(context);
            AbstractC6232n.m31002d(c6428sM31566l, "getInstance(context)");
            return c6428sM31566l;
        }

        /* JADX INFO: renamed from: b */
        public void m31244b(Context context, C4192a c4192a) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(c4192a, "configuration");
            C6428S.m31563e(context, c4192a);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i2.O$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6310O m31238d(Context context) {
        return f28096a.m31243a(context);
    }

    /* JADX INFO: renamed from: e */
    public static void m31239e(Context context, C4192a c4192a) {
        f28096a.m31244b(context, c4192a);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6344z m31240a(AbstractC6311P abstractC6311P) {
        AbstractC6232n.m31003e(abstractC6311P, "request");
        return mo31241b(AbstractC2370p.m11030d(abstractC6311P));
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC6344z mo31241b(List list);

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC6344z mo31242c(String str, EnumC6327i enumC6327i, C6301F c6301f);
}
