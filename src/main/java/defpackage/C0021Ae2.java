package defpackage;

/* JADX INFO: renamed from: Ae2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0021Ae2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C0853Ie2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0021Ae2(long j, InterfaceC4174fU interfaceC4174fU, C0853Ie2 c0853Ie2) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0021Ae2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0021Ae2(this.T, interfaceC4174fU, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(this.T, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C0853Ie2 c0853Ie2 = this.U;
        C4253fl1 c4253fl1 = c0853Ie2.k;
        if (c4253fl1 != null) {
            c4253fl1.f();
        }
        c0853Ie2.k = null;
        return UG2.a;
    }
}
