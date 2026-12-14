package defpackage;

/* JADX INFO: renamed from: cO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3350cO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ byte[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3350cO2(byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3350cO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3350cO2 c3350cO2 = new C3350cO2(this.T, interfaceC4174fU);
        c3350cO2.S = obj;
        return c3350cO2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = C9238yN2.C(this.T);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
