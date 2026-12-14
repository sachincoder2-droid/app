package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class CL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ C3064bK T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CL(ML ml, C3064bK c3064bK, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3064bK;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CL(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        HK hk = this.S.f;
        C3064bK c3064bK = this.T;
        File fileK = hk.k(c3064bK);
        return Boolean.valueOf(fileK == null ? false : hk.h(c3064bK, fileK, this.U));
    }
}
