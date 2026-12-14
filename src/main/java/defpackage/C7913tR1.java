package defpackage;

/* JADX INFO: renamed from: tR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7913tR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U = "pc";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7913tR1(InterfaceC4174fU interfaceC4174fU, NR1 nr1, String str) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7913tR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7913tR1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        EnumC1400Nl2 enumC1400Nl2 = this.S.d(new C5633kw(this.T, this.U)).c;
        return enumC1400Nl2 == null ? EnumC1400Nl2.R : enumC1400Nl2;
    }
}
