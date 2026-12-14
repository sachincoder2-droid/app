package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* JADX INFO: renamed from: Rc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1779Rc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C2195Vc1 T;
    public final /* synthetic */ KY1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C3724dn W;
    public final /* synthetic */ MayaWallpaperService X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1779Rc1(C2195Vc1 c2195Vc1, KY1 ky1, boolean z, C3724dn c3724dn, MayaWallpaperService mayaWallpaperService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2195Vc1;
        this.U = ky1;
        this.V = z;
        this.W = c3724dn;
        this.X = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1779Rc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1779Rc1 c1779Rc1 = new C1779Rc1(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
        c1779Rc1.S = obj;
        return c1779Rc1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        WU wu = (WU) this.S;
        KY1 ky1 = this.T.k;
        KY1 ky2 = this.U;
        UG2 ug2 = UG2.a;
        if (ky1 != ky2) {
            return ug2;
        }
        this.T.k = null;
        C2195Vc1 c2195Vc1 = this.T;
        c2195Vc1.d = null;
        c2195Vc1.o = true;
        if (this.V && !c2195Vc1.F) {
            this.T.F = true;
            AbstractC5030if3.f(wu, AbstractC5651l00.b, 0, new C1675Qc1(this.W, this.X, this.T, null), 2);
        }
        return ug2;
    }
}
