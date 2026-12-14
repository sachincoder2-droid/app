package defpackage;

/* JADX INFO: renamed from: yy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9393yy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9393yy0(C5646kz0 c5646kz0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9393yy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9393yy0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5646kz0 c5646kz0 = this.S;
        C2962ax0 c2962ax0 = c5646kz0.d;
        boolean z = (c2962ax0.a.l().isEmpty() ^ true) || c2962ax0.f();
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        boolean zA = C8648wA0.a();
        C2517Yf c2517Yf = C2517Yf.a;
        boolean z2 = C2517Yf.b(c5646kz0.a) != null;
        C3348cO0 c3348cO0 = new C3348cO0();
        if (z) {
            c3348cO0.add(D40.O);
        }
        if (zA) {
            c3348cO0.add(D40.P);
        }
        if (z2) {
            c3348cO0.add(D40.Q);
        }
        return AbstractC6820pM.c(c3348cO0);
    }
}
