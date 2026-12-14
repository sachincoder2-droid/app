package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: sw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7777sw0 implements InterfaceC5304jh0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C7777sw0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC5304jh0
    public final void d(InterfaceC1446Nx0 interfaceC1446Nx0) {
        InterfaceC5304jh0 interfaceC5304jh0;
        switch (this.O) {
            case 0:
                C8313uw0 c8313uw0 = (C8313uw0) ((WeakReference) ((C8045tw0) this.P).S).get();
                if (c8313uw0 != null) {
                    c8313uw0.h0.execute(new Z9(c8313uw0, 25));
                    return;
                }
                return;
            default:
                C7937tX1 c7937tX1 = (C7937tX1) this.P;
                synchronized (c7937tX1.O) {
                    try {
                        int i = c7937tX1.P - 1;
                        c7937tX1.P = i;
                        if (c7937tX1.Q && i == 0) {
                            c7937tX1.close();
                        }
                        interfaceC5304jh0 = c7937tX1.T;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (interfaceC5304jh0 != null) {
                    interfaceC5304jh0.d(interfaceC1446Nx0);
                    return;
                }
                return;
        }
    }
}
