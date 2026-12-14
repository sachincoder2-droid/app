package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C2505Yc U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AE(int i, C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AE(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Float f;
        C0149Bk2 c0149Bk2F;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int i2 = this.T;
            C2505Yc c2505Yc = this.U;
            if (i2 >= 0) {
                Float f2 = new Float(0.0f);
                this.S = 1;
                if (c2505Yc.e(this, f2) == xu) {
                    return xu;
                }
                this.S = 2;
                if (R03.b(320L, this) == xu) {
                    return xu;
                }
                f = new Float(1.0f);
                c0149Bk2F = Ea3.f(0.45f, 200.0f, null, 4);
                this.S = 3;
                if (C2505Yc.c(this.U, f, c0149Bk2F, null, this, 12) == xu) {
                    return xu;
                }
            } else {
                Float f3 = new Float(0.0f);
                this.S = 4;
                if (c2505Yc.e(this, f3) == xu) {
                    return xu;
                }
            }
        } else if (i == 1) {
            Gg3.i(obj);
            this.S = 2;
            if (R03.b(320L, this) == xu) {
                return xu;
            }
            f = new Float(1.0f);
            c0149Bk2F = Ea3.f(0.45f, 200.0f, null, 4);
            this.S = 3;
            if (C2505Yc.c(this.U, f, c0149Bk2F, null, this, 12) == xu) {
                return xu;
            }
        } else if (i == 2) {
            Gg3.i(obj);
            f = new Float(1.0f);
            c0149Bk2F = Ea3.f(0.45f, 200.0f, null, 4);
            this.S = 3;
            if (C2505Yc.c(this.U, f, c0149Bk2F, null, this, 12) == xu) {
                return xu;
            }
        } else {
            if (i != 3 && i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
