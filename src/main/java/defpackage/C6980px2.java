package defpackage;

/* JADX INFO: renamed from: px2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6980px2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6980px2(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6980px2) r((InterfaceC4174fU) obj2, Long.valueOf(((Number) obj).longValue()))).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6980px2(this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            }
            C6172mw2 c6172mw2 = AbstractC8051tx2.a;
            interfaceC6123mk1.setValue((C5911ly1) obj);
            return UG2.a;
        }
        Gg3.i(obj);
        C2248Vp2 c2248Vp2 = C2248Vp2.n0;
        this.T = 1;
        if (X53.a(this.P).k0(c2248Vp2, this) == xu) {
            return xu;
        }
        AX ax = AbstractC5651l00.a;
        C6712ox2 c6712ox2 = new C6712ox2(2, null);
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        this.S = interfaceC6123mk2;
        this.T = 2;
        obj = AbstractC5030if3.h(ax, c6712ox2, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk2;
        C6172mw2 c6172mw3 = AbstractC8051tx2.a;
        interfaceC6123mk1.setValue((C5911ly1) obj);
        return UG2.a;
    }
}
