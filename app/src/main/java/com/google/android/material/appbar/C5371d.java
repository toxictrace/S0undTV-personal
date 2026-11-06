package com.google.android.material.appbar;

import android.view.View;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: com.google.android.material.appbar.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5371d {

    /* JADX INFO: renamed from: a */
    private final View f22970a;

    /* JADX INFO: renamed from: b */
    private int f22971b;

    /* JADX INFO: renamed from: c */
    private int f22972c;

    /* JADX INFO: renamed from: d */
    private int f22973d;

    /* JADX INFO: renamed from: e */
    private int f22974e;

    /* JADX INFO: renamed from: f */
    private boolean f22975f = true;

    /* JADX INFO: renamed from: g */
    private boolean f22976g = true;

    public C5371d(View view) {
        this.f22970a = view;
    }

    /* JADX INFO: renamed from: a */
    void m26210a() {
        View view = this.f22970a;
        AbstractC1883a0.m8973P(view, this.f22973d - (view.getTop() - this.f22971b));
        View view2 = this.f22970a;
        AbstractC1883a0.m8972O(view2, this.f22974e - (view2.getLeft() - this.f22972c));
    }

    /* JADX INFO: renamed from: b */
    public int m26211b() {
        return this.f22973d;
    }

    /* JADX INFO: renamed from: c */
    void m26212c() {
        this.f22971b = this.f22970a.getTop();
        this.f22972c = this.f22970a.getLeft();
    }

    /* JADX INFO: renamed from: d */
    public boolean m26213d(int i8) {
        if (!this.f22976g || this.f22974e == i8) {
            return false;
        }
        this.f22974e = i8;
        m26210a();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m26214e(int i8) {
        if (!this.f22975f || this.f22973d == i8) {
            return false;
        }
        this.f22973d = i8;
        m26210a();
        return true;
    }
}
