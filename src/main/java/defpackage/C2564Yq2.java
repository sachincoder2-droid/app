package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;

/* JADX INFO: renamed from: Yq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2564Yq2 implements InterfaceC3496cx, InterfaceC1905Si {
    public final /* synthetic */ C7821t52 O;
    public final /* synthetic */ List P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ C2564Yq2(C8019tp2 c8019tp2, CameraDevice cameraDevice, C7821t52 c7821t52, List list) {
        this.Q = c8019tp2;
        this.R = cameraDevice;
        this.O = c7821t52;
        this.P = list;
    }

    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        return super/*Zq2*/.l((CameraDevice) this.R, this.O, this.P);
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        String str;
        C2668Zq2 c2668Zq2 = (C2668Zq2) this.Q;
        List list = this.P;
        LS1 ls1 = (LS1) this.R;
        C7821t52 c7821t52 = this.O;
        synchronized (c2668Zq2.a) {
            synchronized (c2668Zq2.a) {
                c2668Zq2.m();
                if (!list.isEmpty()) {
                    int i = 0;
                    do {
                        try {
                            ((SX) list.get(i)).d();
                            i++;
                        } catch (RX e) {
                            for (int i2 = i - 1; i2 >= 0; i2--) {
                                ((SX) list.get(i2)).b();
                            }
                            throw e;
                        }
                    } while (i < list.size());
                }
                c2668Zq2.k = list;
            }
            Re3.f("The openCaptureSessionCompleter can only set once!", c2668Zq2.i == null);
            c2668Zq2.i = c3229bx;
            ((C0618Fy) ls1.O).d(c7821t52);
            str = "openCaptureSession[session=" + c2668Zq2 + "]";
        }
        return str;
    }

    public /* synthetic */ C2564Yq2(C2668Zq2 c2668Zq2, List list, LS1 ls1, C7821t52 c7821t52) {
        this.Q = c2668Zq2;
        this.P = list;
        this.R = ls1;
        this.O = c7821t52;
    }
}
