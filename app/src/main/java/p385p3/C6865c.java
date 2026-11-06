package p385p3;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import p394q3.InterfaceC6947a;
import p394q3.InterfaceC6948b;
import p394q3.InterfaceC6949c;
import p394q3.InterfaceC6950d;

/* JADX INFO: renamed from: p3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6865c implements InterfaceC6947a {

    /* JADX INFO: renamed from: a */
    protected InterfaceC6950d f29829a;

    /* JADX INFO: renamed from: b */
    private final Context f29830b;

    /* JADX INFO: renamed from: c */
    private AtomicReference f29831c = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    private InterfaceC6948b f29832d = new C6863a();

    /* JADX INFO: renamed from: p3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f29833n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6949c f29834o;

        a(String str, InterfaceC6949c interfaceC6949c) {
            this.f29833n = str;
            this.f29834o = interfaceC6949c;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f29833n;
            if (str == null || !str.startsWith("evgeniiJsEvaluatorException")) {
                this.f29834o.mo32966a(this.f29833n);
            } else {
                this.f29834o.mo32967b(this.f29833n.substring(27));
            }
        }
    }

    public C6865c(Context context) {
        this.f29830b = context;
    }

    /* JADX INFO: renamed from: b */
    public static String m32731b(String str) {
        return str.replace("\r", "\\r");
    }

    /* JADX INFO: renamed from: c */
    public static String m32732c(String str) {
        return str.replace("</", "<\\/");
    }

    /* JADX INFO: renamed from: d */
    public static String m32733d(String str) {
        return str.replace("\n", "\\n");
    }

    /* JADX INFO: renamed from: e */
    public static String m32734e(String str) {
        return str.replace("'", "\\'");
    }

    /* JADX INFO: renamed from: f */
    public static String m32735f(String str) {
        return str.replace("\\", "\\\\");
    }

    /* JADX INFO: renamed from: h */
    public static String m32736h(String str) {
        return String.format("%s.returnResultToJava(eval('try{%s}catch(e){\"%s\"+e}'));", "evgeniiJsEvaluator", m32731b(m32733d(m32732c(m32734e(m32735f(str))))), "evgeniiJsEvaluatorException");
    }

    @Override // p394q3.InterfaceC6947a
    /* JADX INFO: renamed from: a */
    public void mo32737a(String str) {
        InterfaceC6949c interfaceC6949c = (InterfaceC6949c) this.f29831c.getAndSet(null);
        if (interfaceC6949c == null) {
            return;
        }
        this.f29832d.mo32730a(new a(str, interfaceC6949c));
    }

    /* JADX INFO: renamed from: g */
    public void m32738g(String str, InterfaceC6949c interfaceC6949c) {
        String strM32736h = m32736h(str);
        this.f29831c.set(interfaceC6949c);
        m32739i().mo32740a(strM32736h);
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC6950d m32739i() {
        if (this.f29829a == null) {
            this.f29829a = new C6866d(this.f29830b, this);
        }
        return this.f29829a;
    }
}
