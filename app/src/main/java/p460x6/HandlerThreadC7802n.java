package p460x6;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;

/* JADX INFO: renamed from: x6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerThreadC7802n extends HandlerThread {

    /* JADX INFO: renamed from: n */
    public Handler f33963n;

    /* JADX INFO: renamed from: o */
    private WeakReference f33964o;

    /* JADX INFO: renamed from: p */
    private C7804p f33965p;

    /* JADX INFO: renamed from: q */
    private int f33966q;

    /* JADX INFO: renamed from: r */
    private String f33967r;

    /* JADX INFO: renamed from: s */
    private C7795g f33968s;

    /* JADX INFO: renamed from: t */
    private String[] f33969t;

    /* JADX INFO: renamed from: x6.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Handler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7795g f33970a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f33971b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ HandlerThreadC7802n f33972c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HandlerThreadC7802n handlerThreadC7802n, Looper looper, C7795g c7795g, int i8) {
            super(looper);
            this.f33970a = c7795g;
            this.f33971b = i8;
            this.f33972c = handlerThreadC7802n;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m36398a(a aVar, Message message) {
            if (aVar.f33972c.f33964o == null || aVar.f33972c.f33964o.get() == null) {
                return;
            }
            ((Handler) aVar.f33972c.f33964o.get()).sendMessage(message);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                if (message.arg1 == 1) {
                    C7799k c7799k = (C7799k) message.obj;
                    if (this.f33972c.m36391l(c7799k)) {
                        return;
                    }
                    if (this.f33970a == null || (!this.f33972c.m36396q(c7799k) && !this.f33972c.m36397r(c7799k) && !this.f33972c.m36395p(c7799k) && !this.f33972c.m36393n(c7799k) && !this.f33972c.m36392m(c7799k) && !this.f33972c.m36394o(c7799k))) {
                        this.f33972c.f33965p.m36408d(c7799k);
                        if (c7799k.m36304b().length() == 0) {
                            return;
                        }
                        final Message messageObtain = Message.obtain();
                        messageObtain.obj = c7799k;
                        messageObtain.arg1 = 1;
                        if (this.f33972c.f33964o == null || this.f33972c.f33964o.get() == null) {
                            return;
                        }
                        if (this.f33971b != 0 && !c7799k.m36322t()) {
                            new Handler().postDelayed(new Runnable() { // from class: x6.m
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HandlerThreadC7802n.a.m36398a(this.f33961n, messageObtain);
                                }
                            }, this.f33972c.f33966q);
                            return;
                        }
                        ((Handler) this.f33972c.f33964o.get()).sendMessage(messageObtain);
                    }
                }
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                e9.printStackTrace();
            }
        }
    }

    public HandlerThreadC7802n(WeakReference weakReference, WeakReference weakReference2, int i8, int i9, C7795g c7795g, int i10, String str, boolean z8) {
        super("ChatMessageConstructor");
        this.f33969t = new String[]{"░", "⣿", "▤", "▊", "⠄", "⠈", "▧", "⢻", "⢿", "⣠", "⣴", "⣴", "⣶", "⣀", "☒", "⌧", "▎", "▂", "▔"};
        this.f33967r = str;
        this.f33964o = weakReference2;
        this.f33965p = new C7804p(weakReference, i8, i9, z8);
        this.f33968s = c7795g;
        this.f33966q = i10;
        start();
        a aVar = new a(this, getLooper(), c7795g, i10);
        this.f33963n = aVar;
        aVar.post(new Runnable() { // from class: x6.l
            @Override // java.lang.Runnable
            public final void run() {
                HandlerThreadC7802n.m36380a(this.f33960n);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m36380a(HandlerThreadC7802n handlerThreadC7802n) {
        handlerThreadC7802n.getClass();
        Thread.currentThread().setName("Thread ChatMessageConstructor " + handlerThreadC7802n.f33967r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public boolean m36391l(C7799k c7799k) {
        for (String str : this.f33969t) {
            if (c7799k.m36308f().contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public boolean m36392m(C7799k c7799k) {
        if (this.f33968s.m36223a()) {
            if (c7799k.m36318p()) {
                return true;
            }
            if (c7799k.m36311i() != null && AbstractC7803o.m36399a().contains(c7799k.m36311i())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public boolean m36393n(C7799k c7799k) {
        return !this.f33968s.m36224b() && c7799k.m36315m() == AbstractC1641d.o.GIFTED_SUB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public boolean m36394o(C7799k c7799k) {
        return this.f33968s.m36225c() && !c7799k.m36316n() && c7799k.m36327y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public boolean m36395p(C7799k c7799k) {
        return !this.f33968s.m36226d() && c7799k.m36315m() == AbstractC1641d.o.NORMAL_SUB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m36396q(C7799k c7799k) {
        if (this.f33968s.m36227e() != null && c7799k.m36311i() != null && !c7799k.m36316n()) {
            for (String str : this.f33968s.m36227e()) {
                if (c7799k.m36311i().toLowerCase().equals(str.toLowerCase())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public boolean m36397r(C7799k c7799k) {
        if (this.f33968s.m36228f().length() != 0 && c7799k.m36308f() != null && !c7799k.m36316n()) {
            try {
                if (Pattern.compile("\\b(" + this.f33968s.m36228f() + ")\\b", 2).matcher(c7799k.m36308f()).find()) {
                    return true;
                }
            } catch (PatternSyntaxException unused) {
            }
        }
        return false;
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        this.f33963n = new Handler();
        return super.quit();
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        this.f33963n = new Handler();
        return super.quitSafely();
    }
}
