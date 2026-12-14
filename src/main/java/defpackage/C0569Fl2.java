package defpackage;

/* JADX INFO: renamed from: Fl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0569Fl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC0035Ai0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0569Fl2(int i, C0465El2 c0465El2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = i;
        this.V = c0465El2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0569Fl2) r((InterfaceC4174fU) obj2, (C3447ck2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0569Fl2 c0569Fl2 = new C0569Fl2(this.U, (C0465El2) this.V, interfaceC4174fU);
        c0569Fl2.T = obj;
        return c0569Fl2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3447ck2 c3447ck2 = (C3447ck2) this.T;
            C0673Gl2 c0673Gl2 = C0673Gl2.a;
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C9343yl2(c3447ck2, this.U, this.V, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
