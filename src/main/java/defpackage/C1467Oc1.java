package defpackage;

import android.content.Context;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Oc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1467Oc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3724dn T;
    public final /* synthetic */ MayaWallpaperService U;
    public final /* synthetic */ C2195Vc1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467Oc1(C3724dn c3724dn, MayaWallpaperService mayaWallpaperService, C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3724dn;
        this.U = mayaWallpaperService;
        this.V = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1467Oc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1467Oc1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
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
        File file = AbstractC3806e6.a;
        C3724dn c3724dn = this.T;
        PU1.f("WALLPAPER self-heal refetch ", c3724dn.a);
        ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
        MayaWallpaperService mayaWallpaperService = this.U;
        AbstractC7740sn.a(mayaWallpaperService.getApplicationContext(), c3724dn);
        C3208br2 c3208br2 = C0054An.a;
        Context applicationContext = mayaWallpaperService.getApplicationContext();
        this.S = 1;
        if (AbstractC5030if3.h(AbstractC5651l00.b, new C9348yn(applicationContext, c3724dn, C3673dc.s0, null), this) == xu) {
            return xu;
        }
        C2195Vc1 c2195Vc1 = this.V;
        c2195Vc1.r = false;
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        C1363Nc1 c1363Nc1 = new C1363Nc1(c2195Vc1, null);
        this.S = 2;
        if (AbstractC5030if3.h(c6946pp0, c1363Nc1, this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
