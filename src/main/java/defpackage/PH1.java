package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PH1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PH1(InterfaceC4174fU interfaceC4174fU, C8322uy1 c8322uy1, String str, String str2, List list) {
        super(2, interfaceC4174fU);
        this.S = list;
        this.T = str;
        this.U = str2;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        PH1 ph1 = (PH1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        ph1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        String str = this.U;
        return new PH1(interfaceC4174fU, this.V, this.T, str, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = this.S;
        C7130qW1 c7130qW1 = (C7130qW1) AbstractC6552oM.S(list);
        C8322uy1 c8322uy1 = this.V;
        if (c8322uy1.h() >= 0 && list.size() > c8322uy1.h() && c7130qW1 != null && !AbstractC6086mc3.s(c7130qW1, this.T, this.U)) {
            C7190qj0.b(C7190qj0.a, EnumC8377v92.m0, 0.0f, 6);
        }
        c8322uy1.i(list.size());
        return UG2.a;
    }
}
