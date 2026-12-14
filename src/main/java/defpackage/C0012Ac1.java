package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* JADX INFO: renamed from: Ac1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0012Ac1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaWallpaperService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0012Ac1(MayaWallpaperService mayaWallpaperService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0012Ac1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0012Ac1 c0012Ac1 = new C0012Ac1(this.U, interfaceC4174fU);
        c0012Ac1.T = obj;
        return c0012Ac1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WM0 wm0V;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    wm0V = (WM0) this.T;
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            }
            Gg3.i(obj);
            wm0V = WM0.w.v(this.U.getApplicationContext());
            this.T = wm0V;
            this.S = 1;
            if (wm0V.I(this) == xu) {
                return xu;
            }
            if (wm0V.g.getValue() == XM0.O) {
                this.T = null;
                this.S = 2;
                if (wm0V.l(2500L, this) == xu) {
                    return xu;
                }
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
