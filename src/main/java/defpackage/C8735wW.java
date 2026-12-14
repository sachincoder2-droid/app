package defpackage;

/* JADX INFO: renamed from: wW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8735wW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ PW T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8735wW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C8735wW) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8735wW(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            XN1 xn1 = this.T.R;
            C8467vW c8467vW = C8467vW.P;
            this.S = 1;
            if (xn1.O.b(c8467vW, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
