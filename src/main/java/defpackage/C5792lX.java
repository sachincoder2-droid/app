package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: lX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5792lX extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4964iQ1 S;
    public C9570zd T;
    public int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ C6060mX W;
    public final /* synthetic */ T02 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5792lX(float f, C6060mX c6060mX, C7801t12 c7801t12, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = f;
        this.W = c6060mX;
        this.X = c7801t12;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5792lX) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5792lX(this.V, this.W, (C7801t12) this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        float f;
        C4964iQ1 c4964iQ1;
        C9570zd c9570zd;
        Object obj2 = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            f = this.V;
            if (Math.abs(f) > 1.0f) {
                c4964iQ1 = new C4964iQ1();
                c4964iQ1.O = f;
                C4964iQ1 c4964iQ2 = new C4964iQ1();
                C9570zd c9570zdA = Ka3.a(f, 28);
                try {
                    C6060mX c6060mX = this.W;
                    YW yw = c6060mX.a;
                    C5670l4 c5670l4 = new C5670l4(c4964iQ2, (C7801t12) this.X, c4964iQ1, c6060mX, 6);
                    this.S = c4964iQ1;
                    this.T = c9570zdA;
                    this.U = 1;
                    Object objB = AbstractC3013b73.b(c9570zdA, new XW(yw, c9570zdA.O, c9570zdA.P.getValue(), c9570zdA.Q), Long.MIN_VALUE, c5670l4, this);
                    if (objB != obj2) {
                        objB = UG2.a;
                    }
                    if (objB == obj2) {
                        return obj2;
                    }
                } catch (CancellationException unused) {
                    c9570zd = c9570zdA;
                    c4964iQ1.O = ((Number) c9570zd.O.b.k(c9570zd.Q)).floatValue();
                }
                f = c4964iQ1.O;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9570zd = this.T;
            c4964iQ1 = this.S;
            try {
                Gg3.i(obj);
            } catch (CancellationException unused2) {
                c4964iQ1.O = ((Number) c9570zd.O.b.k(c9570zd.Q)).floatValue();
            }
            f = c4964iQ1.O;
        }
        return new Float(f);
    }
}
