package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class G21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ File T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G21(File file, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = file;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((G21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        G21 g21 = new G21(this.T, interfaceC4174fU);
        g21.S = obj;
        return g21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = Boolean.valueOf(this.T.delete());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
