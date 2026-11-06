package p416s7;

import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6230l;
import p361m7.InterfaceC6679d;
import p398q7.InterfaceC7058n;
import p443v7.AbstractC7618H;
import p443v7.C7615E;

/* JADX INFO: renamed from: s7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7274f {

    /* JADX INFO: renamed from: a */
    private static final C7281m f31482a = new C7281m(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f31483b = AbstractC7618H.m35197e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    private static final int f31484c = AbstractC7618H.m35197e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d */
    public static final C7615E f31485d = new C7615E("BUFFERED");

    /* JADX INFO: renamed from: e */
    private static final C7615E f31486e = new C7615E("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    private static final C7615E f31487f = new C7615E("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    private static final C7615E f31488g = new C7615E("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    private static final C7615E f31489h = new C7615E("POISONED");

    /* JADX INFO: renamed from: i */
    private static final C7615E f31490i = new C7615E("DONE_RCV");

    /* JADX INFO: renamed from: j */
    private static final C7615E f31491j = new C7615E("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    private static final C7615E f31492k = new C7615E("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    private static final C7615E f31493l = new C7615E("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    private static final C7615E f31494m = new C7615E("SUSPEND");

    /* JADX INFO: renamed from: n */
    private static final C7615E f31495n = new C7615E("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    private static final C7615E f31496o = new C7615E("FAILED");

    /* JADX INFO: renamed from: p */
    private static final C7615E f31497p = new C7615E("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    private static final C7615E f31498q = new C7615E("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    private static final C7615E f31499r = new C7615E("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    private static final C7615E f31500s = new C7615E("NO_CLOSE_CAUSE");

    /* JADX INFO: renamed from: s7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class a extends AbstractC6230l implements InterfaceC6127p {

        /* JADX INFO: renamed from: w */
        public static final a f31501w = new a();

        a() {
            super(2, AbstractC7274f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m34249n(((Number) obj).longValue(), (C7281m) obj2);
        }

        /* JADX INFO: renamed from: n */
        public final C7281m m34249n(long j8, C7281m c7281m) {
            return AbstractC7274f.m34246x(j8, c7281m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final long m34220A(int i8) {
        if (i8 == 0) {
            return 0L;
        }
        if (i8 != Integer.MAX_VALUE) {
            return i8;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m34221B(InterfaceC7058n interfaceC7058n, Object obj, InterfaceC6128q interfaceC6128q) {
        Object objMo33336q = interfaceC7058n.mo33336q(obj, null, interfaceC6128q);
        if (objMo33336q == null) {
            return false;
        }
        interfaceC7058n.mo33338w(objMo33336q);
        return true;
    }

    /* JADX INFO: renamed from: C */
    static /* synthetic */ boolean m34222C(InterfaceC7058n interfaceC7058n, Object obj, InterfaceC6128q interfaceC6128q, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            interfaceC6128q = null;
        }
        return m34221B(interfaceC7058n, obj, interfaceC6128q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final long m34244v(long j8, boolean z8) {
        return (z8 ? 4611686018427387904L : 0L) + j8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final long m34245w(long j8, int i8) {
        return (((long) i8) << 60) + j8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final C7281m m34246x(long j8, C7281m c7281m) {
        return new C7281m(j8, c7281m, c7281m.m34283y(), 0);
    }

    /* JADX INFO: renamed from: y */
    public static final InterfaceC6679d m34247y() {
        return a.f31501w;
    }

    /* JADX INFO: renamed from: z */
    public static final C7615E m34248z() {
        return f31493l;
    }
}
