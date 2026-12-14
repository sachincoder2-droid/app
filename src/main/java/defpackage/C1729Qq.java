package defpackage;

/* JADX INFO: renamed from: Qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1729Qq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C0378Dq U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C2628Zg2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1729Qq(boolean z, C0378Dq c0378Dq, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = c0378Dq;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1729Qq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1729Qq(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                if (!this.T) {
                    return ug2;
                }
                C0378Dq c0378Dq = this.U;
                interfaceC6123mk2.setValue(c0378Dq.e(true));
                if (((EnumC3468cq) interfaceC6123mk2.getValue()) != null) {
                    return ug2;
                }
                interfaceC6123mk1.setValue(Boolean.TRUE);
                I i2 = new I(this.X, 10);
                this.S = 1;
                obj = c0378Dq.f(8000L, i2, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            EnumC3468cq enumC3468cq = (EnumC3468cq) obj;
            if (enumC3468cq != null) {
                interfaceC6123mk2.setValue(enumC3468cq);
            }
            interfaceC6123mk1.setValue(Boolean.FALSE);
            return ug2;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
