package defpackage;

/* JADX INFO: renamed from: Vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2249Vq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ C3735dq U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249Vq(C0853Ie2 c0853Ie2, C3735dq c3735dq, String str, C3842eE c3842eE, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = c3735dq;
        this.V = str;
        this.W = c3842eE;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2249Vq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        return new C2249Vq(this.T, this.U, this.V, (C3842eE) this.W, interfaceC6123mk1, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC9305yd2 c6358nd2;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    C0853Ie2 c0853Ie2 = this.T;
                    String str = this.U.a;
                    String str2 = this.V;
                    this.S = 1;
                    c0853Ie2.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1472Od2(null, c0853Ie2, str, str2), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                c6358nd2 = (InterfaceC9305yd2) obj;
            } catch (Exception unused) {
                c6358nd2 = new C6358nd2(EnumC3468cq.a0);
            }
            interfaceC6123mk1.setValue(Boolean.FALSE);
            if (c6358nd2 instanceof C7697sd2) {
                this.W.k(c6358nd2);
            } else if (AbstractC2894ag3.b(c6358nd2, C7965td2.a)) {
                this.Y.setValue(Boolean.TRUE);
            } else {
                this.Z.setValue(AbstractC3424cf3.a(c6358nd2));
            }
            return UG2.a;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
