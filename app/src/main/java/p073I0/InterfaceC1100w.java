package p073I0;

import android.media.AudioDeviceInfo;
import java.util.Objects;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;
import p463y0.C7869d;
import p463y0.C7889x;

/* JADX INFO: renamed from: I0.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1100w {

    /* JADX INFO: renamed from: I0.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends Exception {
        public b(String str) {
            super((String) AbstractC1315o.m5662p(str));
        }
    }

    /* JADX INFO: renamed from: I0.w$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C7889x f4330a;

        /* JADX INFO: renamed from: b */
        public final C7869d f4331b;

        /* JADX INFO: renamed from: c */
        public final AudioDeviceInfo f4332c;

        /* JADX INFO: renamed from: d */
        public final boolean f4333d;

        /* JADX INFO: renamed from: e */
        public final boolean f4334e;

        /* JADX INFO: renamed from: f */
        public final boolean f4335f;

        /* JADX INFO: renamed from: g */
        public final int f4336g;

        /* JADX INFO: renamed from: h */
        public final int f4337h;

        /* JADX INFO: renamed from: i */
        public final boolean f4338i;

        /* JADX INFO: renamed from: j */
        public final int f4339j;

        /* JADX INFO: renamed from: I0.w$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final C7889x f4340a;

            /* JADX INFO: renamed from: c */
            private AudioDeviceInfo f4342c;

            /* JADX INFO: renamed from: d */
            private boolean f4343d;

            /* JADX INFO: renamed from: e */
            private boolean f4344e;

            /* JADX INFO: renamed from: f */
            private boolean f4345f;

            /* JADX INFO: renamed from: i */
            private boolean f4348i;

            /* JADX INFO: renamed from: b */
            private C7869d f4341b = C7869d.f34733i;

            /* JADX INFO: renamed from: g */
            private int f4346g = 0;

            /* JADX INFO: renamed from: h */
            private int f4347h = -1;

            /* JADX INFO: renamed from: j */
            private int f4349j = -1;

            public a(C7889x c7889x) {
                this.f4340a = c7889x;
            }

            /* JADX INFO: renamed from: k */
            public c m4907k() {
                return new c(this);
            }

            /* JADX INFO: renamed from: l */
            public a m4908l(C7869d c7869d) {
                this.f4341b = c7869d;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public a m4909m(int i8) {
                this.f4346g = i8;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public a m4910n(boolean z8) {
                this.f4343d = z8;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public a m4911o(boolean z8) {
                this.f4345f = z8;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public a m4912p(boolean z8) {
                this.f4344e = z8;
                return this;
            }

            /* JADX INFO: renamed from: q */
            public a m4913q(boolean z8) {
                this.f4348i = z8;
                return this;
            }

            /* JADX INFO: renamed from: r */
            public a m4914r(int i8) {
                this.f4349j = i8;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public a m4915s(AudioDeviceInfo audioDeviceInfo) {
                this.f4342c = audioDeviceInfo;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public a m4916t(int i8) {
                this.f4347h = i8;
                return this;
            }
        }

        private c(a aVar) {
            this.f4330a = aVar.f4340a;
            this.f4331b = aVar.f4341b;
            this.f4332c = aVar.f4342c;
            this.f4333d = aVar.f4343d;
            this.f4334e = aVar.f4344e;
            this.f4335f = aVar.f4345f;
            this.f4336g = aVar.f4346g;
            this.f4337h = aVar.f4347h;
            this.f4338i = aVar.f4348i;
            this.f4339j = aVar.f4349j;
        }
    }

    /* JADX INFO: renamed from: I0.w$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: e */
        public static final d f4350e = new a().m4921e();

        /* JADX INFO: renamed from: a */
        public final boolean f4351a;

        /* JADX INFO: renamed from: b */
        public final boolean f4352b;

        /* JADX INFO: renamed from: c */
        public final boolean f4353c;

        /* JADX INFO: renamed from: d */
        public final int f4354d;

        /* JADX INFO: renamed from: I0.w$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private boolean f4355a;

            /* JADX INFO: renamed from: b */
            private boolean f4356b;

            /* JADX INFO: renamed from: c */
            private boolean f4357c;

            /* JADX INFO: renamed from: d */
            private int f4358d = 0;

            /* JADX INFO: renamed from: e */
            public d m4921e() {
                if (this.f4355a || !(this.f4356b || this.f4357c)) {
                    return new d(this);
                }
                throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            }

            /* JADX INFO: renamed from: f */
            public a m4922f(int i8) {
                this.f4358d = i8;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public a m4923g(boolean z8) {
                this.f4355a = z8;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m4924h(boolean z8) {
                this.f4356b = z8;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m4925i(boolean z8) {
                this.f4357c = z8;
                return this;
            }
        }

        private d(a aVar) {
            this.f4351a = aVar.f4355a;
            this.f4352b = aVar.f4356b;
            this.f4353c = aVar.f4357c;
            this.f4354d = aVar.f4358d;
        }
    }

    /* JADX INFO: renamed from: I0.w$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e extends Exception {
        public e() {
        }

        public e(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: renamed from: I0.w$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo4396a();
    }

    /* JADX INFO: renamed from: I0.w$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final int f4359a;

        /* JADX INFO: renamed from: b */
        public final int f4360b;

        /* JADX INFO: renamed from: c */
        public final int f4361c;

        /* JADX INFO: renamed from: d */
        public final boolean f4362d;

        /* JADX INFO: renamed from: e */
        public final boolean f4363e;

        /* JADX INFO: renamed from: f */
        public final int f4364f;

        /* JADX INFO: renamed from: g */
        public final C7869d f4365g;

        /* JADX INFO: renamed from: h */
        public final int f4366h;

        /* JADX INFO: renamed from: i */
        public final int f4367i;

        /* JADX INFO: renamed from: j */
        public final boolean f4368j;

        /* JADX INFO: renamed from: k */
        public final boolean f4369k;

        /* JADX INFO: renamed from: I0.w$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private int f4370a;

            /* JADX INFO: renamed from: b */
            private int f4371b;

            /* JADX INFO: renamed from: c */
            private int f4372c;

            /* JADX INFO: renamed from: d */
            private boolean f4373d;

            /* JADX INFO: renamed from: e */
            private boolean f4374e;

            /* JADX INFO: renamed from: f */
            private int f4375f;

            /* JADX INFO: renamed from: g */
            private C7869d f4376g;

            /* JADX INFO: renamed from: h */
            private int f4377h;

            /* JADX INFO: renamed from: i */
            private int f4378i;

            /* JADX INFO: renamed from: j */
            private boolean f4379j;

            /* JADX INFO: renamed from: k */
            private boolean f4380k;

            /* JADX INFO: renamed from: l */
            public g m4938l() {
                return new g(this);
            }

            /* JADX INFO: renamed from: m */
            public a m4939m(C7869d c7869d) {
                this.f4376g = c7869d;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public a m4940n(int i8) {
                this.f4377h = i8;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public a m4941o(int i8) {
                this.f4375f = i8;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public a m4942p(int i8) {
                this.f4372c = i8;
                return this;
            }

            /* JADX INFO: renamed from: q */
            public a m4943q(int i8) {
                this.f4370a = i8;
                return this;
            }

            /* JADX INFO: renamed from: r */
            public a m4944r(boolean z8) {
                this.f4374e = z8;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public a m4945s(boolean z8) {
                this.f4373d = z8;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public a m4946t(int i8) {
                this.f4371b = i8;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public a m4947u(boolean z8) {
                this.f4380k = z8;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public a m4948v(boolean z8) {
                this.f4379j = z8;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public a m4949w(int i8) {
                this.f4378i = i8;
                return this;
            }

            public a() {
                this.f4376g = C7869d.f34733i;
                this.f4377h = 0;
                this.f4378i = -1;
            }

            private a(g gVar) {
                this.f4370a = gVar.f4359a;
                this.f4371b = gVar.f4360b;
                this.f4372c = gVar.f4361c;
                this.f4373d = gVar.f4362d;
                this.f4374e = gVar.f4363e;
                this.f4375f = gVar.f4364f;
                this.f4376g = gVar.f4365g;
                this.f4377h = gVar.f4366h;
                this.f4378i = gVar.f4367i;
                this.f4379j = gVar.f4368j;
                this.f4380k = gVar.f4369k;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m4926a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.f4359a == gVar.f4359a && this.f4360b == gVar.f4360b && this.f4361c == gVar.f4361c && this.f4362d == gVar.f4362d && this.f4363e == gVar.f4363e && this.f4364f == gVar.f4364f && this.f4366h == gVar.f4366h && this.f4367i == gVar.f4367i && this.f4368j == gVar.f4368j && this.f4369k == gVar.f4369k && this.f4365g.equals(gVar.f4365g)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f4359a), Integer.valueOf(this.f4360b), Integer.valueOf(this.f4361c), Boolean.valueOf(this.f4362d), Boolean.valueOf(this.f4363e), Integer.valueOf(this.f4364f), this.f4365g, Integer.valueOf(this.f4366h), Integer.valueOf(this.f4367i), Boolean.valueOf(this.f4369k), Boolean.valueOf(this.f4368j));
        }

        private g(a aVar) {
            this.f4359a = aVar.f4370a;
            this.f4360b = aVar.f4371b;
            this.f4361c = aVar.f4372c;
            this.f4362d = aVar.f4373d;
            this.f4363e = aVar.f4374e;
            this.f4364f = aVar.f4375f;
            this.f4365g = aVar.f4376g;
            this.f4366h = aVar.f4377h;
            this.f4367i = aVar.f4378i;
            this.f4368j = aVar.f4379j;
            this.f4369k = aVar.f4380k;
        }
    }

    /* JADX INFO: renamed from: b */
    void mo4858b();

    /* JADX INFO: renamed from: j */
    void mo4861j(InterfaceC0149h interfaceC0149h);

    /* JADX INFO: renamed from: k */
    void mo4862k(f fVar);

    /* JADX INFO: renamed from: l */
    g mo4863l(c cVar);

    /* JADX INFO: renamed from: m */
    d mo4864m(c cVar);

    /* JADX INFO: renamed from: n */
    boolean mo4865n();

    /* JADX INFO: renamed from: o */
    InterfaceC1098v mo4866o(g gVar);
}
