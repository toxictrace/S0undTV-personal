package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p054G.AbstractC0574C;
import p099L.AbstractC1512t;
import p108M.AbstractC1592j;
import p108M.C1588f;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.emoji2.text.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3566k extends C3561f.c {

    /* JADX INFO: renamed from: k */
    private static final a f15504k = new a();

    /* JADX INFO: renamed from: androidx.emoji2.text.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public Typeface m16911a(Context context, AbstractC1592j.b bVar) {
            return AbstractC1592j.m7448a(context, null, new AbstractC1592j.b[]{bVar});
        }

        /* JADX INFO: renamed from: b */
        public AbstractC1592j.a m16912b(Context context, C1588f c1588f) {
            return AbstractC1592j.m7449b(context, null, c1588f);
        }

        /* JADX INFO: renamed from: c */
        public void m16913c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.emoji2.text.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements C3561f.h {

        /* JADX INFO: renamed from: a */
        private final Context f15505a;

        /* JADX INFO: renamed from: b */
        private final C1588f f15506b;

        /* JADX INFO: renamed from: c */
        private final a f15507c;

        /* JADX INFO: renamed from: d */
        private final Object f15508d = new Object();

        /* JADX INFO: renamed from: e */
        private Handler f15509e;

        /* JADX INFO: renamed from: f */
        private Executor f15510f;

        /* JADX INFO: renamed from: g */
        private ThreadPoolExecutor f15511g;

        /* JADX INFO: renamed from: h */
        C3561f.i f15512h;

        /* JADX INFO: renamed from: i */
        private ContentObserver f15513i;

        /* JADX INFO: renamed from: j */
        private Runnable f15514j;

        b(Context context, C1588f c1588f, a aVar) {
            AbstractC1770h.m8444h(context, "Context cannot be null");
            AbstractC1770h.m8444h(c1588f, "FontRequest cannot be null");
            this.f15505a = context.getApplicationContext();
            this.f15506b = c1588f;
            this.f15507c = aVar;
        }

        /* JADX INFO: renamed from: b */
        private void m16914b() {
            synchronized (this.f15508d) {
                try {
                    this.f15512h = null;
                    ContentObserver contentObserver = this.f15513i;
                    if (contentObserver != null) {
                        this.f15507c.m16913c(this.f15505a, contentObserver);
                        this.f15513i = null;
                    }
                    Handler handler = this.f15509e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f15514j);
                    }
                    this.f15509e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f15511g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f15510f = null;
                    this.f15511g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private AbstractC1592j.b m16915e() {
            try {
                AbstractC1592j.a aVarM16912b = this.f15507c.m16912b(this.f15505a, this.f15506b);
                if (aVarM16912b.m7455e() == 0) {
                    AbstractC1592j.b[] bVarArrM7453c = aVarM16912b.m7453c();
                    if (bVarArrM7453c == null || bVarArrM7453c.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrM7453c[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarM16912b.m7455e() + ")");
            } catch (PackageManager.NameNotFoundException e9) {
                throw new RuntimeException("provider not found", e9);
            }
        }

        @Override // androidx.emoji2.text.C3561f.h
        /* JADX INFO: renamed from: a */
        public void mo16830a(C3561f.i iVar) {
            AbstractC1770h.m8444h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f15508d) {
                this.f15512h = iVar;
            }
            m16917d();
        }

        /* JADX INFO: renamed from: c */
        void m16916c() {
            synchronized (this.f15508d) {
                try {
                    if (this.f15512h == null) {
                        return;
                    }
                    try {
                        AbstractC1592j.b bVarM16915e = m16915e();
                        int iM7457a = bVarM16915e.m7457a();
                        if (iM7457a == 2) {
                            synchronized (this.f15508d) {
                            }
                        }
                        if (iM7457a != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM7457a + ")");
                        }
                        try {
                            AbstractC1512t.m6998a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM16911a = this.f15507c.m16911a(this.f15505a, bVarM16915e);
                            ByteBuffer byteBufferM2696f = AbstractC0574C.m2696f(this.f15505a, null, bVarM16915e.m7460d());
                            if (byteBufferM2696f == null || typefaceM16911a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C3569n c3569nM16928b = C3569n.m16928b(typefaceM16911a, byteBufferM2696f);
                            AbstractC1512t.m6999b();
                            synchronized (this.f15508d) {
                                try {
                                    C3561f.i iVar = this.f15512h;
                                    if (iVar != null) {
                                        iVar.mo16833b(c3569nM16928b);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            m16914b();
                        } catch (Throwable th2) {
                            AbstractC1512t.m6999b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f15508d) {
                            try {
                                C3561f.i iVar2 = this.f15512h;
                                if (iVar2 != null) {
                                    iVar2.mo16832a(th3);
                                }
                                m16914b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m16917d() {
            synchronized (this.f15508d) {
                try {
                    if (this.f15512h == null) {
                        return;
                    }
                    if (this.f15510f == null) {
                        ThreadPoolExecutor threadPoolExecutorM16836b = AbstractC3558c.m16836b("emojiCompat");
                        this.f15511g = threadPoolExecutorM16836b;
                        this.f15510f = threadPoolExecutorM16836b;
                    }
                    this.f15510f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f15515n.m16916c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m16918f(Executor executor) {
            synchronized (this.f15508d) {
                this.f15510f = executor;
            }
        }
    }

    public C3566k(Context context, C1588f c1588f) {
        super(new b(context, c1588f, f15504k));
    }

    /* JADX INFO: renamed from: c */
    public C3566k m16910c(Executor executor) {
        ((b) m16879a()).m16918f(executor);
        return this;
    }
}
