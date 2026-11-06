package com.s0und.s0undtv.eventSub;

import android.content.Context;
import com.google.gson.C5653e;
import com.google.gson.C5675j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import kotlin.coroutines.jvm.internal.InterfaceC6555f;
import p025C6.AbstractC0270a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7001O;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6555f(m32020c = "com.s0und.s0undtv.eventSub.EventSub$Companion$DeleteDisconnectedEvents$1", m32021f = "EventSub.kt", m32022l = {}, m32023m = "invokeSuspend")
final class EventSub$Companion$DeleteDisconnectedEvents$1 extends AbstractC6562m implements InterfaceC6127p {
    final /* synthetic */ WeakReference<Context> $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EventSub$Companion$DeleteDisconnectedEvents$1(WeakReference<Context> weakReference, InterfaceC2717e interfaceC2717e) {
        super(2, interfaceC2717e);
        this.$context = weakReference;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
        return new EventSub$Companion$DeleteDisconnectedEvents$1(this.$context, interfaceC2717e);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    public final Object invokeSuspend(Object obj) {
        AbstractC2870b.m13422e();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC2284p.m10703b(obj);
        C5675j c5675jM1142j = AbstractC0270a.m1142j(this.$context.get());
        if (c5675jM1142j == null) {
            return C2267A.f9604a;
        }
        EventSubActiveEvents eventSubActiveEvents = (EventSubActiveEvents) new C5653e().m28151i(c5675jM1142j, EventSubActiveEvents.class);
        if (eventSubActiveEvents == null || eventSubActiveEvents.getData() == null) {
            return C2267A.f9604a;
        }
        List<EventSubActiveEvents.DataDTO> data = eventSubActiveEvents.getData();
        AbstractC6232n.m31000b(data);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : data) {
            if (!AbstractC6232n.m30999a(((EventSubActiveEvents.DataDTO) obj2).getStatus(), "enabled")) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return C2267A.f9604a;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = arrayList.get(i8);
            i8++;
            AbstractC0270a.m1133a(this.$context.get(), ((EventSubActiveEvents.DataDTO) obj3).getId());
        }
        return C2267A.f9604a;
    }

    @Override // p295f7.InterfaceC6127p
    public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
        return ((EventSub$Companion$DeleteDisconnectedEvents$1) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
    }
}
