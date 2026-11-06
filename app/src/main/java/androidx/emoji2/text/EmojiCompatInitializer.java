package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC3808e;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3809f;
import androidx.lifecycle.InterfaceC3820q;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.C4135a;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p099L.AbstractC1512t;
import p280e2.InterfaceC5969a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC5969a {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3552a implements InterfaceC3809f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC3816m f15436n;

        C3552a(AbstractC3816m abstractC3816m) {
            this.f15436n = abstractC3816m;
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        /* JADX INFO: renamed from: a */
        public void mo16826a(InterfaceC3820q interfaceC3820q) {
            EmojiCompatInitializer.this.m16825e();
            this.f15436n.mo19019c(this);
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo16827b(InterfaceC3820q interfaceC3820q) {
            AbstractC3808e.m18992a(this, interfaceC3820q);
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo16828k(InterfaceC3820q interfaceC3820q) {
            AbstractC3808e.m18994c(this, interfaceC3820q);
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        public /* synthetic */ void onDestroy(InterfaceC3820q interfaceC3820q) {
            AbstractC3808e.m18993b(this, interfaceC3820q);
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        public /* synthetic */ void onStart(InterfaceC3820q interfaceC3820q) {
            AbstractC3808e.m18995d(this, interfaceC3820q);
        }

        @Override // androidx.lifecycle.InterfaceC3809f
        public /* synthetic */ void onStop(InterfaceC3820q interfaceC3820q) {
            AbstractC3808e.m18996e(this, interfaceC3820q);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3553b extends C3561f.c {
        protected C3553b(Context context) {
            super(new C3554c(context));
            m16880b(1);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3554c implements C3561f.h {

        /* JADX INFO: renamed from: a */
        private final Context f15438a;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends C3561f.i {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C3561f.i f15439a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ThreadPoolExecutor f15440b;

            a(C3561f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f15439a = iVar;
                this.f15440b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C3561f.i
            /* JADX INFO: renamed from: a */
            public void mo16832a(Throwable th) {
                try {
                    this.f15439a.mo16832a(th);
                } finally {
                    this.f15440b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C3561f.i
            /* JADX INFO: renamed from: b */
            public void mo16833b(C3569n c3569n) {
                try {
                    this.f15439a.mo16833b(c3569n);
                } finally {
                    this.f15440b.shutdown();
                }
            }
        }

        C3554c(Context context) {
            this.f15438a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C3561f.h
        /* JADX INFO: renamed from: a */
        public void mo16830a(final C3561f.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorM16836b = AbstractC3558c.m16836b("EmojiCompatInitializer");
            threadPoolExecutorM16836b.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15480n.m16831c(iVar, threadPoolExecutorM16836b);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: c */
        public void m16831c(C3561f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C3566k c3566kM16839a = AbstractC3559d.m16839a(this.f15438a);
                if (c3566kM16839a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c3566kM16839a.m16910c(threadPoolExecutor);
                c3566kM16839a.m16879a().mo16830a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th) {
                iVar.mo16832a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class RunnableC3555d implements Runnable {
        RunnableC3555d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1512t.m6998a("EmojiCompat.EmojiCompatInitializer.run");
                if (C3561f.m16859i()) {
                    C3561f.m16855c().m16865l();
                }
            } finally {
                AbstractC1512t.m6999b();
            }
        }
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: a */
    public List mo16821a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo16822b(Context context) {
        C3561f.m16858h(new C3553b(context));
        m16824d(context);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: d */
    void m16824d(Context context) {
        AbstractC3816m abstractC3816mMo14807s = ((InterfaceC3820q) C4135a.m21706e(context).m21710f(ProcessLifecycleInitializer.class)).mo14807s();
        abstractC3816mMo14807s.mo19017a(new C3552a(abstractC3816mMo14807s));
    }

    /* JADX INFO: renamed from: e */
    void m16825e() {
        AbstractC3558c.m16837c().postDelayed(new RunnableC3555d(), 500L);
    }
}
