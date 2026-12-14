package defpackage;

/* JADX INFO: renamed from: Nd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1368Nd2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C4045f00 T;
    public final /* synthetic */ C0853Ie2 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1368Nd2(C4045f00 c4045f00, C0853Ie2 c0853Ie2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4045f00;
        this.U = c0853Ie2;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1368Nd2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1368Nd2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        XU xu = XU.O;
        int i = this.S;
        C7965td2 c7965td2 = C7965td2.a;
        String str2 = this.V;
        C4045f00 c4045f00 = this.T;
        C0853Ie2 c0853Ie2 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            C1630Pr0 c1630Pr0 = c4045f00.a;
            if (c1630Pr0.g < 3) {
                return C0853Ie2.i(c0853Ie2, c4045f00, "", false);
            }
            if (str2 != null) {
                str = str2;
            } else {
                if (!c1630Pr0.h) {
                    return c7965td2;
                }
                str = "admin";
            }
            C9633zr0 c9633zr0 = c0853Ie2.c;
            this.S = 1;
            c9633zr0.getClass();
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C8829wr0(c9633zr0, c4045f00.b, str, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC5614kr0 interfaceC5614kr0 = (InterfaceC5614kr0) obj;
        if (interfaceC5614kr0 instanceof C5079ir0) {
            C5079ir0 c5079ir0 = (C5079ir0) interfaceC5614kr0;
            return C0853Ie2.i(c0853Ie2, c4045f00, c5079ir0.a, c5079ir0.b);
        }
        if (AbstractC2894ag3.b(interfaceC5614kr0, C5346jr0.a)) {
            return str2 == null ? c7965td2 : C9037xd2.a;
        }
        if (interfaceC5614kr0 instanceof C4812hr0) {
            return new C7162qd2(((C4812hr0) interfaceC5614kr0).a);
        }
        if (AbstractC2894ag3.b(interfaceC5614kr0, C4544gr0.a)) {
            return C8769wd2.a;
        }
        throw new C6288nN();
    }
}
