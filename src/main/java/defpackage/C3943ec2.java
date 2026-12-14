package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ec2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3943ec2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C5281jc2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3943ec2(boolean z, C5281jc2 c5281jc2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = c5281jc2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3943ec2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3943ec2 c3943ec2 = new C3943ec2(this.T, this.U, interfaceC4174fU);
        c3943ec2.S = obj;
        return c3943ec2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean z = this.T;
        C5281jc2 c5281jc2 = this.U;
        if (!z) {
            c5281jc2.getClass();
        }
        GD0 gd0 = C5281jc2.g;
        c5281jc2.getClass();
        List listC = C5281jc2.c();
        List listH = null;
        if (!listC.isEmpty()) {
            return new XC(3, null, listC);
        }
        c5281jc2.getClass();
        try {
            nu1 = c5281jc2.c.exists() ? AbstractC3946ed0.m(c5281jc2.c) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str != null) {
            c5281jc2.getClass();
            listH = C5281jc2.h(str);
        }
        Q50 q50 = Q50.O;
        if (listH == null) {
            listH = q50;
        }
        if (!listH.isEmpty()) {
            return new XC(2, "Showing your saved copy - the skill list has not arrived from our server yet. Open the app once with the internet on, then Refresh.", listH);
        }
        c5281jc2.getClass();
        List listC2 = C5281jc2.c();
        return listC2.isEmpty() ^ true ? new XC(3, "Showing the skills delivered to this phone. Install works offline.", listC2) : new XC(4, "Store didn't load and no local copy was found.", q50);
    }
}
