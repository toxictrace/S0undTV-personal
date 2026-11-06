package p264c7;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import p160R6.C2280l;
import p169S6.AbstractC2357c;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p370n7.InterfaceC6743d;

/* JADX INFO: renamed from: c7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4376f implements InterfaceC6743d {

    /* JADX INFO: renamed from: a */
    private final File f20309a;

    /* JADX INFO: renamed from: b */
    private final EnumC4377g f20310b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6123l f20311c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6123l f20312d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6127p f20313e;

    /* JADX INFO: renamed from: f */
    private final int f20314f;

    /* JADX INFO: renamed from: c7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            AbstractC6232n.m31003e(file, "rootDir");
        }
    }

    /* JADX INFO: renamed from: c7.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b extends AbstractC2357c {

        /* JADX INFO: renamed from: p */
        private final ArrayDeque f20315p;

        /* JADX INFO: renamed from: c7.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private final class a extends a {

            /* JADX INFO: renamed from: b */
            private boolean f20317b;

            /* JADX INFO: renamed from: c */
            private File[] f20318c;

            /* JADX INFO: renamed from: d */
            private int f20319d;

            /* JADX INFO: renamed from: e */
            private boolean f20320e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ b f20321f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                AbstractC6232n.m31003e(file, "rootDir");
                this.f20321f = bVar;
            }

            @Override // p264c7.C4376f.c
            /* JADX INFO: renamed from: b */
            public File mo22948b() {
                if (!this.f20320e && this.f20318c == null) {
                    InterfaceC6123l interfaceC6123l = C4376f.this.f20311c;
                    if (interfaceC6123l != null && !((Boolean) interfaceC6123l.mo103a(m22949a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = m22949a().listFiles();
                    this.f20318c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        InterfaceC6127p interfaceC6127p = C4376f.this.f20313e;
                        if (interfaceC6127p != null) {
                            interfaceC6127p.invoke(m22949a(), new C4371a(m22949a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f20320e = true;
                    }
                }
                File[] fileArr = this.f20318c;
                if (fileArr != null) {
                    int i8 = this.f20319d;
                    AbstractC6232n.m31000b(fileArr);
                    if (i8 < fileArr.length) {
                        File[] fileArr2 = this.f20318c;
                        AbstractC6232n.m31000b(fileArr2);
                        int i9 = this.f20319d;
                        this.f20319d = i9 + 1;
                        return fileArr2[i9];
                    }
                }
                if (!this.f20317b) {
                    this.f20317b = true;
                    return m22949a();
                }
                InterfaceC6123l interfaceC6123l2 = C4376f.this.f20312d;
                if (interfaceC6123l2 != null) {
                    interfaceC6123l2.mo103a(m22949a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: c7.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private final class C8113b extends c {

            /* JADX INFO: renamed from: b */
            private boolean f20322b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ b f20323c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8113b(b bVar, File file) {
                super(file);
                AbstractC6232n.m31003e(file, "rootFile");
                this.f20323c = bVar;
            }

            @Override // p264c7.C4376f.c
            /* JADX INFO: renamed from: b */
            public File mo22948b() {
                if (this.f20322b) {
                    return null;
                }
                this.f20322b = true;
                return m22949a();
            }
        }

        /* JADX INFO: renamed from: c7.f$b$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private final class c extends a {

            /* JADX INFO: renamed from: b */
            private boolean f20324b;

            /* JADX INFO: renamed from: c */
            private File[] f20325c;

            /* JADX INFO: renamed from: d */
            private int f20326d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ b f20327e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                AbstractC6232n.m31003e(file, "rootDir");
                this.f20327e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // p264c7.C4376f.c
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File mo22948b() {
                /*
                    r9 = this;
                    boolean r0 = r9.f20324b
                    r1 = 0
                    if (r0 != 0) goto L28
                    c7.f$b r0 = r9.f20327e
                    c7.f r0 = p264c7.C4376f.this
                    f7.l r0 = p264c7.C4376f.m22942d(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.m22949a()
                    java.lang.Object r0 = r0.mo103a(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f20324b = r0
                    java.io.File r0 = r9.m22949a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f20325c
                    if (r0 == 0) goto L47
                    int r2 = r9.f20326d
                    p305g7.AbstractC6232n.m31000b(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    c7.f$b r0 = r9.f20327e
                    c7.f r0 = p264c7.C4376f.this
                    f7.l r0 = p264c7.C4376f.m22944f(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.m22949a()
                    r0.mo103a(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f20325c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.m22949a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f20325c = r0
                    if (r0 != 0) goto L76
                    c7.f$b r0 = r9.f20327e
                    c7.f r0 = p264c7.C4376f.this
                    f7.p r0 = p264c7.C4376f.m22943e(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.m22949a()
                    c7.a r3 = new c7.a
                    java.io.File r4 = r9.m22949a()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f20325c
                    if (r0 == 0) goto L80
                    p305g7.AbstractC6232n.m31000b(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    c7.f$b r0 = r9.f20327e
                    c7.f r0 = p264c7.C4376f.this
                    f7.l r0 = p264c7.C4376f.m22944f(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.m22949a()
                    r0.mo103a(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f20325c
                    p305g7.AbstractC6232n.m31000b(r0)
                    int r1 = r9.f20326d
                    int r2 = r1 + 1
                    r9.f20326d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p264c7.C4376f.b.c.mo22948b():java.io.File");
            }
        }

        /* JADX INFO: renamed from: c7.f$b$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f20328a;

            static {
                int[] iArr = new int[EnumC4377g.values().length];
                try {
                    iArr[EnumC4377g.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4377g.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f20328a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f20315p = arrayDeque;
            if (C4376f.this.f20309a.isDirectory()) {
                arrayDeque.push(m22946g(C4376f.this.f20309a));
            } else if (C4376f.this.f20309a.isFile()) {
                arrayDeque.push(new C8113b(this, C4376f.this.f20309a));
            } else {
                m10949d();
            }
        }

        /* JADX INFO: renamed from: g */
        private final a m22946g(File file) {
            int i8 = d.f20328a[C4376f.this.f20310b.ordinal()];
            if (i8 == 1) {
                return new c(this, file);
            }
            if (i8 == 2) {
                return new a(this, file);
            }
            throw new C2280l();
        }

        /* JADX INFO: renamed from: h */
        private final File m22947h() {
            while (true) {
                c cVar = (c) this.f20315p.peek();
                if (cVar == null) {
                    return null;
                }
                File fileMo22948b = cVar.mo22948b();
                if (fileMo22948b == null) {
                    this.f20315p.pop();
                } else {
                    if (AbstractC6232n.m30999a(fileMo22948b, cVar.m22949a()) || !fileMo22948b.isDirectory() || this.f20315p.size() >= C4376f.this.f20314f) {
                        return fileMo22948b;
                    }
                    this.f20315p.push(m22946g(fileMo22948b));
                }
            }
        }

        @Override // p169S6.AbstractC2357c
        /* JADX INFO: renamed from: c */
        protected void mo10948c() {
            File fileM22947h = m22947h();
            if (fileM22947h != null) {
                m10950e(fileM22947h);
            } else {
                m10949d();
            }
        }
    }

    /* JADX INFO: renamed from: c7.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class c {

        /* JADX INFO: renamed from: a */
        private final File f20329a;

        public c(File file) {
            AbstractC6232n.m31003e(file, "root");
            this.f20329a = file;
        }

        /* JADX INFO: renamed from: a */
        public final File m22949a() {
            return this.f20329a;
        }

        /* JADX INFO: renamed from: b */
        public abstract File mo22948b();
    }

    private C4376f(File file, EnumC4377g enumC4377g, InterfaceC6123l interfaceC6123l, InterfaceC6123l interfaceC6123l2, InterfaceC6127p interfaceC6127p, int i8) {
        this.f20309a = file;
        this.f20310b = enumC4377g;
        this.f20311c = interfaceC6123l;
        this.f20312d = interfaceC6123l2;
        this.f20313e = interfaceC6127p;
        this.f20314f = i8;
    }

    @Override // p370n7.InterfaceC6743d
    public Iterator iterator() {
        return new b();
    }

    /* synthetic */ C4376f(File file, EnumC4377g enumC4377g, InterfaceC6123l interfaceC6123l, InterfaceC6123l interfaceC6123l2, InterfaceC6127p interfaceC6127p, int i8, int i9, AbstractC6226h abstractC6226h) {
        this(file, (i9 & 2) != 0 ? EnumC4377g.TOP_DOWN : enumC4377g, interfaceC6123l, interfaceC6123l2, interfaceC6127p, (i9 & 32) != 0 ? Integer.MAX_VALUE : i8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4376f(File file, EnumC4377g enumC4377g) {
        this(file, enumC4377g, null, null, null, 0, 32, null);
        AbstractC6232n.m31003e(file, "start");
        AbstractC6232n.m31003e(enumC4377g, "direction");
    }
}
