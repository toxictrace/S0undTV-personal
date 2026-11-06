package p174T2;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;

/* JADX INFO: renamed from: T2.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2448s extends Exception {

    /* JADX INFO: renamed from: t */
    private static final StackTraceElement[] f10345t = new StackTraceElement[0];

    /* JADX INFO: renamed from: n */
    private final List f10346n;

    /* JADX INFO: renamed from: o */
    private InterfaceC2253f f10347o;

    /* JADX INFO: renamed from: p */
    private EnumC2248a f10348p;

    /* JADX INFO: renamed from: q */
    private Class f10349q;

    /* JADX INFO: renamed from: r */
    private String f10350r;

    /* JADX INFO: renamed from: s */
    private Exception f10351s;

    public C2448s(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: a */
    private void m11525a(Throwable th, List list) {
        if (th instanceof C2448s) {
            Iterator it = ((C2448s) th).m11530e().iterator();
            while (it.hasNext()) {
                m11525a((Throwable) it.next(), list);
            }
        } else if (th != null) {
            list.add(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m11526b(List list, Appendable appendable) {
        try {
            m11527c(list, appendable);
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m11527c(List list, Appendable appendable) throws IOException {
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            int i9 = i8 + 1;
            appendable.append("Cause (").append(String.valueOf(i9)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = (Throwable) list.get(i8);
            if (th instanceof C2448s) {
                ((C2448s) th).m11529h(appendable);
            } else {
                m11528d(th, appendable);
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m11528d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m11529h(Appendable appendable) {
        m11528d(this, appendable);
        m11526b(m11530e(), new a(appendable));
    }

    /* JADX INFO: renamed from: e */
    public List m11530e() {
        return this.f10346n;
    }

    /* JADX INFO: renamed from: f */
    public List m11531f() {
        ArrayList arrayList = new ArrayList();
        m11525a(this, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public void m11532g(String str) {
        List listM11531f = m11531f();
        int size = listM11531f.size();
        int i8 = 0;
        while (i8 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i9 = i8 + 1;
            sb.append(i9);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), (Throwable) listM11531f.get(i8));
            i8 = i9;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f10350r);
        sb.append(this.f10349q != null ? ", " + this.f10349q : "");
        sb.append(this.f10348p != null ? ", " + this.f10348p : "");
        sb.append(this.f10347o != null ? ", " + this.f10347o : "");
        List<Throwable> listM11531f = m11531f();
        if (listM11531f.isEmpty()) {
            return sb.toString();
        }
        if (listM11531f.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(listM11531f.size());
            sb.append(" root causes:");
        }
        for (Throwable th : listM11531f) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    void m11533i(InterfaceC2253f interfaceC2253f, EnumC2248a enumC2248a) {
        m11534j(interfaceC2253f, enumC2248a, null);
    }

    /* JADX INFO: renamed from: j */
    void m11534j(InterfaceC2253f interfaceC2253f, EnumC2248a enumC2248a, Class cls) {
        this.f10347o = interfaceC2253f;
        this.f10348p = enumC2248a;
        this.f10349q = cls;
    }

    /* JADX INFO: renamed from: k */
    public void m11535k(Exception exc) {
        this.f10351s = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public C2448s(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m11529h(printStream);
    }

    public C2448s(String str, List list) {
        this.f10350r = str;
        setStackTrace(f10345t);
        this.f10346n = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m11529h(printWriter);
    }

    /* JADX INFO: renamed from: T2.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Appendable {

        /* JADX INFO: renamed from: n */
        private final Appendable f10352n;

        /* JADX INFO: renamed from: o */
        private boolean f10353o = true;

        a(Appendable appendable) {
            this.f10352n = appendable;
        }

        /* JADX INFO: renamed from: a */
        private CharSequence m11536a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c9) throws IOException {
            if (this.f10353o) {
                this.f10353o = false;
                this.f10352n.append("  ");
            }
            this.f10353o = c9 == '\n';
            this.f10352n.append(c9);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence charSequenceM11536a = m11536a(charSequence);
            return append(charSequenceM11536a, 0, charSequenceM11536a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i8, int i9) throws IOException {
            CharSequence charSequenceM11536a = m11536a(charSequence);
            boolean z8 = false;
            if (this.f10353o) {
                this.f10353o = false;
                this.f10352n.append("  ");
            }
            if (charSequenceM11536a.length() > 0 && charSequenceM11536a.charAt(i9 - 1) == '\n') {
                z8 = true;
            }
            this.f10353o = z8;
            this.f10352n.append(charSequenceM11536a, i8, i9);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
