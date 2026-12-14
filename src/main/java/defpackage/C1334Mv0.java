package defpackage;

/* JADX INFO: renamed from: Mv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1334Mv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1750Qv0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334Mv0(C1750Qv0 c1750Qv0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1750Qv0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1334Mv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1334Mv0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C1750Qv0 c1750Qv0 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            long j = c1750Qv0.g;
            this.S = 1;
            if (R03.b(j, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        c1750Qv0.o();
        return UG2.a;
    }
}
