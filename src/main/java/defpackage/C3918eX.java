package defpackage;

/* JADX INFO: renamed from: eX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3918eX extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C4186fX T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3918eX(C4186fX c4186fX, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c4186fX;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3918eX) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3918eX(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return UG2.a;
        }
        Gg3.i(obj);
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        C5230jQ1 c5230jQ3 = new C5230jQ1();
        C4186fX c4186fX = this.T;
        C3398ca2 c3398ca2 = c4186fX.b0.a;
        GD gd = new GD(c5230jQ1, c5230jQ2, c5230jQ3, c4186fX, 2);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, gd, this);
        return xu;
    }
}
