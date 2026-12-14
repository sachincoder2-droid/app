package defpackage;

/* JADX INFO: renamed from: zn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9619zn2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0057An2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9619zn2(C0057An2 c0057An2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c0057An2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9619zn2) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9619zn2 c9619zn2 = new C9619zn2(this.U, interfaceC4174fU);
        c9619zn2.T = obj;
        return c9619zn2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            C9351yn2 c9351yn2 = new C9351yn2(this.U, null);
            this.S = 1;
            if (B93.d(c3738dq2, c9351yn2, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
