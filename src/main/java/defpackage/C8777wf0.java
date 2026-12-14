package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.Collections;

/* JADX INFO: renamed from: wf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8777wf0 {
    public static final MeteringRectangle[] i = new MeteringRectangle[0];
    public final C8316ux a;
    public volatile boolean b = false;
    public int c = 1;
    public C8509vf0 d = null;
    public MeteringRectangle[] e;
    public MeteringRectangle[] f;
    public MeteringRectangle[] g;
    public C3229bx h;

    public C8777wf0(C8316ux c8316ux) {
        MeteringRectangle[] meteringRectangleArr = i;
        this.e = meteringRectangleArr;
        this.f = meteringRectangleArr;
        this.g = meteringRectangleArr;
        this.h = null;
        this.a = c8316ux;
    }

    public final void a(boolean z, boolean z2) {
        if (this.b) {
            C6236nA c6236nA = new C6236nA();
            c6236nA.f = true;
            c6236nA.c = this.c;
            C2911ak1 c2911ak1G = C2911ak1.g();
            if (z) {
                c2911ak1G.p(C3500cy.N(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                c2911ak1G.p(C3500cy.N(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
            this.a.p(Collections.singletonList(c6236nA.d()));
        }
    }
}
