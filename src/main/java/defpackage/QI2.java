package defpackage;

import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
public interface QI2 extends InterfaceC1960Sv2, UI2, InterfaceC9657zx0 {
    public static final C0358Dl D = new C0358Dl(null, "camerax.core.useCase.defaultSessionConfig", C6750p52.class);
    public static final C0358Dl E = new C0358Dl(null, "camerax.core.useCase.defaultCaptureConfig", C6504oA.class);
    public static final C0358Dl F = new C0358Dl(null, "camerax.core.useCase.sessionConfigUnpacker", C3767dy.class);
    public static final C0358Dl G = new C0358Dl(null, "camerax.core.useCase.captureConfigUnpacker", C0926Ix.class);
    public static final C0358Dl H = new C0358Dl(null, "camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);
    public static final C0358Dl I = new C0358Dl(null, "camerax.core.useCase.cameraSelector", C7520rz.class);
    public static final C0358Dl J = new C0358Dl(null, "camerax.core.useCase.targetFrameRate", Range.class);
    public static final C0358Dl K;
    public static final C0358Dl L;
    public static final C0358Dl M;

    static {
        Class cls = Boolean.TYPE;
        K = new C0358Dl(null, "camerax.core.useCase.zslDisabled", cls);
        L = new C0358Dl(null, "camerax.core.useCase.highResolutionDisabled", cls);
        M = new C0358Dl(null, "camerax.core.useCase.captureType", SI2.class);
    }

    default SI2 m() {
        return (SI2) h(M);
    }
}
