package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: oD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6519oD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4696hQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ CameraManager V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6519oD2(CameraManager cameraManager, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = cameraManager;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6519oD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6519oD2 c6519oD2 = new C6519oD2(this.V, this.W, interfaceC4174fU);
        c6519oD2.U = obj;
        return c6519oD2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4696hQ1 c4696hQ1;
        WU wu;
        XU xu = XU.O;
        int i = this.T;
        String str = this.W;
        CameraManager cameraManager = this.V;
        if (i == 0) {
            Gg3.i(obj);
            WU wu2 = (WU) this.U;
            c4696hQ1 = new C4696hQ1();
            wu = wu2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4696hQ1 = this.S;
            wu = (WU) this.U;
            try {
                Gg3.i(obj);
            } catch (Throwable th) {
                try {
                    cameraManager.setTorchMode(str, false);
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
        while (AbstractC8746wY2.j(wu)) {
            boolean z = !c4696hQ1.O;
            c4696hQ1.O = z;
            try {
                cameraManager.setTorchMode(str, z);
            } catch (Throwable unused2) {
            }
            this.U = wu;
            this.S = c4696hQ1;
            this.T = 1;
            if (R03.b(450L, this) == xu) {
                return xu;
            }
        }
        try {
            cameraManager.setTorchMode(str, false);
        } catch (Throwable unused3) {
        }
        return UG2.a;
    }
}
