package p216Y;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;

/* JADX INFO: renamed from: Y.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2919o implements InterfaceC2898J {

    /* JADX INFO: renamed from: d */
    public static final b f12203d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final Set f12204e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private static final Object f12205f = new Object();

    /* JADX INFO: renamed from: a */
    private final InterfaceC2893E f12206a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6123l f12207b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6112a f12208c;

    /* JADX INFO: renamed from: Y.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        public static final a f12209o = new a();

        a() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2924t mo103a(File file) {
            AbstractC6232n.m31003e(file, "it");
            return AbstractC2926v.m13594a(file);
        }
    }

    /* JADX INFO: renamed from: Y.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m13587a() {
            return C2919o.f12204e;
        }

        /* JADX INFO: renamed from: b */
        public final Object m13588b() {
            return C2919o.f12205f;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: Y.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6233o implements InterfaceC6112a {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ File f12210o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f12210o = file;
        }

        /* JADX INFO: renamed from: b */
        public final void m13589b() {
            b bVar = C2919o.f12203d;
            Object objM13588b = bVar.m13588b();
            File file = this.f12210o;
            synchronized (objM13588b) {
                bVar.m13587a().remove(file.getAbsolutePath());
                C2267A c2267a = C2267A.f9604a;
            }
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m13589b();
            return C2267A.f9604a;
        }
    }

    public C2919o(InterfaceC2893E interfaceC2893E, InterfaceC6123l interfaceC6123l, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC2893E, "serializer");
        AbstractC6232n.m31003e(interfaceC6123l, "coordinatorProducer");
        AbstractC6232n.m31003e(interfaceC6112a, "produceFile");
        this.f12206a = interfaceC2893E;
        this.f12207b = interfaceC6123l;
        this.f12208c = interfaceC6112a;
    }

    @Override // p216Y.InterfaceC2898J
    /* JADX INFO: renamed from: a */
    public InterfaceC2899K mo13499a() throws IOException {
        File canonicalFile = ((File) this.f12208c.mo1354c()).getCanonicalFile();
        synchronized (f12205f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set set = f12204e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            AbstractC6232n.m31002d(absolutePath, "path");
            set.add(absolutePath);
        }
        AbstractC6232n.m31002d(canonicalFile, "file");
        return new C2920p(canonicalFile, this.f12206a, (InterfaceC2924t) this.f12207b.mo103a(canonicalFile), new c(canonicalFile));
    }

    public /* synthetic */ C2919o(InterfaceC2893E interfaceC2893E, InterfaceC6123l interfaceC6123l, InterfaceC6112a interfaceC6112a, int i8, AbstractC6226h abstractC6226h) {
        this(interfaceC2893E, (i8 & 2) != 0 ? a.f12209o : interfaceC6123l, interfaceC6112a);
    }
}
