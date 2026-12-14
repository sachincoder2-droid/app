package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* JADX INFO: renamed from: Ec1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0428Ec1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaWallpaperService T;
    public final /* synthetic */ C2195Vc1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0428Ec1(MayaWallpaperService mayaWallpaperService, C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaWallpaperService;
        this.U = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C0428Ec1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0428Ec1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WM0 wm0V = WM0.w.v(this.T.getApplicationContext());
            C0324Dc1 c0324Dc1 = new C0324Dc1(this.U, 0);
            this.S = 1;
            if (wm0V.p.O.b(c0324Dc1, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
