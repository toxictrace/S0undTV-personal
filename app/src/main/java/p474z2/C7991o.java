package p474z2;

import java.util.List;
import p021C2.C0251b;
import p093K2.C1387a;
import p093K2.C1388b;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7991o extends AbstractC7983g {

    /* JADX INFO: renamed from: z2.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C1389c {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1388b f35398d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C1389c f35399e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C0251b f35400f;

        a(C1388b c1388b, C1389c c1389c, C0251b c0251b) {
            this.f35398d = c1388b;
            this.f35399e = c1389c;
            this.f35400f = c0251b;
        }

        @Override // p093K2.C1389c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C0251b mo6330a(C1388b c1388b) {
            this.f35398d.m6329h(c1388b.m6327f(), c1388b.m6322a(), ((C0251b) c1388b.m6328g()).f977a, ((C0251b) c1388b.m6323b()).f977a, c1388b.m6325d(), c1388b.m6324c(), c1388b.m6326e());
            String str = (String) this.f35399e.mo6330a(this.f35398d);
            C0251b c0251b = (C0251b) (c1388b.m6324c() == 1.0f ? c1388b.m6323b() : c1388b.m6328g());
            this.f35400f.m1069a(str, c0251b.f978b, c0251b.f979c, c0251b.f980d, c0251b.f981e, c0251b.f982f, c0251b.f983g, c0251b.f984h, c0251b.f985i, c0251b.f986j, c0251b.f987k, c0251b.f988l, c0251b.f989m);
            return this.f35400f;
        }
    }

    public C7991o(List list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C0251b mo37431i(C1387a c1387a, float f9) {
        Object obj;
        C1389c c1389c = this.f35354e;
        if (c1389c == null) {
            return (f9 != 1.0f || (obj = c1387a.f5780c) == null) ? (C0251b) c1387a.f5779b : (C0251b) obj;
        }
        float f10 = c1387a.f5784g;
        Float f11 = c1387a.f5785h;
        float fFloatValue = f11 == null ? Float.MAX_VALUE : f11.floatValue();
        Object obj2 = c1387a.f5779b;
        C0251b c0251b = (C0251b) obj2;
        Object obj3 = c1387a.f5780c;
        return (C0251b) c1389c.m6331b(f10, fFloatValue, c0251b, obj3 == null ? (C0251b) obj2 : (C0251b) obj3, f9, m37427d(), m37429f());
    }

    /* JADX INFO: renamed from: s */
    public void m37477s(C1389c c1389c) {
        super.m37437o(new a(new C1388b(), c1389c, new C0251b()));
    }
}
