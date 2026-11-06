package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import java.io.Serializable;
import java.util.EnumMap;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6561l;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p034D6.C0358h;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import p141P5.C1985l;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p398q7.AbstractC6996L0;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7052k;
import p398q7.C7040f0;
import p398q7.InterfaceC7001O;
import p415s6.C7251b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class OpenChatInAppQRcodeActivity extends Activity {

    /* JADX INFO: renamed from: p */
    public static final C5708a f24960p = new C5708a(null);

    /* JADX INFO: renamed from: n */
    public ImageView f24961n;

    /* JADX INFO: renamed from: o */
    public C0358h f24962o;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.OpenChatInAppQRcodeActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5708a {
        public /* synthetic */ C5708a(AbstractC6226h abstractC6226h) {
            this();
        }

        private C5708a() {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.OpenChatInAppQRcodeActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C5709b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f24963n;

        /* JADX INFO: renamed from: o */
        int f24964o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ String f24965p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ OpenChatInAppQRcodeActivity f24966q;

        /* JADX INFO: renamed from: com.s0und.s0undtv.activities.OpenChatInAppQRcodeActivity$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f24967n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ OpenChatInAppQRcodeActivity f24968o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C6214B f24969p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OpenChatInAppQRcodeActivity openChatInAppQRcodeActivity, C6214B c6214b, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f24968o = openChatInAppQRcodeActivity;
                this.f24969p = c6214b;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new a(this.f24968o, this.f24969p, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) throws Throwable {
                AbstractC2870b.m13422e();
                if (this.f24967n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                this.f24968o.m28514c().setImageBitmap((Bitmap) this.f24969p.f27849n);
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5709b(String str, OpenChatInAppQRcodeActivity openChatInAppQRcodeActivity, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f24965p = str;
            this.f24966q = openChatInAppQRcodeActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new C5709b(this.f24965p, this.f24966q, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f24964o;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C6214B c6214b = new C6214B();
                try {
                    C1985l c1985l = new C1985l();
                    EnumMap enumMap = new EnumMap(EnumC1980g.class);
                    enumMap.put(EnumC1980g.MARGIN, AbstractC6551b.m32018b(1));
                    c6214b.f27849n = new C7251b().m34040a(c1985l.mo9435a(this.f24965p, EnumC1974a.QR_CODE, 512, 512, enumMap));
                } catch (Exception e9) {
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
                AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
                a aVar = new a(this.f24966q, c6214b, null);
                this.f24963n = AbstractC6561l.m32033a(c6214b);
                this.f24964o = 1;
                if (AbstractC7048i.m33289g(abstractC6996L0M33279c, aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((C5709b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28511a(String str) {
        AbstractC7052k.m33295d(AbstractC7003P.m33195a(C7040f0.m33278b()), null, null, new C5709b(str, this, null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m28512f() {
        if (m28513b() == null) {
            finish();
        }
        String strM1535l = m28513b().m1535l();
        if (strM1535l == null) {
            finish();
        }
        AbstractC6232n.m31000b(strM1535l);
        m28511a(strM1535l);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        AbstractC6232n.m31003e(context, "newBase");
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    /* JADX INFO: renamed from: b */
    public final C0358h m28513b() {
        C0358h c0358h = this.f24962o;
        if (c0358h != null) {
            return c0358h;
        }
        AbstractC6232n.m31013o("mStream");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ImageView m28514c() {
        ImageView imageView = this.f24961n;
        if (imageView != null) {
            return imageView;
        }
        AbstractC6232n.m31013o("QR_Code");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m28515d(C0358h c0358h) {
        AbstractC6232n.m31003e(c0358h, "<set-?>");
        this.f24962o = c0358h;
    }

    /* JADX INFO: renamed from: e */
    public final void m28516e(ImageView imageView) {
        AbstractC6232n.m31003e(imageView, "<set-?>");
        this.f24961n = imageView;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        setResult(36001, new Intent());
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().setFlags(512, 512);
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        getWindow().requestFeature(13);
        getWindow().requestFeature(12);
        setTheme(C1635Z.m7694h());
        C1635Z.m7689b(this);
        setContentView(AbstractC5843o.f25990k);
        View viewFindViewById = findViewById(AbstractC5842n.f25932u0);
        AbstractC6232n.m31002d(viewFindViewById, "findViewById(...)");
        m28516e((ImageView) viewFindViewById);
        Serializable serializableExtra = getIntent().getSerializableExtra("Stream");
        AbstractC6232n.m31001c(serializableExtra, "null cannot be cast to non-null type com.s0und.s0undtv.model.Stream");
        m28515d((C0358h) serializableExtra);
        m28512f();
    }
}
