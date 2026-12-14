package defpackage;

import java.io.File;

/* JADX INFO: renamed from: Uc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2091Uc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2195Vc1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2091Uc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2091Uc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2091Uc1 c2091Uc1 = new C2091Uc1(this.U, interfaceC4174fU);
        c2091Uc1.T = obj;
        return c2091Uc1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C2195Vc1 c2195Vc1 = this.U;
                this.S = 1;
                if (C2195Vc1.a(c2195Vc1, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("WALLPAPER loadPack failed: ", thA);
        }
        this.U.B = false;
        C2195Vc1 c2195Vc2 = this.U;
        if (c2195Vc2.C) {
            c2195Vc2.f(false);
        }
        return ug2;
    }
}
