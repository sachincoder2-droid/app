package defpackage;

/* JADX INFO: renamed from: fW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4184fW1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AbstractC4452gW1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4184fW1(AbstractC4452gW1 abstractC4452gW1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = abstractC4452gW1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4184fW1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4184fW1 c4184fW1 = new C4184fW1(this.U, interfaceC4174fU);
        c4184fW1.T = obj;
        return c4184fW1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return UG2.a;
        }
        Gg3.i(obj);
        WU wu = (WU) this.T;
        AbstractC4452gW1 abstractC4452gW1 = this.U;
        C3398ca2 c3398ca2 = abstractC4452gW1.b0.a;
        C1578Pe0 c1578Pe0 = new C1578Pe0(7, abstractC4452gW1, wu);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c1578Pe0, this);
        return xu;
    }
}
