package p216Y;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p264c7.AbstractC4373c;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2921q extends C2918n implements InterfaceC2904P {

    /* JADX INFO: renamed from: Y.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12230n;

        /* JADX INFO: renamed from: o */
        Object f12231o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12232p;

        /* JADX INFO: renamed from: r */
        int f12234r;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12232p = obj;
            this.f12234r |= Integer.MIN_VALUE;
            return C2921q.this.mo13506e(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2921q(File file, InterfaceC2893E interfaceC2893E) {
        super(file, interfaceC2893E);
        AbstractC6232n.m31003e(file, "file");
        AbstractC6232n.m31003e(interfaceC2893E, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p216Y.InterfaceC2904P
    /* JADX INFO: renamed from: e */
    public Object mo13506e(Object obj, InterfaceC2717e interfaceC2717e) throws IOException {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f12234r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f12234r = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj2 = aVar.f12232p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12234r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj2);
            m13581f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(m13582g());
            try {
                InterfaceC2893E interfaceC2893EM13583h = m13583h();
                C2902N c2902n = new C2902N(fileOutputStream2);
                aVar.f12230n = fileOutputStream2;
                aVar.f12231o = fileOutputStream2;
                aVar.f12234r = 1;
                if (interfaceC2893EM13583h.mo2486b(obj, c2902n, aVar) == objE) {
                    return objE;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f12231o;
            closeable = (Closeable) aVar.f12230n;
            try {
                AbstractC2284p.m10703b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    AbstractC4373c.m22937a(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        C2267A c2267a = C2267A.f9604a;
        AbstractC4373c.m22937a(closeable, null);
        return C2267A.f9604a;
    }
}
