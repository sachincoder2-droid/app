package defpackage;

/* JADX INFO: renamed from: eu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4021eu1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4289fu1 S;
    public final /* synthetic */ EnumC8831wr2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4021eu1(C4289fu1 c4289fu1, EnumC8831wr2 enumC8831wr2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4289fu1;
        this.T = enumC8831wr2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4021eu1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4021eu1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(AbstractC3974ei3.c(this.S.a, this.T));
    }
}
