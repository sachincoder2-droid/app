package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: renamed from: Tc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1987Tc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2195Vc1 S;
    public final /* synthetic */ SurfaceTexture T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1987Tc1(C2195Vc1 c2195Vc1, SurfaceTexture surfaceTexture, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2195Vc1;
        this.T = surfaceTexture;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1987Tc1 c1987Tc1 = (C1987Tc1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1987Tc1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1987Tc1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        int i = C2195Vc1.J;
        C2195Vc1 c2195Vc1 = this.S;
        c2195Vc1.getClass();
        AbstractC3806e6.c("WALLPAPER GL ready");
        c2195Vc1.c();
        Surface surface = c2195Vc1.c;
        if (surface != null) {
            surface.release();
        }
        c2195Vc1.c = new Surface(this.T);
        c2195Vc1.d = null;
        c2195Vc1.o = false;
        c2195Vc1.e();
        return UG2.a;
    }
}
