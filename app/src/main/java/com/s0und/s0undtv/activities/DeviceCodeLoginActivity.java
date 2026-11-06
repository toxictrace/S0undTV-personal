package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.DeviceCodeLoginActivity;
import java.util.EnumMap;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6561l;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1642e;
import p115M6.C1637a0;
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
import p398q7.AbstractC7003P;
import p398q7.AbstractC7015V0;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7052k;
import p398q7.C7040f0;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p415s6.C7251b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceCodeLoginActivity extends Activity {

    /* JADX INFO: renamed from: u */
    public static final C5699a f24922u = new C5699a(null);

    /* JADX INFO: renamed from: n */
    private final InterfaceC7001O f24923n = AbstractC7003P.m33195a(AbstractC7015V0.m33220b(null, 1, null).mo10364W0(C7040f0.m33279c()));

    /* JADX INFO: renamed from: o */
    private InterfaceC6976B0 f24924o;

    /* JADX INFO: renamed from: p */
    private TextView f24925p;

    /* JADX INFO: renamed from: q */
    private TextView f24926q;

    /* JADX INFO: renamed from: r */
    private ImageView f24927r;

    /* JADX INFO: renamed from: s */
    private ProgressBar f24928s;

    /* JADX INFO: renamed from: t */
    private Button f24929t;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.DeviceCodeLoginActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5699a {
        public /* synthetic */ C5699a(AbstractC6226h abstractC6226h) {
            this();
        }

        private C5699a() {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.DeviceCodeLoginActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C5700b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f24930n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f24931o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5700b(String str, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f24931o = str;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new C5700b(this.f24931o, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f24930n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            try {
                EnumMap enumMap = new EnumMap(EnumC1980g.class);
                enumMap.put(EnumC1980g.MARGIN, AbstractC6551b.m32018b(1));
                return new C7251b().m34040a(new C1985l().mo9435a(this.f24931o, EnumC1974a.QR_CODE, 512, 512, enumMap));
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return null;
            }
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((C5700b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.DeviceCodeLoginActivity$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C5701c extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f24932n;

        /* JADX INFO: renamed from: o */
        Object f24933o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f24934p;

        /* JADX INFO: renamed from: r */
        int f24936r;

        C5701c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f24934p = obj;
            this.f24936r |= Integer.MIN_VALUE;
            return DeviceCodeLoginActivity.this.m28490i(null, this);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.DeviceCodeLoginActivity$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C5702d extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f24937n;

        /* JADX INFO: renamed from: o */
        long f24938o;

        /* JADX INFO: renamed from: p */
        long f24939p;

        /* JADX INFO: renamed from: q */
        int f24940q;

        /* JADX INFO: renamed from: r */
        private /* synthetic */ Object f24941r;

        C5702d(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            C5702d c5702d = DeviceCodeLoginActivity.this.new C5702d(interfaceC2717e);
            c5702d.f24941r = obj;
            return c5702d;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:61:0x0154  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            if (r9.m28490i(r3, r17) == r2) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7 == r2) goto L38;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:9:0x0029). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 343
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.s0und.s0undtv.activities.DeviceCodeLoginActivity.C5702d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((C5702d) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: g */
    private final Object m28488g(String str, InterfaceC2717e interfaceC2717e) {
        return AbstractC7048i.m33289g(C7040f0.m33277a(), new C5700b(str, null), interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m28489h(DeviceCodeLoginActivity deviceCodeLoginActivity, View view) {
        deviceCodeLoginActivity.m28493l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m28490i(C1637a0.a aVar, InterfaceC2717e interfaceC2717e) {
        C5701c c5701c;
        ImageView imageView;
        if (interfaceC2717e instanceof C5701c) {
            c5701c = (C5701c) interfaceC2717e;
            int i8 = c5701c.f24936r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c5701c.f24936r = i8 - Integer.MIN_VALUE;
            } else {
                c5701c = new C5701c(interfaceC2717e);
            }
        } else {
            c5701c = new C5701c(interfaceC2717e);
        }
        Object obj = c5701c.f24934p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = c5701c.f24936r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            ProgressBar progressBar = this.f24928s;
            if (progressBar == null) {
                AbstractC6232n.m31013o("progress");
                progressBar = null;
            }
            progressBar.setVisibility(8);
            TextView textView = this.f24925p;
            if (textView == null) {
                AbstractC6232n.m31013o("tvUserCode");
                textView = null;
            }
            textView.setText(aVar.m7716d());
            TextView textView2 = this.f24926q;
            if (textView2 == null) {
                AbstractC6232n.m31013o("tvStatus");
                textView2 = null;
            }
            textView2.setText(AbstractC5844p.f26171w);
            ImageView imageView2 = this.f24927r;
            if (imageView2 == null) {
                AbstractC6232n.m31013o("ivQRCode");
                imageView2 = null;
            }
            String strM7717e = aVar.m7717e();
            c5701c.f24932n = AbstractC6561l.m32033a(aVar);
            c5701c.f24933o = imageView2;
            c5701c.f24936r = 1;
            Object objM28488g = m28488g(strM7717e, c5701c);
            if (objM28488g == objE) {
                return objE;
            }
            ImageView imageView3 = imageView2;
            obj = objM28488g;
            imageView = imageView3;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            imageView = (ImageView) c5701c.f24933o;
            AbstractC2284p.m10703b(obj);
        }
        imageView.setImageBitmap((Bitmap) obj);
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m28491j(String str) {
        ProgressBar progressBar = this.f24928s;
        Button button = null;
        if (progressBar == null) {
            AbstractC6232n.m31013o("progress");
            progressBar = null;
        }
        progressBar.setVisibility(8);
        TextView textView = this.f24925p;
        if (textView == null) {
            AbstractC6232n.m31013o("tvUserCode");
            textView = null;
        }
        textView.setText("");
        ImageView imageView = this.f24927r;
        if (imageView == null) {
            AbstractC6232n.m31013o("ivQRCode");
            imageView = null;
        }
        imageView.setImageBitmap(null);
        TextView textView2 = this.f24926q;
        if (textView2 == null) {
            AbstractC6232n.m31013o("tvStatus");
            textView2 = null;
        }
        textView2.setText(str);
        Button button2 = this.f24929t;
        if (button2 == null) {
            AbstractC6232n.m31013o("btnRetry");
            button2 = null;
        }
        button2.setVisibility(0);
        Button button3 = this.f24929t;
        if (button3 == null) {
            AbstractC6232n.m31013o("btnRetry");
        } else {
            button = button3;
        }
        button.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m28492k() {
        ProgressBar progressBar = this.f24928s;
        TextView textView = null;
        if (progressBar == null) {
            AbstractC6232n.m31013o("progress");
            progressBar = null;
        }
        progressBar.setVisibility(0);
        Button button = this.f24929t;
        if (button == null) {
            AbstractC6232n.m31013o("btnRetry");
            button = null;
        }
        button.setVisibility(8);
        TextView textView2 = this.f24925p;
        if (textView2 == null) {
            AbstractC6232n.m31013o("tvUserCode");
            textView2 = null;
        }
        textView2.setText("");
        ImageView imageView = this.f24927r;
        if (imageView == null) {
            AbstractC6232n.m31013o("ivQRCode");
            imageView = null;
        }
        imageView.setImageBitmap(null);
        TextView textView3 = this.f24926q;
        if (textView3 == null) {
            AbstractC6232n.m31013o("tvStatus");
        } else {
            textView = textView3;
        }
        textView.setText(AbstractC5844p.f26164u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m28493l() {
        InterfaceC6976B0 interfaceC6976B0 = this.f24924o;
        if (interfaceC6976B0 != null) {
            InterfaceC6976B0.a.m33052a(interfaceC6976B0, null, 1, null);
        }
        this.f24924o = AbstractC7052k.m33295d(this.f24923n, null, null, new C5702d(null), 3, null);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        AbstractC6232n.m31003e(context, "newBase");
        super.attachBaseContext(AbstractC1617G.m7609d(context));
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
        setContentView(AbstractC5843o.f25985f);
        View viewFindViewById = findViewById(AbstractC5842n.f25895k2);
        AbstractC6232n.m31002d(viewFindViewById, "findViewById(...)");
        this.f24925p = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC5842n.f25891j2);
        AbstractC6232n.m31002d(viewFindViewById2, "findViewById(...)");
        this.f24926q = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(AbstractC5842n.f25922r1);
        AbstractC6232n.m31002d(viewFindViewById3, "findViewById(...)");
        this.f24927r = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(AbstractC5842n.f25827R1);
        AbstractC6232n.m31002d(viewFindViewById4, "findViewById(...)");
        this.f24928s = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(AbstractC5842n.f25882h1);
        AbstractC6232n.m31002d(viewFindViewById5, "findViewById(...)");
        this.f24929t = (Button) viewFindViewById5;
        ((TextView) findViewById(AbstractC5842n.f25883h2)).setText("twitch.tv/activate");
        Button button = this.f24929t;
        if (button == null) {
            AbstractC6232n.m31013o("btnRetry");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: v6.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceCodeLoginActivity.m28489h(this.f32766n, view);
            }
        });
        m28493l();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        AbstractC7003P.m33197c(this.f24923n, null, 1, null);
        super.onDestroy();
    }
}
