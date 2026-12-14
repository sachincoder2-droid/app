package defpackage;

/* JADX INFO: renamed from: uX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8205uX1 extends AbstractC4710hU implements InterfaceC9576ze0 {
    public final InterfaceC9576ze0 R;
    public final PU S;
    public final int T;
    public PU U;
    public InterfaceC4174fU V;

    public C8205uX1(InterfaceC9576ze0 interfaceC9576ze0, PU pu) {
        super(C5484kN.Q, O50.O);
        this.R = interfaceC9576ze0;
        this.S = pu;
        this.T = ((Number) pu.C(0, C7884tK0.g0)).intValue();
    }

    @Override // defpackage.AbstractC5337jp, defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.V;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.AbstractC4710hU, defpackage.InterfaceC4174fU
    public final PU h() {
        PU pu = this.U;
        return pu == null ? O50.O : pu;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        try {
            Object objX = x(interfaceC4174fU, obj);
            return objX == XU.O ? objX : UG2.a;
        } catch (Throwable th) {
            this.U = new J10(interfaceC4174fU.h(), th);
            throw th;
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final StackTraceElement s() {
        return null;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Throwable thA = OU1.a(obj);
        if (thA != null) {
            this.U = new J10(h(), thA);
        }
        InterfaceC4174fU interfaceC4174fU = this.V;
        if (interfaceC4174fU != null) {
            interfaceC4174fU.l(obj);
        }
        return XU.O;
    }

    public final Object x(InterfaceC4174fU interfaceC4174fU, Object obj) {
        PU puH = interfaceC4174fU.h();
        AbstractC7981tg3.g(puH);
        PU pu = this.U;
        if (pu != puH) {
            if (pu instanceof J10) {
                throw new IllegalStateException(AbstractC6136mn2.g("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((J10) pu).O + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) puH.C(0, new C9009xX1(this, 0))).intValue() != this.T) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.S + ",\n\t\tbut emission happened in " + puH + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.U = puH;
        }
        this.V = interfaceC4174fU;
        Object objI = AbstractC8741wX1.a.i(this.R, obj, this);
        if (!AbstractC2894ag3.b(objI, XU.O)) {
            this.V = null;
        }
        return objI;
    }
}
