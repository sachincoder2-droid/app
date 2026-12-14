package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2297Wc extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public C9570zd S;
    public C4696hQ1 T;
    public int U;
    public final /* synthetic */ C2505Yc V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC8230ud X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ InterfaceC0139Bi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297Wc(C2505Yc c2505Yc, Object obj, C1856Rv2 c1856Rv2, long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.V = c2505Yc;
        this.W = obj;
        this.X = c1856Rv2;
        this.Y = j;
        this.Z = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C1856Rv2 c1856Rv2 = (C1856Rv2) this.X;
        return new C2297Wc(this.V, this.W, c1856Rv2, this.Y, this.Z, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4696hQ1 c4696hQ1;
        C9570zd c9570zd;
        XU xu = XU.O;
        int i = this.U;
        int i2 = 1;
        C2505Yc c2505Yc = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                c2505Yc.c.Q = (AbstractC0430Ed) c2505Yc.a.a.k(this.W);
                c2505Yc.e.setValue(this.X.e());
                c2505Yc.d.setValue(Boolean.TRUE);
                C9570zd c9570zd2 = c2505Yc.c;
                C9570zd c9570zd3 = new C9570zd(c9570zd2.O, c9570zd2.P.getValue(), Ma3.l(c9570zd2.Q), c9570zd2.R, Long.MIN_VALUE, c9570zd2.T);
                C4696hQ1 c4696hQ2 = new C4696hQ1();
                InterfaceC8230ud interfaceC8230ud = this.X;
                long j = this.Y;
                C5670l4 c5670l4 = new C5670l4(c2505Yc, c9570zd3, this.Z, c4696hQ2, 1);
                this.S = c9570zd3;
                this.T = c4696hQ2;
                this.U = 1;
                if (AbstractC3013b73.b(c9570zd3, interfaceC8230ud, j, c5670l4, this) == xu) {
                    return xu;
                }
                c4696hQ1 = c4696hQ2;
                c9570zd = c9570zd3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4696hQ1 = this.T;
                c9570zd = this.S;
                Gg3.i(obj);
            }
            if (!c4696hQ1.O) {
                i2 = 2;
            }
            C2505Yc.b(c2505Yc);
            return new C8766wd(i2, c9570zd);
        } catch (CancellationException e) {
            C2505Yc.b(c2505Yc);
            throw e;
        }
    }
}
