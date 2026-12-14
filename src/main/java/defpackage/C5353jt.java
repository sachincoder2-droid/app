package defpackage;

/* JADX INFO: renamed from: jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5353jt extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4410gM S;
    public final /* synthetic */ C1668Qa2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5353jt(C4410gM c4410gM, C1668Qa2 c1668Qa2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4410gM;
        this.T = c1668Qa2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5353jt) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5353jt(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        for (Object obj2 : this.S.k()) {
            if (AbstractC2894ag3.b(((C3064bK) obj2).a, this.T.a)) {
                return obj2;
            }
        }
        return null;
    }
}
