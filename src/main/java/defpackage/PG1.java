package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5730lH1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PG1(C5730lH1 c5730lH1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5730lH1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PG1(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Gg3.i(obj);
        FW1 fw1 = (FW1) this.S.h.getValue();
        if (fw1 == null) {
            i = -2;
        } else {
            if (!AbstractC2894ag3.b(fw1.a, this.T)) {
                fw1 = null;
            }
            if (fw1 != null) {
                i = fw1.f;
            } else {
                i = -2;
            }
        }
        return new Integer(i + 1);
    }
}
