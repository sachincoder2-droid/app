package defpackage;

/* JADX INFO: renamed from: q91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7037q91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6289nN0 T;
    public final /* synthetic */ C0853Ie2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7037q91(InterfaceC6289nN0 interfaceC6289nN0, C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6289nN0;
        this.U = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7037q91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7037q91(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C6825pN0 c6825pN0F = this.T.f();
            EnumC3344cN0 enumC3344cN0 = EnumC3344cN0.R;
            C6769p91 c6769p91 = new C6769p91(this.U, null);
            this.S = 1;
            if (AbstractC8785wg3.d(c6825pN0F, enumC3344cN0, c6769p91, this) == xu) {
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
