package defpackage;

/* JADX INFO: renamed from: xW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9003xW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PW U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9003xW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9003xW) r((InterfaceC4174fU) obj2, (AL1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9003xW c9003xW = new C9003xW(this.U, interfaceC4174fU);
        c9003xW.T = obj;
        return c9003xW;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            AL1 al1 = (AL1) this.T;
            PW pw = this.U;
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f(al1, null, 2, new C8735wW(pw, null), 1);
            C0955Je0 c0955Je0 = new C0955Je0(new C1163Le0(new C7931tW(c2020Tk2F, null), pw.S), new C8199uW(c2020Tk2F, null, 0));
            C8488vb c8488vb = new C8488vb(al1, 1);
            this.S = 1;
            if (c0955Je0.b(c8488vb, this) == xu) {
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
