package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* JADX INFO: renamed from: Hc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0740Hc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaWallpaperService U;
    public final /* synthetic */ C2195Vc1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0740Hc1(MayaWallpaperService mayaWallpaperService, C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaWallpaperService;
        this.V = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0740Hc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0740Hc1 c0740Hc1 = new C0740Hc1(this.U, this.V, interfaceC4174fU);
        c0740Hc1.T = obj;
        return c0740Hc1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                MayaWallpaperService mayaWallpaperService = this.U;
                C2195Vc1 c2195Vc1 = this.V;
                InterfaceC9308ye0 interfaceC9308ye0C = AbstractC7301r83.c(new C0636Gc1(S72.g.d(mayaWallpaperService.getApplicationContext()).f, c2195Vc1, 0));
                C0324Dc1 c0324Dc1 = new C0324Dc1(c2195Vc1, 1);
                this.S = 1;
                if (interfaceC9308ye0C.b(c0324Dc1, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
