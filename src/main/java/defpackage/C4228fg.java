package defpackage;

/* JADX INFO: renamed from: fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4228fg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6102mg S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4228fg(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6102mg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4228fg c4228fg = (C4228fg) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4228fg.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4228fg(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6102mg c6102mg = this.S;
        synchronized (c6102mg.c) {
            c6102mg.f();
        }
        return UG2.a;
    }
}
