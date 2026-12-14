package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Kz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1142Kz implements InterfaceC1960Sv2 {
    public static final C0358Dl P = new C0358Dl(null, "camerax.core.appConfig.cameraFactoryProvider", C2485Xx.class);
    public static final C0358Dl Q = new C0358Dl(null, "camerax.core.appConfig.deviceSurfaceManagerProvider", C2589Yx.class);
    public static final C0358Dl R = new C0358Dl(null, "camerax.core.appConfig.useCaseConfigFactoryProvider", C2485Xx.class);
    public static final C0358Dl S = new C0358Dl(null, "camerax.core.appConfig.cameraExecutor", Executor.class);
    public static final C0358Dl T = new C0358Dl(null, "camerax.core.appConfig.schedulerHandler", Handler.class);
    public static final C0358Dl U = new C0358Dl(null, "camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    public static final C0358Dl V = new C0358Dl(null, "camerax.core.appConfig.availableCamerasLimiter", C7520rz.class);
    public final C7239qv1 O;

    public C1142Kz(C7239qv1 c7239qv1) {
        this.O = c7239qv1;
    }

    @Override // defpackage.WN1
    public final LQ c() {
        return this.O;
    }

    public final C7520rz e() {
        Object objH;
        C0358Dl c0358Dl = V;
        C7239qv1 c7239qv1 = this.O;
        c7239qv1.getClass();
        try {
            objH = c7239qv1.h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (C7520rz) objH;
    }

    public final C2485Xx g() {
        Object objH;
        C0358Dl c0358Dl = P;
        C7239qv1 c7239qv1 = this.O;
        c7239qv1.getClass();
        try {
            objH = c7239qv1.h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (C2485Xx) objH;
    }

    public final C2589Yx i() {
        Object objH;
        C0358Dl c0358Dl = Q;
        C7239qv1 c7239qv1 = this.O;
        c7239qv1.getClass();
        try {
            objH = c7239qv1.h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (C2589Yx) objH;
    }

    public final C2485Xx n() {
        Object objH;
        C0358Dl c0358Dl = R;
        C7239qv1 c7239qv1 = this.O;
        c7239qv1.getClass();
        try {
            objH = c7239qv1.h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        return (C2485Xx) objH;
    }
}
