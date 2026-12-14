package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: hZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4731hZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3454cm1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4731hZ0(InterfaceC4174fU interfaceC4174fU, WU wu, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1, C3454cm1 c3454cm1, String str) {
        super(2, interfaceC4174fU);
        this.T = c3454cm1;
        this.U = interfaceC6123mk1;
        this.V = wu;
        this.W = str;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4731hZ0 c4731hZ0 = (C4731hZ0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4731hZ0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4731hZ0 c4731hZ0 = new C4731hZ0(interfaceC4174fU, this.V, this.X, (InterfaceC6123mk1) this.U, this.T, this.W);
        c4731hZ0.S = obj;
        return c4731hZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.U).getValue()).booleanValue();
        UG2 ug2 = UG2.a;
        if (zBooleanValue) {
            C3454cm1 c3454cm1 = this.T;
            if (c3454cm1.f() != null) {
                C2544Yl2 c2544Yl2 = MayaForegroundService.t7;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                try {
                    U7.n(this.V, this.W, c3454cm1, this.X, "license");
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                OU1.a(nu1);
            }
        }
        return ug2;
    }
}
