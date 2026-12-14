package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NR1 T;
    public final /* synthetic */ Integer U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UQ1(NR1 nr1, Integer num, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = nr1;
        this.U = num;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UQ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new UQ1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objJ;
        XU xu = XU.O;
        int i = this.S;
        NR1 nr1 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C5124j2 c5124j2 = nr1.b;
            this.S = 1;
            C8289uq0 c8289uq0 = C5124j2.f;
            objJ = c5124j2.j(null, this);
            if (objJ == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objJ = ((OU1) obj).O;
        }
        StringBuilder sb = new StringBuilder("relink after ");
        sb.append(this.U);
        sb.append(" ok=");
        sb.append(!(objJ instanceof NU1));
        String string = sb.toString();
        nr1.getClass();
        NR1.U(string);
        nr1.j();
        return UG2.a;
    }
}
