package defpackage;

import android.app.WallpaperManager;
import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class IQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IQ2(Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IQ2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        IQ2 iq2 = new IQ2(this.T, this.U, interfaceC4174fU);
        iq2.S = obj;
        return iq2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Object nu3;
        Gg3.i(obj);
        OQ2 oq2 = OQ2.a;
        try {
            nu1 = WallpaperManager.getInstance(this.T);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        WallpaperManager wallpaperManager = (WallpaperManager) nu1;
        if (wallpaperManager == null) {
            return EQ2.NO_SERVICE;
        }
        try {
            nu2 = Boolean.valueOf(wallpaperManager.isWallpaperSupported() && wallpaperManager.isSetWallpaperAllowed());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = Boolean.TRUE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        if (!((Boolean) nu2).booleanValue()) {
            return EQ2.NOT_ALLOWED;
        }
        try {
            wallpaperManager.clear(this.U);
            nu3 = UG2.a;
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        Throwable thA = OU1.a(nu3);
        if (thA == null) {
            return EQ2.RAN;
        }
        File file = AbstractC3806e6.a;
        AbstractC1258Mc0.m("WALLPAPER clear threw ", thA);
        return EQ2.THREW;
    }
}
