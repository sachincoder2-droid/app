package defpackage;

/* JADX INFO: renamed from: Aw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091Aw0 implements QI2, InterfaceC0199Bx0, JD0 {
    public static final C0358Dl P;
    public static final C0358Dl Q;
    public static final C0358Dl R;
    public static final C0358Dl S;
    public static final C0358Dl T;
    public static final C0358Dl U;
    public static final C0358Dl V;
    public static final C0358Dl W;
    public final C7239qv1 O;

    static {
        Class cls = Integer.TYPE;
        P = new C0358Dl(null, "camerax.core.imageCapture.captureMode", cls);
        Q = new C0358Dl(null, "camerax.core.imageCapture.flashMode", cls);
        R = new C0358Dl(null, "camerax.core.imageCapture.captureBundle", C5700lA.class);
        S = new C0358Dl(null, "camerax.core.imageCapture.bufferFormat", Integer.class);
        T = new C0358Dl(null, "camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC1758Qx0.class);
        U = new C0358Dl(null, "camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        V = new C0358Dl(null, "camerax.core.imageCapture.flashType", cls);
        W = new C0358Dl(null, "camerax.core.imageCapture.jpegCompressionQuality", cls);
    }

    public C0091Aw0(C7239qv1 c7239qv1) {
        this.O = c7239qv1;
    }

    @Override // defpackage.WN1
    public final LQ c() {
        return this.O;
    }

    @Override // defpackage.InterfaceC9657zx0
    public final int o() {
        return ((Integer) h(InterfaceC9657zx0.k)).intValue();
    }
}
