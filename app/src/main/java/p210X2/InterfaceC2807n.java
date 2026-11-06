package p210X2;

import com.bumptech.glide.load.data.InterfaceC4438d;
import java.util.Collections;
import java.util.List;
import p156R2.C2256i;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: X2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2807n {

    /* JADX INFO: renamed from: X2.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2253f f11788a;

        /* JADX INFO: renamed from: b */
        public final List f11789b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC4438d f11790c;

        public a(InterfaceC2253f interfaceC2253f, InterfaceC4438d interfaceC4438d) {
            this(interfaceC2253f, Collections.EMPTY_LIST, interfaceC4438d);
        }

        public a(InterfaceC2253f interfaceC2253f, List list, InterfaceC4438d interfaceC4438d) {
            this.f11788a = (InterfaceC2253f) AbstractC6725k.m32302e(interfaceC2253f);
            this.f11789b = (List) AbstractC6725k.m32302e(list);
            this.f11790c = (InterfaceC4438d) AbstractC6725k.m32302e(interfaceC4438d);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo13206a(Object obj);

    /* JADX INFO: renamed from: b */
    a mo13207b(Object obj, int i8, int i9, C2256i c2256i);
}
