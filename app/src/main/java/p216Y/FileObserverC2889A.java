package p216Y;

import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p398q7.InterfaceC7046h0;
import p416s7.AbstractC7282n;
import p416s7.InterfaceC7290v;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: Y.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class FileObserverC2889A extends FileObserver {

    /* JADX INFO: renamed from: c */
    public static final a f11963c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final Object f11964d = new Object();

    /* JADX INFO: renamed from: e */
    private static final Map f11965e = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    private final String f11966a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f11967b;

    /* JADX INFO: renamed from: Y.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: Y.A$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8071a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            Object f11968n;

            /* JADX INFO: renamed from: o */
            int f11969o;

            /* JADX INFO: renamed from: p */
            private /* synthetic */ Object f11970p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ File f11971q;

            /* JADX INFO: renamed from: Y.A$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8072a extends AbstractC6233o implements InterfaceC6112a {

                /* JADX INFO: renamed from: o */
                final /* synthetic */ InterfaceC7046h0 f11972o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C8072a(InterfaceC7046h0 interfaceC7046h0) {
                    super(0);
                    this.f11972o = interfaceC7046h0;
                }

                /* JADX INFO: renamed from: b */
                public final void m13472b() {
                    this.f11972o.mo13619j();
                }

                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public /* bridge */ /* synthetic */ Object mo1354c() {
                    m13472b();
                    return C2267A.f9604a;
                }
            }

            /* JADX INFO: renamed from: Y.A$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class b extends AbstractC6233o implements InterfaceC6123l {

                /* JADX INFO: renamed from: o */
                final /* synthetic */ File f11973o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ InterfaceC7290v f11974p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(File file, InterfaceC7290v interfaceC7290v) {
                    super(1);
                    this.f11973o = file;
                    this.f11974p = interfaceC7290v;
                }

                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
                    m13473b((String) obj);
                    return C2267A.f9604a;
                }

                /* JADX INFO: renamed from: b */
                public final void m13473b(String str) {
                    if (AbstractC6232n.m30999a(str, this.f11973o.getName())) {
                        AbstractC7282n.m34285b(this.f11974p, C2267A.f9604a);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8071a(File file, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f11971q = file;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                C8071a c8071a = new C8071a(this.f11971q, interfaceC2717e);
                c8071a.f11970p = obj;
                return c8071a;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
                return ((C8071a) create(interfaceC7290v, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
            
                if (p416s7.AbstractC7288t.m34291a(r3, r7, r6) == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                    int r1 = r6.f11969o
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L26
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    p160R6.AbstractC2284p.m10703b(r7)
                    goto L66
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1a:
                    java.lang.Object r1 = r6.f11968n
                    q7.h0 r1 = (p398q7.InterfaceC7046h0) r1
                    java.lang.Object r3 = r6.f11970p
                    s7.v r3 = (p416s7.InterfaceC7290v) r3
                    p160R6.AbstractC2284p.m10703b(r7)
                    goto L53
                L26:
                    p160R6.AbstractC2284p.m10703b(r7)
                    java.lang.Object r7 = r6.f11970p
                    s7.v r7 = (p416s7.InterfaceC7290v) r7
                    Y.A$a$a$b r1 = new Y.A$a$a$b
                    java.io.File r4 = r6.f11971q
                    r1.<init>(r4, r7)
                    Y.A$a r4 = p216Y.FileObserverC2889A.f11963c
                    java.io.File r5 = r6.f11971q
                    java.io.File r5 = r5.getParentFile()
                    p305g7.AbstractC6232n.m31000b(r5)
                    q7.h0 r1 = p216Y.FileObserverC2889A.a.m13466b(r4, r5, r1)
                    R6.A r4 = p160R6.C2267A.f9604a
                    r6.f11970p = r7
                    r6.f11968n = r1
                    r6.f11969o = r3
                    java.lang.Object r3 = r7.mo34197i(r4, r6)
                    if (r3 != r0) goto L52
                    goto L65
                L52:
                    r3 = r7
                L53:
                    Y.A$a$a$a r7 = new Y.A$a$a$a
                    r7.<init>(r1)
                    r1 = 0
                    r6.f11970p = r1
                    r6.f11968n = r1
                    r6.f11969o = r2
                    java.lang.Object r7 = p416s7.AbstractC7288t.m34291a(r3, r7, r6)
                    if (r7 != r0) goto L66
                L65:
                    return r0
                L66:
                    R6.A r7 = p160R6.C2267A.f9604a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p216Y.FileObserverC2889A.a.C8071a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final InterfaceC7046h0 m13467d(File file, final InterfaceC6123l interfaceC6123l) {
            final String path = file.getCanonicalFile().getPath();
            synchronized (FileObserverC2889A.f11964d) {
                try {
                    Map mapM13469c = FileObserverC2889A.f11963c.m13469c();
                    AbstractC6232n.m31002d(path, "key");
                    Object fileObserverC2889A = mapM13469c.get(path);
                    if (fileObserverC2889A == null) {
                        fileObserverC2889A = new FileObserverC2889A(path, null);
                        mapM13469c.put(path, fileObserverC2889A);
                    }
                    FileObserverC2889A fileObserverC2889A2 = (FileObserverC2889A) fileObserverC2889A;
                    fileObserverC2889A2.f11967b.add(interfaceC6123l);
                    if (fileObserverC2889A2.f11967b.size() == 1) {
                        fileObserverC2889A2.startWatching();
                    }
                    C2267A c2267a = C2267A.f9604a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new InterfaceC7046h0() { // from class: Y.z
                @Override // p398q7.InterfaceC7046h0
                /* JADX INFO: renamed from: j */
                public final void mo13619j() {
                    FileObserverC2889A.a.m13468f(path, interfaceC6123l);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final void m13468f(String str, InterfaceC6123l interfaceC6123l) {
            AbstractC6232n.m31003e(interfaceC6123l, "$observer");
            synchronized (FileObserverC2889A.f11964d) {
                try {
                    a aVar = FileObserverC2889A.f11963c;
                    FileObserverC2889A fileObserverC2889A = (FileObserverC2889A) aVar.m13469c().get(str);
                    if (fileObserverC2889A != null) {
                        fileObserverC2889A.f11967b.remove(interfaceC6123l);
                        if (fileObserverC2889A.f11967b.isEmpty()) {
                            aVar.m13469c().remove(str);
                            fileObserverC2889A.stopWatching();
                        }
                    }
                    C2267A c2267a = C2267A.f9604a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final Map m13469c() {
            return FileObserverC2889A.f11965e;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC7384e m13470e(File file) {
            AbstractC6232n.m31003e(file, "file");
            return AbstractC7386g.m34737f(new C8071a(file, null));
        }

        private a() {
        }
    }

    public /* synthetic */ FileObserverC2889A(String str, AbstractC6226h abstractC6226h) {
        this(str);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i8, String str) {
        Iterator it = this.f11967b.iterator();
        while (it.hasNext()) {
            ((InterfaceC6123l) it.next()).mo103a(str);
        }
    }

    private FileObserverC2889A(String str) {
        super(str, 128);
        this.f11966a = str;
        this.f11967b = new CopyOnWriteArrayList();
    }
}
