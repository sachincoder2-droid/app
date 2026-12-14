package defpackage;

/* JADX INFO: renamed from: b82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3017b82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0141Bi2 U;
    public final /* synthetic */ C0335Df0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3017b82(InterfaceC0141Bi2 interfaceC0141Bi2, C0335Df0 c0335Df0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0141Bi2;
        this.V = c0335Df0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3017b82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3017b82 c3017b82 = new C3017b82(this.U, this.V, interfaceC4174fU);
        c3017b82.T = obj;
        return c3017b82;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(150L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        try {
            this.V.b();
        } catch (Throwable unused) {
        }
        InterfaceC0141Bi2 interfaceC0141Bi2 = this.U;
        if (interfaceC0141Bi2 != null) {
            ((C7671sY) interfaceC0141Bi2).b();
        }
        return UG2.a;
    }
}
