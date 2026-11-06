package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import org.joda.time.DateTimeConstants;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC4920v0 extends AbstractBinderC4648Q implements InterfaceC4929w0 {
    public AbstractBinderC4920v0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC4929w0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC4929w0 ? (InterfaceC4929w0) iInterfaceQueryLocalInterface : new C4911u0(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC4648Q
    /* JADX INFO: renamed from: a */
    protected final boolean mo23531a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        InterfaceC4956z0 c4938x0 = null;
        InterfaceC4523C0 c4505a0 = null;
        InterfaceC4956z0 c4938x1 = null;
        InterfaceC4956z0 c4938x2 = null;
        InterfaceC4956z0 c4938x3 = null;
        InterfaceC4956z0 c4938x4 = null;
        InterfaceC4559G0 c4532d0 = null;
        InterfaceC4559G0 c4532d1 = null;
        InterfaceC4559G0 c4532d2 = null;
        InterfaceC4956z0 c4938x5 = null;
        InterfaceC4956z0 c4938x6 = null;
        InterfaceC4956z0 c4938x7 = null;
        InterfaceC4956z0 c4938x8 = null;
        InterfaceC4956z0 c4938x9 = null;
        InterfaceC4956z0 c4938x10 = null;
        InterfaceC4577I0 c4568h0 = null;
        InterfaceC4956z0 c4938x11 = null;
        InterfaceC4956z0 c4938x12 = null;
        InterfaceC4956z0 c4938x13 = null;
        InterfaceC4956z0 c4938x14 = null;
        InterfaceC4956z0 c4938x15 = null;
        switch (i8) {
            case 1:
                InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                C4586J0 c4586j0 = (C4586J0) AbstractC4665S.m23984b(parcel, C4586J0.CREATOR);
                long j8 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                initialize(interfaceC6071aM30587h, c4586j0, j8);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                boolean zM23983a = AbstractC4665S.m23983a(parcel);
                boolean zM23983a2 = AbstractC4665S.m23983a(parcel);
                long j9 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                logEvent(string, string2, bundle, zM23983a, zM23983a2, j9);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x0 = iInterfaceQueryLocalInterface instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface : new C4938x0(strongBinder);
                }
                long j10 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                logEventAndBundle(string3, string4, bundle2, c4938x0, j10);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                InterfaceC6071a interfaceC6071aM30587h2 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                boolean zM23983a3 = AbstractC4665S.m23983a(parcel);
                long j11 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setUserProperty(string5, string6, interfaceC6071aM30587h2, zM23983a3, j11);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM23983a4 = AbstractC4665S.m23983a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x15 = iInterfaceQueryLocalInterface2 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface2 : new C4938x0(strongBinder2);
                }
                AbstractC4665S.m23988f(parcel);
                getUserProperties(string7, string8, zM23983a4, c4938x15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x14 = iInterfaceQueryLocalInterface3 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface3 : new C4938x0(strongBinder3);
                }
                AbstractC4665S.m23988f(parcel);
                getMaxUserProperties(string9, c4938x14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j12 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setUserId(string10, j12);
                break;
            case 8:
                Bundle bundle3 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                long j13 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setConditionalUserProperty(bundle3, j13);
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                AbstractC4665S.m23988f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x13 = iInterfaceQueryLocalInterface4 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface4 : new C4938x0(strongBinder4);
                }
                AbstractC4665S.m23988f(parcel);
                getConditionalUserProperties(string13, string14, c4938x13);
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                boolean zM23983a5 = AbstractC4665S.m23983a(parcel);
                long j14 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setMeasurementEnabled(zM23983a5, j14);
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                long j15 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                resetAnalyticsData(j15);
                break;
            case 13:
                long j16 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setMinimumSessionDuration(j16);
                break;
            case 14:
                long j17 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setSessionTimeoutDuration(j17);
                break;
            case 15:
                InterfaceC6071a interfaceC6071aM30587h3 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j18 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setCurrentScreen(interfaceC6071aM30587h3, string15, string16, j18);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x12 = iInterfaceQueryLocalInterface5 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface5 : new C4938x0(strongBinder5);
                }
                AbstractC4665S.m23988f(parcel);
                getCurrentScreenName(c4938x12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x11 = iInterfaceQueryLocalInterface6 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface6 : new C4938x0(strongBinder6);
                }
                AbstractC4665S.m23988f(parcel);
                getCurrentScreenClass(c4938x11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c4568h0 = iInterfaceQueryLocalInterface7 instanceof InterfaceC4577I0 ? (InterfaceC4577I0) iInterfaceQueryLocalInterface7 : new C4568H0(strongBinder7);
                }
                AbstractC4665S.m23988f(parcel);
                setInstanceIdProvider(c4568h0);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x10 = iInterfaceQueryLocalInterface8 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface8 : new C4938x0(strongBinder8);
                }
                AbstractC4665S.m23988f(parcel);
                getCachedAppInstanceId(c4938x10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x9 = iInterfaceQueryLocalInterface9 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface9 : new C4938x0(strongBinder9);
                }
                AbstractC4665S.m23988f(parcel);
                getAppInstanceId(c4938x9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x8 = iInterfaceQueryLocalInterface10 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface10 : new C4938x0(strongBinder10);
                }
                AbstractC4665S.m23988f(parcel);
                getGmpAppId(c4938x8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x7 = iInterfaceQueryLocalInterface11 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface11 : new C4938x0(strongBinder11);
                }
                AbstractC4665S.m23988f(parcel);
                generateEventId(c4938x7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j19 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                beginAdUnitExposure(string17, j19);
                break;
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                String string18 = parcel.readString();
                long j20 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                endAdUnitExposure(string18, j20);
                break;
            case 25:
                InterfaceC6071a interfaceC6071aM30587h4 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                long j21 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityStarted(interfaceC6071aM30587h4, j21);
                break;
            case 26:
                InterfaceC6071a interfaceC6071aM30587h5 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                long j22 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityStopped(interfaceC6071aM30587h5, j22);
                break;
            case 27:
                InterfaceC6071a interfaceC6071aM30587h6 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityCreated(interfaceC6071aM30587h6, bundle5, j23);
                break;
            case 28:
                InterfaceC6071a interfaceC6071aM30587h7 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityDestroyed(interfaceC6071aM30587h7, j24);
                break;
            case 29:
                InterfaceC6071a interfaceC6071aM30587h8 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                long j25 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityPaused(interfaceC6071aM30587h8, j25);
                break;
            case 30:
                InterfaceC6071a interfaceC6071aM30587h9 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityResumed(interfaceC6071aM30587h9, j26);
                break;
            case 31:
                InterfaceC6071a interfaceC6071aM30587h10 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x6 = iInterfaceQueryLocalInterface12 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface12 : new C4938x0(strongBinder12);
                }
                long j27 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivitySaveInstanceState(interfaceC6071aM30587h10, c4938x6, j27);
                break;
            case 32:
                Bundle bundle6 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x5 = iInterfaceQueryLocalInterface13 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface13 : new C4938x0(strongBinder13);
                }
                long j28 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                performAction(bundle6, c4938x5, j28);
                break;
            case 33:
                int i10 = parcel.readInt();
                String string19 = parcel.readString();
                InterfaceC6071a interfaceC6071aM30587h11 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                InterfaceC6071a interfaceC6071aM30587h12 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                InterfaceC6071a interfaceC6071aM30587h13 = InterfaceC6071a.a.m30587h(parcel.readStrongBinder());
                AbstractC4665S.m23988f(parcel);
                logHealthData(i10, string19, interfaceC6071aM30587h11, interfaceC6071aM30587h12, interfaceC6071aM30587h13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4532d2 = iInterfaceQueryLocalInterface14 instanceof InterfaceC4559G0 ? (InterfaceC4559G0) iInterfaceQueryLocalInterface14 : new C4532D0(strongBinder14);
                }
                AbstractC4665S.m23988f(parcel);
                setEventInterceptor(c4532d2);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4532d1 = iInterfaceQueryLocalInterface15 instanceof InterfaceC4559G0 ? (InterfaceC4559G0) iInterfaceQueryLocalInterface15 : new C4532D0(strongBinder15);
                }
                AbstractC4665S.m23988f(parcel);
                registerOnMeasurementEventListener(c4532d1);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c4532d0 = iInterfaceQueryLocalInterface16 instanceof InterfaceC4559G0 ? (InterfaceC4559G0) iInterfaceQueryLocalInterface16 : new C4532D0(strongBinder16);
                }
                AbstractC4665S.m23988f(parcel);
                unregisterOnMeasurementEventListener(c4532d0);
                break;
            case 37:
                HashMap mapM23987e = AbstractC4665S.m23987e(parcel);
                AbstractC4665S.m23988f(parcel);
                initForTests(mapM23987e);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x4 = iInterfaceQueryLocalInterface17 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface17 : new C4938x0(strongBinder17);
                }
                int i11 = parcel.readInt();
                AbstractC4665S.m23988f(parcel);
                getTestFlag(c4938x4, i11);
                break;
            case 39:
                boolean zM23983a6 = AbstractC4665S.m23983a(parcel);
                AbstractC4665S.m23988f(parcel);
                setDataCollectionEnabled(zM23983a6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x3 = iInterfaceQueryLocalInterface18 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface18 : new C4938x0(strongBinder18);
                }
                AbstractC4665S.m23988f(parcel);
                isDataCollectionEnabled(c4938x3);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                AbstractC4665S.m23988f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j29 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                clearMeasurementEnabled(j29);
                break;
            case 44:
                Bundle bundle8 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                long j30 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setConsent(bundle8, j30);
                break;
            case 45:
                Bundle bundle9 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                long j31 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setConsentThirdParty(bundle9, j31);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x2 = iInterfaceQueryLocalInterface19 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface19 : new C4938x0(strongBinder19);
                }
                AbstractC4665S.m23988f(parcel);
                getSessionId(c4938x2);
                break;
            case 48:
                Intent intent = (Intent) AbstractC4665S.m23984b(parcel, Intent.CREATOR);
                AbstractC4665S.m23988f(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                C4604L0 c4604l0 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j32 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                setCurrentScreenByScionActivityInfo(c4604l0, string20, string21, j32);
                break;
            case 51:
                C4604L0 c4604l1 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                long j33 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityStartedByScionActivityInfo(c4604l1, j33);
                break;
            case 52:
                C4604L0 c4604l2 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                long j34 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityStoppedByScionActivityInfo(c4604l2, j34);
                break;
            case 53:
                C4604L0 c4604l3 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                Bundle bundle10 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                long j35 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityCreatedByScionActivityInfo(c4604l3, bundle10, j35);
                break;
            case 54:
                C4604L0 c4604l4 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                long j36 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityDestroyedByScionActivityInfo(c4604l4, j36);
                break;
            case 55:
                C4604L0 c4604l5 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                long j37 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityPausedByScionActivityInfo(c4604l5, j37);
                break;
            case 56:
                C4604L0 c4604l6 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                long j38 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivityResumedByScionActivityInfo(c4604l6, j38);
                break;
            case 57:
                C4604L0 c4604l7 = (C4604L0) AbstractC4665S.m23984b(parcel, C4604L0.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c4938x1 = iInterfaceQueryLocalInterface20 instanceof InterfaceC4956z0 ? (InterfaceC4956z0) iInterfaceQueryLocalInterface20 : new C4938x0(strongBinder20);
                }
                long j39 = parcel.readLong();
                AbstractC4665S.m23988f(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(c4604l7, c4938x1, j39);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c4505a0 = iInterfaceQueryLocalInterface21 instanceof InterfaceC4523C0 ? (InterfaceC4523C0) iInterfaceQueryLocalInterface21 : new C4505A0(strongBinder21);
                }
                AbstractC4665S.m23988f(parcel);
                retrieveAndUploadBatches(c4505a0);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
