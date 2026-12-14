package defpackage;

/* JADX INFO: renamed from: cx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3499cx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3499cx2(String str, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3499cx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3499cx2(this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jLongValue;
        C8322uy1 c8322uy1;
        int iH;
        String str;
        C5283jd c5283jd;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jLongValue = this.S;
                Gg3.i(obj);
            }
            do {
                C6172mw2 c6172mw2 = AbstractC8051tx2.a;
                c8322uy1 = this.V;
                iH = c8322uy1.h();
                str = this.U;
                if (iH < str.length()) {
                    return UG2.a;
                }
                c5283jd = new C5283jd(str, jLongValue, c8322uy1, 6);
                this.S = jLongValue;
                this.T = 2;
            } while (X53.f(c5283jd, this) != xu);
            return xu;
        }
        Gg3.i(obj);
        C2248Vp2 c2248Vp2 = C2248Vp2.m0;
        this.T = 1;
        obj = X53.f(c2248Vp2, this);
        if (obj == xu) {
            return xu;
        }
        jLongValue = ((Number) obj).longValue();
        do {
            C6172mw2 c6172mw3 = AbstractC8051tx2.a;
            c8322uy1 = this.V;
            iH = c8322uy1.h();
            str = this.U;
            if (iH < str.length()) {
                return UG2.a;
            }
            c5283jd = new C5283jd(str, jLongValue, c8322uy1, 6);
            this.S = jLongValue;
            this.T = 2;
        } while (X53.f(c5283jd, this) != xu);
        return xu;
    }
}
