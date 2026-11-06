package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p185U4.InterfaceC2546a;
import p185U4.InterfaceC2547b;
import p185U4.InterfaceC2548c;
import p185U4.InterfaceC2549d;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2635x;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p432u5.InterfaceC7433b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    static final C2635x f24191a = new C2635x(new InterfaceC7433b() { // from class: W4.b
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return ExecutorsRegistrar.m27805m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m27803k("Firebase Background", 10, ExecutorsRegistrar.m27801i())));
        }
    });

    /* JADX INFO: renamed from: b */
    static final C2635x f24192b = new C2635x(new InterfaceC7433b() { // from class: W4.c
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return ExecutorsRegistrar.m27805m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m27803k("Firebase Lite", 0, ExecutorsRegistrar.m27804l())));
        }
    });

    /* JADX INFO: renamed from: c */
    static final C2635x f24193c = new C2635x(new InterfaceC7433b() { // from class: W4.d
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return ExecutorsRegistrar.m27805m(Executors.newCachedThreadPool(ExecutorsRegistrar.m27802j("Firebase Blocking", 11)));
        }
    });

    /* JADX INFO: renamed from: d */
    static final C2635x f24194d = new C2635x(new InterfaceC7433b() { // from class: W4.e
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m27802j("Firebase Scheduler", 0));
        }
    });

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ScheduledExecutorService m27793a(InterfaceC2616e interfaceC2616e) {
        return (ScheduledExecutorService) f24192b.get();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ScheduledExecutorService m27797e(InterfaceC2616e interfaceC2616e) {
        return (ScheduledExecutorService) f24193c.get();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ ScheduledExecutorService m27799g(InterfaceC2616e interfaceC2616e) {
        return (ScheduledExecutorService) f24191a.get();
    }

    /* JADX INFO: renamed from: i */
    private static StrictMode.ThreadPolicy m27801i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i8 = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i8 >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* JADX INFO: renamed from: j */
    private static ThreadFactory m27802j(String str, int i8) {
        return new ThreadFactoryC5590b(str, i8, null);
    }

    /* JADX INFO: renamed from: k */
    private static ThreadFactory m27803k(String str, int i8, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC5590b(str, i8, threadPolicy);
    }

    /* JADX INFO: renamed from: l */
    private static StrictMode.ThreadPolicy m27804l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static ScheduledExecutorService m27805m(ExecutorService executorService) {
        return new ScheduledExecutorServiceC5603o(executorService, (ScheduledExecutorService) f24194d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C2614c.m12326d(C2610F.m12312a(InterfaceC2546a.class, ScheduledExecutorService.class), C2610F.m12312a(InterfaceC2546a.class, ExecutorService.class), C2610F.m12312a(InterfaceC2546a.class, Executor.class)).m12348e(new InterfaceC2619h() { // from class: W4.f
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return ExecutorsRegistrar.m27799g(interfaceC2616e);
            }
        }).m12346c(), C2614c.m12326d(C2610F.m12312a(InterfaceC2547b.class, ScheduledExecutorService.class), C2610F.m12312a(InterfaceC2547b.class, ExecutorService.class), C2610F.m12312a(InterfaceC2547b.class, Executor.class)).m12348e(new InterfaceC2619h() { // from class: W4.g
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return ExecutorsRegistrar.m27797e(interfaceC2616e);
            }
        }).m12346c(), C2614c.m12326d(C2610F.m12312a(InterfaceC2548c.class, ScheduledExecutorService.class), C2610F.m12312a(InterfaceC2548c.class, ExecutorService.class), C2610F.m12312a(InterfaceC2548c.class, Executor.class)).m12348e(new InterfaceC2619h() { // from class: W4.h
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return ExecutorsRegistrar.m27793a(interfaceC2616e);
            }
        }).m12346c(), C2614c.m12325c(C2610F.m12312a(InterfaceC2549d.class, Executor.class)).m12348e(new InterfaceC2619h() { // from class: W4.i
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return EnumC2696l.INSTANCE;
            }
        }).m12346c());
    }
}
