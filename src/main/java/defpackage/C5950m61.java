package defpackage;

import java.io.File;

/* JADX INFO: renamed from: m61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5950m61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ File T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5950m61(File file, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = file;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5950m61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5950m61 c5950m61 = new C5950m61(this.T, interfaceC4174fU);
        c5950m61.S = obj;
        return c5950m61;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = AbstractC3946ed0.k(this.T);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
