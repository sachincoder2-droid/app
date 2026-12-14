package defpackage;

import com.getmaya.android.MainActivity;

/* JADX INFO: renamed from: fZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4195fZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3454cm1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C5398k30 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4195fZ0(InterfaceC4174fU interfaceC4174fU, WU wu, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1, C3454cm1 c3454cm1, String str) {
        super(2, interfaceC4174fU);
        this.T = c3454cm1;
        this.U = interfaceC6123mk1;
        this.V = wu;
        this.W = str;
        this.X = c5398k30;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4195fZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4195fZ0 c4195fZ0 = new C4195fZ0(interfaceC4174fU, this.V, this.X, (InterfaceC6123mk1) this.U, this.T, this.W);
        c4195fZ0.S = obj;
        return c4195fZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        String str = (String) this.U.getValue();
        UG2 ug2 = UG2.a;
        if (str == null) {
            return ug2;
        }
        C3454cm1 c3454cm1 = this.T;
        if (c3454cm1.f() == null) {
            return ug2;
        }
        if (C1381Nh.O.j()) {
            C5571kh c5571kh = (C5571kh) AbstractC5839lh.a.get(str);
            if ((c5571kh != null ? c5571kh.a : 0) != 3) {
                return ug2;
            }
        }
        try {
            U7.n(this.V, this.W, c3454cm1, this.X, str);
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        OU1.a(nu1);
        MainActivity.p0.i(null);
        return ug2;
    }
}
