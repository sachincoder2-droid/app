package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collections;

/* JADX INFO: renamed from: Kx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1134Kx implements InterfaceC1861Rx {
    public final C8316ux a;
    public boolean b = false;

    public C1134Kx(C8316ux c8316ux) {
        this.a = c8316ux;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final InterfaceFutureC7364rO0 b(TotalCaptureResult totalCaptureResult) {
        Integer num;
        Integer num2;
        C0831Hz0 c0831Hz0F = Z03.f(Boolean.TRUE);
        if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
            return c0831Hz0F;
        }
        int iIntValue = num.intValue();
        if ((iIntValue == 1 || iIntValue == 2) && (num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE)) != null && num2.intValue() == 0) {
            this.b = true;
            C8777wf0 c8777wf0 = this.a.U;
            if (c8777wf0.b) {
                C6236nA c6236nA = new C6236nA();
                c6236nA.c = c8777wf0.c;
                c6236nA.f = true;
                C2911ak1 c2911ak1G = C2911ak1.g();
                c2911ak1G.p(C3500cy.N(CaptureRequest.CONTROL_AF_TRIGGER), 1);
                c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
                c6236nA.b(new C1653Px());
                c8777wf0.a.p(Collections.singletonList(c6236nA.d()));
            }
        }
        return c0831Hz0F;
    }

    @Override // defpackage.InterfaceC1861Rx
    public final void c() {
        if (this.b) {
            this.a.U.a(true, false);
        }
    }
}
