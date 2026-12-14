package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.work.impl.WorkDatabase;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: renamed from: wx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8852wx implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ RunnableC8852wx(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = 1;
        Object obj = this.S;
        Object obj2 = this.R;
        Object obj3 = this.Q;
        Object obj4 = this.P;
        switch (this.O) {
            case 0:
                C0406Dx c0406Dx = (C0406Dx) obj4;
                C9183yA c9183yA = (C9183yA) obj3;
                c0406Dx.d0.remove(c9183yA);
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0Z = c0406Dx.z(c9183yA);
                SX sx = (SX) obj2;
                sx.a();
                Z03.l(Arrays.asList(interfaceFutureC7364rO0Z, Z03.h(sx.e))).a((Runnable) obj, AbstractC3162bg3.b());
                break;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((C7780sx) obj4).b).onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                break;
            case 2:
                ((CameraCaptureSession.CaptureCallback) ((C7780sx) obj4).b).onCaptureProgressed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureResult) obj);
                break;
            case 3:
                ((CameraCaptureSession.CaptureCallback) ((C7780sx) obj4).b).onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureFailure) obj);
                break;
            case 4:
                C0674Gm c0674Gm = (C0674Gm) obj3;
                C2485Xx c2485Xx = (C2485Xx) obj2;
                C1086Kl c1086Kl = (C1086Kl) obj;
                BX bx = (BX) obj4;
                bx.getClass();
                Logger logger = BX.f;
                try {
                    VE2 ve2A = bx.c.a(c0674Gm.a);
                    if (ve2A == null) {
                        String str = "Transport backend '" + c0674Gm.a + "' is not registered";
                        logger.warning(str);
                        new IllegalArgumentException(str);
                        c2485Xx.getClass();
                    } else {
                        ((C6866pX1) bx.e).y(new C8379vA(bx, c0674Gm, ((C3303cD) ve2A).a(c1086Kl), i));
                        c2485Xx.getClass();
                    }
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    c2485Xx.getClass();
                    return;
                }
                break;
            case 5:
                W30 w30 = (W30) obj3;
                C0675Gm0 c0675Gm0 = (C0675Gm0) obj2;
                C3229bx c3229bx = (C3229bx) obj;
                KX kx = (KX) obj4;
                kx.getClass();
                try {
                    kx.a.l(w30, c0675Gm0);
                    c3229bx.b(null);
                } catch (RuntimeException e2) {
                    c3229bx.c(e2);
                    return;
                }
                break;
            case 6:
                ((C9653zw0) obj4).H((C6956pr2) obj3, (Executor) obj2, (InterfaceC9385yw0) obj);
                break;
            case 7:
                List list = (List) obj4;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((BZ1) it.next()).a(((C3382cW2) obj3).a);
                }
                FZ1.b((QQ) obj2, (WorkDatabase) obj, list);
                break;
            default:
                C5171jB2 c5171jB2 = (C5171jB2) obj4;
                C8379vA c8379vA = c5171jB2.l;
                if (c8379vA != null) {
                    c8379vA.d();
                    c5171jB2.l = null;
                }
                ((Surface) obj3).release();
                if (c5171jB2.g == ((InterfaceFutureC7364rO0) obj2)) {
                    c5171jB2.g = null;
                }
                if (c5171jB2.h == ((C1105Kp2) obj)) {
                    c5171jB2.h = null;
                }
                break;
        }
    }
}
