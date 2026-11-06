package com.bumptech.glide.load.data;

import java.io.InputStream;
import p183U2.InterfaceC2529b;
import p238a3.C3176a0;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4445k implements InterfaceC4439e {

    /* JADX INFO: renamed from: a */
    private final C3176a0 f20695a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC4439e.a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2529b f20696a;

        public a(InterfaceC2529b interfaceC2529b) {
            this.f20696a = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: a */
        public Class mo22290a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4439e mo22291b(InputStream inputStream) {
            return new C4445k(inputStream, this.f20696a);
        }
    }

    public C4445k(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        C3176a0 c3176a0 = new C3176a0(inputStream, interfaceC2529b);
        this.f20695a = c3176a0;
        c3176a0.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: b */
    public void mo22288b() {
        this.f20695a.m14358c();
    }

    /* JADX INFO: renamed from: c */
    public void m23296c() {
        this.f20695a.m14357b();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo22287a() {
        this.f20695a.reset();
        return this.f20695a;
    }
}
