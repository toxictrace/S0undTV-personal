package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.preference.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4031e {

    /* JADX INFO: renamed from: e */
    private static final Class[] f18657e = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: f */
    private static final HashMap f18658f = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f18659a;

    /* JADX INFO: renamed from: b */
    private final Object[] f18660b = new Object[2];

    /* JADX INFO: renamed from: c */
    private C4032f f18661c;

    /* JADX INFO: renamed from: d */
    private String[] f18662d;

    public C4031e(Context context, C4032f c4032f) {
        this.f18659a = context;
        m20533f(c4032f);
    }

    /* JADX INFO: renamed from: a */
    private Preference m20531a(String str, String[] strArr, AttributeSet attributeSet) throws ClassNotFoundException {
        Class<?> cls;
        Constructor<?> constructor = (Constructor) f18658f.get(str);
        if (constructor == null) {
            try {
                try {
                    ClassLoader classLoader = this.f18659a.getClassLoader();
                    if (strArr == null || strArr.length == 0) {
                        cls = Class.forName(str, false, classLoader);
                    } else {
                        cls = null;
                        ClassNotFoundException e9 = null;
                        for (String str2 : strArr) {
                            try {
                                cls = Class.forName(str2 + str, false, classLoader);
                                break;
                            } catch (ClassNotFoundException e10) {
                                e9 = e10;
                            }
                        }
                        if (cls == null) {
                            if (e9 != null) {
                                throw e9;
                            }
                            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                        }
                    }
                    constructor = cls.getConstructor(f18657e);
                    constructor.setAccessible(true);
                    f18658f.put(str, constructor);
                } catch (Exception e11) {
                    InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                    inflateException.initCause(e11);
                    throw inflateException;
                }
            } catch (ClassNotFoundException e12) {
                throw e12;
            }
        }
        Object[] objArr = this.f18660b;
        objArr[1] = attributeSet;
        return (Preference) constructor.newInstance(objArr);
    }

    /* JADX INFO: renamed from: b */
    private Preference m20532b(String str, AttributeSet attributeSet) {
        try {
            return -1 == str.indexOf(46) ? m20540g(str, attributeSet) : m20531a(str, null, attributeSet);
        } catch (InflateException e9) {
            throw e9;
        } catch (ClassNotFoundException e10) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class (not found)" + str);
            inflateException.initCause(e10);
            throw inflateException;
        } catch (Exception e11) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e11);
            throw inflateException2;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m20533f(C4032f c4032f) {
        this.f18661c = c4032f;
        m20541j(new String[]{Preference.class.getPackage().getName() + ".", SwitchPreference.class.getPackage().getName() + "."});
    }

    /* JADX INFO: renamed from: h */
    private PreferenceGroup m20534h(PreferenceGroup preferenceGroup, PreferenceGroup preferenceGroup2) {
        if (preferenceGroup != null) {
            return preferenceGroup;
        }
        preferenceGroup2.m20398U(this.f18661c);
        return preferenceGroup2;
    }

    /* JADX INFO: renamed from: i */
    private void m20535i(XmlPullParser xmlPullParser, Preference preference, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("intent".equals(name)) {
                    try {
                        preference.m20433x0(Intent.parseIntent(m20537c().getResources(), xmlPullParser, attributeSet));
                    } catch (IOException e9) {
                        XmlPullParserException xmlPullParserException = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException.initCause(e9);
                        throw xmlPullParserException;
                    }
                } else if ("extra".equals(name)) {
                    m20537c().getResources().parseBundleExtra("extra", attributeSet, preference.m20419q());
                    try {
                        m20536k(xmlPullParser);
                    } catch (IOException e10) {
                        XmlPullParserException xmlPullParserException2 = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException2.initCause(e10);
                        throw xmlPullParserException2;
                    }
                } else {
                    Preference preferenceM20532b = m20532b(name, attributeSet);
                    ((PreferenceGroup) preference).m20445Q0(preferenceM20532b);
                    m20535i(xmlPullParser, preferenceM20532b, attributeSet);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m20536k(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 3 && xmlPullParser.getDepth() <= depth) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public Context m20537c() {
        return this.f18659a;
    }

    /* JADX INFO: renamed from: d */
    public Preference m20538d(int i8, PreferenceGroup preferenceGroup) {
        XmlResourceParser xml = m20537c().getResources().getXml(i8);
        try {
            return m20539e(xml, preferenceGroup);
        } finally {
            xml.close();
        }
    }

    /* JADX INFO: renamed from: e */
    public Preference m20539e(XmlPullParser xmlPullParser, PreferenceGroup preferenceGroup) {
        int next;
        PreferenceGroup preferenceGroupM20534h;
        synchronized (this.f18660b) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
            this.f18660b[0] = this.f18659a;
            do {
                try {
                    next = xmlPullParser.next();
                    if (next == 2) {
                        break;
                    }
                } catch (InflateException e9) {
                    throw e9;
                } catch (IOException e10) {
                    InflateException inflateException = new InflateException(xmlPullParser.getPositionDescription() + ": " + e10.getMessage());
                    inflateException.initCause(e10);
                    throw inflateException;
                } catch (XmlPullParserException e11) {
                    InflateException inflateException2 = new InflateException(e11.getMessage());
                    inflateException2.initCause(e11);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlPullParser.getPositionDescription() + ": No start tag found!");
            }
            preferenceGroupM20534h = m20534h(preferenceGroup, (PreferenceGroup) m20532b(xmlPullParser.getName(), attributeSetAsAttributeSet));
            m20535i(xmlPullParser, preferenceGroupM20534h, attributeSetAsAttributeSet);
        }
        return preferenceGroupM20534h;
    }

    /* JADX INFO: renamed from: g */
    protected Preference m20540g(String str, AttributeSet attributeSet) {
        return m20531a(str, this.f18662d, attributeSet);
    }

    /* JADX INFO: renamed from: j */
    public void m20541j(String[] strArr) {
        this.f18662d = strArr;
    }
}
