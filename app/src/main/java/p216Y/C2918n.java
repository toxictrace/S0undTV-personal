package p216Y;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p264c7.AbstractC4373c;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2918n implements InterfaceC2891C {

    /* JADX INFO: renamed from: a */
    private final File f12195a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2893E f12196b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f12197c;

    /* JADX INFO: renamed from: Y.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12198n;

        /* JADX INFO: renamed from: o */
        Object f12199o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12200p;

        /* JADX INFO: renamed from: r */
        int f12202r;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12200p = obj;
            this.f12202r |= Integer.MIN_VALUE;
            return C2918n.m13580i(C2918n.this, this);
        }
    }

    public C2918n(File file, InterfaceC2893E interfaceC2893E) {
        AbstractC6232n.m31003e(file, "file");
        AbstractC6232n.m31003e(interfaceC2893E, "serializer");
        this.f12195a = file;
        this.f12196b = interfaceC2893E;
        this.f12197c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [Y.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [Y.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [Y.n] */
    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m13580i(C2918n c2918n, InterfaceC2717e interfaceC2717e) throws IOException {
        a aVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f12202r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f12202r = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f12200p;
        Object objE = AbstractC2870b.m13422e();
        int r8 = aVar.f12202r;
        C2918n owner = c2918n;
        try {
            if (r8 != 0) {
                if (r8 == 1) {
                    closeable2 = (Closeable) aVar.f12199o;
                    owner = (C2918n) aVar.f12198n;
                    try {
                        AbstractC2284p.m10703b(obj);
                        AbstractC4373c.m22937a(closeable2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            AbstractC4373c.m22937a(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f12198n;
                try {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4373c.m22937a(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        AbstractC4373c.m22937a(closeable, th);
                        throw th6;
                    }
                }
            }
            AbstractC2284p.m10703b(obj);
            c2918n.m13581f();
            try {
                FileInputStream fileInputStream = new FileInputStream(((C2918n) c2918n).f12195a);
                try {
                    InterfaceC2893E interfaceC2893E = ((C2918n) c2918n).f12196b;
                    aVar.f12198n = c2918n;
                    aVar.f12199o = fileInputStream;
                    aVar.f12202r = 1;
                    Object objMo2487c = interfaceC2893E.mo2487c(fileInputStream, aVar);
                    if (objMo2487c != objE) {
                        closeable2 = fileInputStream;
                        obj = objMo2487c;
                        AbstractC4373c.m22937a(closeable2, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    owner = c2918n;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!((C2918n) c2918n).f12195a.exists()) {
                    return ((C2918n) c2918n).f12196b.mo2485a();
                }
                FileInputStream fileInputStream2 = new FileInputStream(((C2918n) c2918n).f12195a);
                try {
                    InterfaceC2893E interfaceC2893E2 = ((C2918n) c2918n).f12196b;
                    aVar.f12198n = fileInputStream2;
                    aVar.f12199o = null;
                    aVar.f12202r = 2;
                    Object objMo2487c2 = interfaceC2893E2.mo2487c(fileInputStream2, aVar);
                    if (objMo2487c2 != objE) {
                        obj = objMo2487c2;
                        closeable = fileInputStream2;
                        AbstractC4373c.m22937a(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
            return objE;
        } catch (FileNotFoundException unused2) {
            c2918n = owner;
        }
    }

    @Override // p216Y.InterfaceC2891C
    /* JADX INFO: renamed from: c */
    public Object mo13475c(InterfaceC2717e interfaceC2717e) {
        return m13580i(this, interfaceC2717e);
    }

    @Override // p216Y.InterfaceC2907c
    public void close() {
        this.f12197c.set(true);
    }

    /* JADX INFO: renamed from: f */
    protected final void m13581f() {
        if (this.f12197c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* JADX INFO: renamed from: g */
    protected final File m13582g() {
        return this.f12195a;
    }

    /* JADX INFO: renamed from: h */
    protected final InterfaceC2893E m13583h() {
        return this.f12196b;
    }
}
