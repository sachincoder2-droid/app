package defpackage;

/* JADX INFO: renamed from: cz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3504cz extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5109iz T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3504cz(C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5109iz;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3504cz) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3504cz(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5109iz c5109iz = this.T;
            this.S = 1;
            obj = C5109iz.a(c5109iz, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C6014mL1 c6014mL1 = (C6014mL1) obj;
        if (c6014mL1 == null) {
            return Boolean.FALSE;
        }
        C1865Ry c1865Ry = this.T.g;
        if (c1865Ry == null) {
            c1865Ry = new C1865Ry(0);
            c1865Ry.P.g(EnumC3344cN0.S);
        }
        HK1 hk1D = this.T.i;
        if (hk1D == null) {
            hk1D = new C8849ww0(1).d();
            this.T.i = hk1D;
        }
        C9653zw0 c9653zw0C = this.T.j;
        if (c9653zw0C == null) {
            C8849ww0 c8849ww0 = new C8849ww0(0);
            c8849ww0.b.p(C0091Aw0.P, 1);
            c9653zw0C = c8849ww0.c();
            this.T.j = c9653zw0C;
        }
        C3338cL2 c3338cL2K = this.T.k;
        if (c3338cL2K == null) {
            C2485Xx c2485Xx = VO1.f0;
            C7398rW2 c7398rW2A = C2645Zl.a();
            AW2 aw2H = AW2.h(C6129mm.d);
            C1194Lm c1194Lm = (C1194Lm) c7398rW2A.P;
            if (c1194Lm == null) {
                throw new IllegalStateException("Property \"videoSpec\" has not been set");
            }
            C6956pr2 c6956pr2 = new C6956pr2(4);
            c6956pr2.P = c1194Lm.a;
            c6956pr2.Q = c1194Lm.b;
            c6956pr2.R = c1194Lm.c;
            c6956pr2.S = Integer.valueOf(c1194Lm.d);
            c6956pr2.P = aw2H;
            c7398rW2A.P = c6956pr2.d();
            c3338cL2K = C3338cL2.K(new VO1(c7398rW2A.d(), c2485Xx, c2485Xx));
            this.T.k = c3338cL2K;
        }
        hk1D.E(this.T.o);
        try {
            c6014mL1.e();
            try {
                c6014mL1.a(c1865Ry, C5109iz.b(this.T, this.U), hk1D, c9653zw0C, c3338cL2K);
            } catch (Exception unused) {
                c6014mL1.a(c1865Ry, C5109iz.b(this.T, this.U), hk1D, c3338cL2K);
            }
            C5109iz c5109iz2 = this.T;
            c5109iz2.h = c6014mL1;
            c5109iz2.g = c1865Ry;
            return Boolean.TRUE;
        } catch (Exception unused2) {
            c1865Ry.c();
            this.T.g = null;
            return Boolean.FALSE;
        }
    }
}
