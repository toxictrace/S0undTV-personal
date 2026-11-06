package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;
import p174T2.C2442m;
import p183U2.InterfaceC2529b;
import p330j3.C6471h;
import p339k3.AbstractC6532k;
import p339k3.C6528g;
import p366n3.AbstractC6720f;

/* JADX INFO: renamed from: com.bumptech.glide.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4422f extends ContextWrapper {

    /* JADX INFO: renamed from: k */
    static final AbstractC4452p f20575k = new C4418b();

    /* JADX INFO: renamed from: a */
    private final InterfaceC2529b f20576a;

    /* JADX INFO: renamed from: b */
    private final AbstractC6720f.b f20577b;

    /* JADX INFO: renamed from: c */
    private final C6528g f20578c;

    /* JADX INFO: renamed from: d */
    private final ComponentCallbacks2C4420d.b f20579d;

    /* JADX INFO: renamed from: e */
    private final List f20580e;

    /* JADX INFO: renamed from: f */
    private final Map f20581f;

    /* JADX INFO: renamed from: g */
    private final C2442m f20582g;

    /* JADX INFO: renamed from: h */
    private final C4423g f20583h;

    /* JADX INFO: renamed from: i */
    private final int f20584i;

    /* JADX INFO: renamed from: j */
    private C6471h f20585j;

    public C4422f(Context context, InterfaceC2529b interfaceC2529b, AbstractC6720f.b bVar, C6528g c6528g, ComponentCallbacks2C4420d.b bVar2, Map map, List list, C2442m c2442m, C4423g c4423g, int i8) {
        super(context.getApplicationContext());
        this.f20576a = interfaceC2529b;
        this.f20578c = c6528g;
        this.f20579d = bVar2;
        this.f20580e = list;
        this.f20581f = map;
        this.f20582g = c2442m;
        this.f20583h = c4423g;
        this.f20584i = i8;
        this.f20577b = AbstractC6720f.m32284a(bVar);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6532k m23191a(ImageView imageView, Class cls) {
        return this.f20578c.m31902a(imageView, cls);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC2529b m23192b() {
        return this.f20576a;
    }

    /* JADX INFO: renamed from: c */
    public List m23193c() {
        return this.f20580e;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C6471h m23194d() {
        try {
            if (this.f20585j == null) {
                this.f20585j = (C6471h) this.f20579d.build().mo7779T();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f20585j;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC4452p m23195e(Class cls) {
        AbstractC4452p abstractC4452p = (AbstractC4452p) this.f20581f.get(cls);
        if (abstractC4452p == null) {
            for (Map.Entry entry : this.f20581f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    abstractC4452p = (AbstractC4452p) entry.getValue();
                }
            }
        }
        return abstractC4452p == null ? f20575k : abstractC4452p;
    }

    /* JADX INFO: renamed from: f */
    public C2442m m23196f() {
        return this.f20582g;
    }

    /* JADX INFO: renamed from: g */
    public C4423g m23197g() {
        return this.f20583h;
    }

    /* JADX INFO: renamed from: h */
    public int m23198h() {
        return this.f20584i;
    }

    /* JADX INFO: renamed from: i */
    public C4431l m23199i() {
        return (C4431l) this.f20577b.get();
    }
}
