package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p126O.AbstractC1770h;
import p408s.C7162b;

/* JADX INFO: renamed from: androidx.emoji2.text.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3561f {

    /* JADX INFO: renamed from: o */
    private static final Object f15446o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Object f15447p = new Object();

    /* JADX INFO: renamed from: q */
    private static volatile C3561f f15448q;

    /* JADX INFO: renamed from: b */
    private final Set f15450b;

    /* JADX INFO: renamed from: e */
    private final b f15453e;

    /* JADX INFO: renamed from: f */
    final h f15454f;

    /* JADX INFO: renamed from: g */
    private final j f15455g;

    /* JADX INFO: renamed from: h */
    final boolean f15456h;

    /* JADX INFO: renamed from: i */
    final boolean f15457i;

    /* JADX INFO: renamed from: j */
    final int[] f15458j;

    /* JADX INFO: renamed from: k */
    private final boolean f15459k;

    /* JADX INFO: renamed from: l */
    private final int f15460l;

    /* JADX INFO: renamed from: m */
    private final int f15461m;

    /* JADX INFO: renamed from: n */
    private final e f15462n;

    /* JADX INFO: renamed from: a */
    private final ReadWriteLock f15449a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    private volatile int f15451c = 3;

    /* JADX INFO: renamed from: d */
    private final Handler f15452d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.emoji2.text.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends b {

        /* JADX INFO: renamed from: b */
        private volatile C3564i f15463b;

        /* JADX INFO: renamed from: c */
        private volatile C3569n f15464c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8088a extends i {
            C8088a() {
            }

            @Override // androidx.emoji2.text.C3561f.i
            /* JADX INFO: renamed from: a */
            public void mo16832a(Throwable th) {
                a.this.f15466a.m16866n(th);
            }

            @Override // androidx.emoji2.text.C3561f.i
            /* JADX INFO: renamed from: b */
            public void mo16833b(C3569n c3569n) {
                a.this.m16878d(c3569n);
            }
        }

        a(C3561f c3561f) {
            super(c3561f);
        }

        @Override // androidx.emoji2.text.C3561f.b
        /* JADX INFO: renamed from: a */
        void mo16875a() {
            try {
                this.f15466a.f15454f.mo16830a(new C8088a());
            } catch (Throwable th) {
                this.f15466a.m16866n(th);
            }
        }

        @Override // androidx.emoji2.text.C3561f.b
        /* JADX INFO: renamed from: b */
        CharSequence mo16876b(CharSequence charSequence, int i8, int i9, int i10, boolean z8) {
            return this.f15463b.m16893h(charSequence, i8, i9, i10, z8);
        }

        @Override // androidx.emoji2.text.C3561f.b
        /* JADX INFO: renamed from: c */
        void mo16877c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f15464c.m16931e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f15466a.f15456h);
        }

        /* JADX INFO: renamed from: d */
        void m16878d(C3569n c3569n) {
            if (c3569n == null) {
                this.f15466a.m16866n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f15464c = c3569n;
            C3569n c3569n2 = this.f15464c;
            j jVar = this.f15466a.f15455g;
            e eVar = this.f15466a.f15462n;
            C3561f c3561f = this.f15466a;
            this.f15463b = new C3564i(c3569n2, jVar, eVar, c3561f.f15457i, c3561f.f15458j, AbstractC3563h.m16882a());
            this.f15466a.m16867o();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        final C3561f f15466a;

        b(C3561f c3561f) {
            this.f15466a = c3561f;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo16875a();

        /* JADX INFO: renamed from: b */
        abstract CharSequence mo16876b(CharSequence charSequence, int i8, int i9, int i10, boolean z8);

        /* JADX INFO: renamed from: c */
        abstract void mo16877c(EditorInfo editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        final h f15467a;

        /* JADX INFO: renamed from: b */
        j f15468b;

        /* JADX INFO: renamed from: c */
        boolean f15469c;

        /* JADX INFO: renamed from: d */
        boolean f15470d;

        /* JADX INFO: renamed from: e */
        int[] f15471e;

        /* JADX INFO: renamed from: f */
        Set f15472f;

        /* JADX INFO: renamed from: g */
        boolean f15473g;

        /* JADX INFO: renamed from: h */
        int f15474h = -16711936;

        /* JADX INFO: renamed from: i */
        int f15475i = 0;

        /* JADX INFO: renamed from: j */
        e f15476j = new C3560e();

        protected c(h hVar) {
            AbstractC1770h.m8444h(hVar, "metadataLoader cannot be null.");
            this.f15467a = hVar;
        }

        /* JADX INFO: renamed from: a */
        protected final h m16879a() {
            return this.f15467a;
        }

        /* JADX INFO: renamed from: b */
        public c m16880b(int i8) {
            this.f15475i = i8;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d implements j {
        @Override // androidx.emoji2.text.C3561f.j
        /* JADX INFO: renamed from: a */
        public AbstractC3565j mo16881a(C3571p c3571p) {
            return new C3572q(c3571p);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo16852a(CharSequence charSequence, int i8, int i9, int i10);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: n */
        private final List f15477n;

        /* JADX INFO: renamed from: o */
        private final Throwable f15478o;

        /* JADX INFO: renamed from: p */
        private final int f15479p;

        g(f fVar, int i8) {
            this(Arrays.asList((f) AbstractC1770h.m8444h(fVar, "initCallback cannot be null")), i8, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f15477n.size();
            int i8 = 0;
            if (this.f15479p != 1) {
                while (i8 < size) {
                    ((f) this.f15477n.get(i8)).mo15244a(this.f15478o);
                    i8++;
                }
            } else {
                while (i8 < size) {
                    ((f) this.f15477n.get(i8)).mo15245b();
                    i8++;
                }
            }
        }

        g(Collection collection, int i8) {
            this(collection, i8, null);
        }

        g(Collection collection, int i8, Throwable th) {
            AbstractC1770h.m8444h(collection, "initCallbacks cannot be null");
            this.f15477n = new ArrayList(collection);
            this.f15479p = i8;
            this.f15478o = th;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo16830a(i iVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class i {
        /* JADX INFO: renamed from: a */
        public abstract void mo16832a(Throwable th);

        /* JADX INFO: renamed from: b */
        public abstract void mo16833b(C3569n c3569n);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface j {
        /* JADX INFO: renamed from: a */
        AbstractC3565j mo16881a(C3571p c3571p);
    }

    private C3561f(c cVar) {
        this.f15456h = cVar.f15469c;
        this.f15457i = cVar.f15470d;
        this.f15458j = cVar.f15471e;
        this.f15459k = cVar.f15473g;
        this.f15460l = cVar.f15474h;
        this.f15454f = cVar.f15467a;
        this.f15461m = cVar.f15475i;
        this.f15462n = cVar.f15476j;
        C7162b c7162b = new C7162b();
        this.f15450b = c7162b;
        j jVar = cVar.f15468b;
        this.f15455g = jVar == null ? new d() : jVar;
        Set set = cVar.f15472f;
        if (set != null && !set.isEmpty()) {
            c7162b.addAll(cVar.f15472f);
        }
        this.f15453e = new a(this);
        m16861m();
    }

    /* JADX INFO: renamed from: c */
    public static C3561f m16855c() {
        C3561f c3561f;
        synchronized (f15446o) {
            c3561f = f15448q;
            AbstractC1770h.m8445i(c3561f != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c3561f;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m16856f(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z8) {
        return C3564i.m16886b(inputConnection, editable, i8, i9, z8);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m16857g(Editable editable, int i8, KeyEvent keyEvent) {
        return C3564i.m16887c(editable, i8, keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public static C3561f m16858h(c cVar) {
        C3561f c3561f;
        C3561f c3561f2 = f15448q;
        if (c3561f2 != null) {
            return c3561f2;
        }
        synchronized (f15446o) {
            try {
                c3561f = f15448q;
                if (c3561f == null) {
                    c3561f = new C3561f(cVar);
                    f15448q = c3561f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3561f;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m16859i() {
        return f15448q != null;
    }

    /* JADX INFO: renamed from: k */
    private boolean m16860k() {
        return m16863e() == 1;
    }

    /* JADX INFO: renamed from: m */
    private void m16861m() {
        this.f15449a.writeLock().lock();
        try {
            if (this.f15461m == 0) {
                this.f15451c = 0;
            }
            this.f15449a.writeLock().unlock();
            if (m16863e() == 0) {
                this.f15453e.mo16875a();
            }
        } catch (Throwable th) {
            this.f15449a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m16862d() {
        return this.f15460l;
    }

    /* JADX INFO: renamed from: e */
    public int m16863e() {
        this.f15449a.readLock().lock();
        try {
            return this.f15451c;
        } finally {
            this.f15449a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m16864j() {
        return this.f15459k;
    }

    /* JADX INFO: renamed from: l */
    public void m16865l() {
        AbstractC1770h.m8445i(this.f15461m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m16860k()) {
            return;
        }
        this.f15449a.writeLock().lock();
        try {
            if (this.f15451c == 0) {
                this.f15449a.writeLock().unlock();
                return;
            }
            this.f15451c = 0;
            this.f15449a.writeLock().unlock();
            this.f15453e.mo16875a();
        } catch (Throwable th) {
            this.f15449a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    void m16866n(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f15449a.writeLock().lock();
        try {
            this.f15451c = 2;
            arrayList.addAll(this.f15450b);
            this.f15450b.clear();
            this.f15449a.writeLock().unlock();
            this.f15452d.post(new g(arrayList, this.f15451c, th));
        } catch (Throwable th2) {
            this.f15449a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    void m16867o() {
        ArrayList arrayList = new ArrayList();
        this.f15449a.writeLock().lock();
        try {
            this.f15451c = 1;
            arrayList.addAll(this.f15450b);
            this.f15450b.clear();
            this.f15449a.writeLock().unlock();
            this.f15452d.post(new g(arrayList, this.f15451c));
        } catch (Throwable th) {
            this.f15449a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m16868p(CharSequence charSequence) {
        return m16869q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m16869q(CharSequence charSequence, int i8, int i9) {
        return m16870r(charSequence, i8, i9, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m16870r(CharSequence charSequence, int i8, int i9, int i10) {
        return m16871s(charSequence, i8, i9, i10, 0);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m16871s(CharSequence charSequence, int i8, int i9, int i10, int i11) {
        boolean z8;
        AbstractC1770h.m8445i(m16860k(), "Not initialized yet");
        AbstractC1770h.m8441e(i8, "start cannot be negative");
        AbstractC1770h.m8441e(i9, "end cannot be negative");
        AbstractC1770h.m8441e(i10, "maxEmojiCount cannot be negative");
        AbstractC1770h.m8438b(i8 <= i9, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        AbstractC1770h.m8438b(i8 <= charSequence.length(), "start should be < than charSequence length");
        AbstractC1770h.m8438b(i9 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i8 == i9) {
            return charSequence;
        }
        if (i11 != 1) {
            z8 = i11 != 2 ? this.f15456h : false;
        } else {
            z8 = true;
        }
        return this.f15453e.mo16876b(charSequence, i8, i9, i10, z8);
    }

    /* JADX INFO: renamed from: t */
    public void m16872t(f fVar) {
        AbstractC1770h.m8444h(fVar, "initCallback cannot be null");
        this.f15449a.writeLock().lock();
        try {
            if (this.f15451c == 1 || this.f15451c == 2) {
                this.f15452d.post(new g(fVar, this.f15451c));
            } else {
                this.f15450b.add(fVar);
            }
        } finally {
            this.f15449a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m16873u(f fVar) {
        AbstractC1770h.m8444h(fVar, "initCallback cannot be null");
        this.f15449a.writeLock().lock();
        try {
            this.f15450b.remove(fVar);
        } finally {
            this.f15449a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m16874v(EditorInfo editorInfo) {
        if (!m16860k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f15453e.mo16877c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class f {
        /* JADX INFO: renamed from: b */
        public void mo15245b() {
        }

        /* JADX INFO: renamed from: a */
        public void mo15244a(Throwable th) {
        }
    }
}
