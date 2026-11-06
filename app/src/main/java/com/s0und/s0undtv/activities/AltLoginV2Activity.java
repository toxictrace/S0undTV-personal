package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.text.method.DigitsKeyListener;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.preference.C4032f;
import appapis.queryfiles.AppApis;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.AltLoginV2Activity;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p043E6.C0416b;
import p043E6.C0429o;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1642e;
import p115M6.EnumC1619I;
import p141P5.C1985l;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p256c.C4315a;
import p415s6.C7251b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class AltLoginV2Activity extends Activity {

    /* JADX INFO: renamed from: n */
    Button f24907n;

    /* JADX INFO: renamed from: o */
    Button f24908o;

    /* JADX INFO: renamed from: p */
    TextView f24909p;

    /* JADX INFO: renamed from: q */
    TextView f24910q;

    /* JADX INFO: renamed from: r */
    ImageView f24911r;

    /* JADX INFO: renamed from: s */
    final int f24912s = 13378;

    /* JADX INFO: renamed from: t */
    String f24913t = "";

    /* JADX INFO: renamed from: u */
    EditText f24914u;

    /* JADX INFO: renamed from: v */
    ConstraintLayout f24915v;

    /* JADX INFO: renamed from: w */
    boolean f24916w;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m28456b(AltLoginV2Activity altLoginV2Activity, EditText editText, DialogInterface dialogInterface, int i8) {
        altLoginV2Activity.getClass();
        String string = editText.getText().toString();
        C4315a.m22632r();
        altLoginV2Activity.m28469o(string);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m28459e(final AltLoginV2Activity altLoginV2Activity, final String str) {
        if (str == null) {
            str = altLoginV2Activity.m28467m();
        }
        if (!altLoginV2Activity.m28471p(str)) {
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.h
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    this.f32756a.f24910q.setText(str);
                }
            });
            return;
        }
        final String str2 = "http://" + str + ":13378/login";
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.f
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                this.f32745a.f24910q.setText(str2);
            }
        });
        altLoginV2Activity.m28465k(str2);
        Log.d("AltLoginV2Activity", "IP: " + str);
        AppApis.setIPandPort(altLoginV2Activity, str, 13378);
        try {
            C4315a.m22631q(str, 13378, "/assets/", new C4315a.b() { // from class: v6.g
                @Override // p256c.C4315a.b
                /* JADX INFO: renamed from: a */
                public final void mo22643a(String str3) {
                    AltLoginV2Activity.m28460f(this.f32750a, str3);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m28460f(AltLoginV2Activity altLoginV2Activity, String str) {
        altLoginV2Activity.getClass();
        if (str == null || str.length() <= 0) {
            return;
        }
        altLoginV2Activity.m28470q(str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m28461g(final AltLoginV2Activity altLoginV2Activity, View view) {
        altLoginV2Activity.getClass();
        AlertDialog.Builder builder = new AlertDialog.Builder(altLoginV2Activity);
        builder.setTitle(AbstractC5844p.f26021F);
        final EditText editText = new EditText(altLoginV2Activity);
        editText.setText("192.168.");
        editText.setInputType(8194);
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        builder.setView(editText);
        builder.setPositiveButton(AbstractC5844p.f26180z, new DialogInterface.OnClickListener() { // from class: v6.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                AltLoginV2Activity.m28456b(this.f32736n, editText, dialogInterface, i8);
            }
        });
        builder.show();
        editText.requestFocus();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m28462h(final AltLoginV2Activity altLoginV2Activity, String str) {
        final Bitmap bitmapM34040a;
        altLoginV2Activity.getClass();
        try {
            C1985l c1985l = new C1985l();
            EnumMap enumMap = new EnumMap(EnumC1980g.class);
            enumMap.put(EnumC1980g.MARGIN, 1);
            bitmapM34040a = new C7251b().m34040a(c1985l.mo9435a(str, EnumC1974a.QR_CODE, 512, 512, enumMap));
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            bitmapM34040a = null;
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.j
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                this.f32763a.f24911r.setImageBitmap(bitmapM34040a);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private void m28464j() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo().getType() == 9) {
                this.f24913t = "eth";
            }
            if (connectivityManager.getActiveNetworkInfo().getType() == 1) {
                this.f24913t = "wlan";
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m28465k(final String str) {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.i
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                AltLoginV2Activity.m28462h(this.f32760a, str);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static String m28466l(String str) {
        Matcher matcher = Pattern.compile("(^[a-zA-Z0-9]{30}$)|((?<=access_token=)[a-zA-Z0-9]{30}(?=&))").matcher(str);
        String strGroup = null;
        while (matcher.find()) {
            strGroup = matcher.group();
        }
        return strGroup;
    }

    /* JADX INFO: renamed from: m */
    private String m28467m() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (this.f24913t.equals("") || networkInterfaceNextElement.getName().startsWith(this.f24913t)) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            return inetAddressNextElement.getHostAddress();
                        }
                    }
                }
            }
            return null;
        } catch (SocketException e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m28468n() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        if (sharedPreferencesM20542c == null) {
            return;
        }
        boolean z8 = sharedPreferencesM20542c.getBoolean("pref_show_token_view", false);
        this.f24916w = z8;
        if (z8) {
            this.f24915v.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m28469o(final String str) {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.e
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                AltLoginV2Activity.m28459e(this.f32741a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m28470q(String str) {
        String strM28466l = m28466l(str);
        if (strM28466l == null || strM28466l.length() != 30) {
            return;
        }
        SharedPreferences.Editor editorEdit = getApplication().getSharedPreferences("User", 0).edit();
        editorEdit.putString("TOKEN", strM28466l);
        editorEdit.putBoolean("USER_LOGGED_OUT", false);
        EnumC1619I.m7616o(editorEdit, EnumC1619I.LAN);
        editorEdit.commit();
        finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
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
        setContentView(AbstractC5843o.f25981b);
        this.f24909p = (TextView) findViewById(AbstractC5842n.f25887i2);
        this.f24910q = (TextView) findViewById(AbstractC5842n.f25879g2);
        this.f24911r = (ImageView) findViewById(AbstractC5842n.f25922r1);
        this.f24907n = (Button) findViewById(AbstractC5842n.f25878g1);
        this.f24908o = (Button) findViewById(AbstractC5842n.f25886i1);
        this.f24914u = (EditText) findViewById(AbstractC5842n.f25906n1);
        this.f24915v = (ConstraintLayout) findViewById(AbstractC5842n.f25875f2);
        m28468n();
        this.f24907n.setOnClickListener(new View.OnClickListener() { // from class: v6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AltLoginV2Activity.m28461g(this.f32730n, view);
            }
        });
        this.f24908o.setOnClickListener(new View.OnClickListener() { // from class: v6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AltLoginV2Activity altLoginV2Activity = this.f32732n;
                altLoginV2Activity.m28470q(altLoginV2Activity.f24914u.getText().toString());
            }
        });
        this.f24914u.setShowSoftInputOnFocus(false);
        m28464j();
        m28469o(null);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C4315a.m22632r();
    }

    /* JADX INFO: renamed from: p */
    public boolean m28471p(String str) {
        if (str != null && !str.isEmpty()) {
            return str.matches("^((0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)\\.){3}(0|1\\d?\\d?|2[0-4]?\\d?|25[0-5]?|[3-9]\\d?)$");
        }
        new C0416b(this, getString(AbstractC5844p.f26041L1), new C0429o(20.0f, 5, 4000L), 1);
        return false;
    }
}
