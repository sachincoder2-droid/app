package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class BK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HK S;
    public final /* synthetic */ File T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BK(HK hk, File file, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = hk;
        this.T = file;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BK(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(this.S.f(this.T));
    }
}
