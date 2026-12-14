package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* JADX INFO: renamed from: Ex0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0511Ex0 implements InterfaceC5304jh0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1446Nx0 P;
    public final /* synthetic */ InterfaceC1446Nx0 Q;

    public /* synthetic */ C0511Ex0(InterfaceC1446Nx0 interfaceC1446Nx0, InterfaceC1446Nx0 interfaceC1446Nx1, int i) {
        this.O = i;
        this.P = interfaceC1446Nx0;
        this.Q = interfaceC1446Nx1;
    }

    @Override // defpackage.InterfaceC5304jh0
    public final void d(InterfaceC1446Nx0 interfaceC1446Nx0) throws Exception {
        InterfaceC1446Nx0 interfaceC1446Nx1 = this.Q;
        InterfaceC1446Nx0 interfaceC1446Nx2 = this.P;
        switch (this.O) {
            case 0:
                int i = ImageProcessingUtil.a;
                if (interfaceC1446Nx2 != null && interfaceC1446Nx1 != null) {
                    interfaceC1446Nx1.close();
                    break;
                }
                break;
            default:
                int i2 = ImageProcessingUtil.a;
                if (interfaceC1446Nx2 != null && interfaceC1446Nx1 != null) {
                    interfaceC1446Nx1.close();
                    break;
                }
                break;
        }
    }
}
