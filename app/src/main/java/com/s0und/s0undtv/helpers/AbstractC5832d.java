package com.s0und.s0undtv.helpers;

import android.content.Context;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5841m;
import p025C6.AbstractC0270a;
import p115M6.AbstractC1642e;
import p115M6.InterfaceC1613C;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5832d {

    /* JADX INFO: renamed from: com.s0und.s0undtv.helpers.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89a(boolean z8, int i8);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29335a(a aVar, Exception exc, C5675j c5675j) {
        if (c5675j == null) {
            return;
        }
        try {
            C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C != null) {
                if (c5654fM28318C.size() > 0) {
                    aVar.mo89a(true, AbstractC5841m.f25764q);
                } else {
                    aVar.mo89a(false, AbstractC5841m.f25765r);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m29336b(Context context, String str, final a aVar) {
        AbstractC0270a.m1145m(context, str, new InterfaceC1613C() { // from class: com.s0und.s0undtv.helpers.c
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                AbstractC5832d.m29335a(aVar, exc, (C5675j) obj);
            }
        });
    }
}
