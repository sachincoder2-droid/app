package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: n22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6199n22 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6199n22(S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
        this.c0 = interfaceC6123mk8;
        this.d0 = interfaceC6123mk9;
        this.e0 = interfaceC6123mk10;
        this.f0 = interfaceC6123mk11;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6199n22) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6199n22(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XR xr;
        boolean z;
        XU xu = XU.O;
        int i = this.S;
        UR ur = null;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            xr = (XR) obj;
            if (xr != null && !xr.b) {
                ur = xr.a;
            }
            if (ur != null) {
                z = true;
            } else {
                z = false;
            }
            this.d0.setValue(Boolean.valueOf(z));
            this.e0.setValue(Boolean.valueOf(xr == null && xr.b));
            this.f0.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        obj = AbstractC7301r83.d(this.T.f, this);
        if (obj == xu) {
            return xu;
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        Fh3.d(this.V, c4205fb1.o);
        this.W.setValue(Boolean.valueOf(AbstractC2894ag3.b(c4205fb1.j, "female")));
        S72.g.getClass();
        long j = c4205fb1.r;
        this.X.setValue(Boolean.valueOf((c4205fb1.q || c4205fb1.p > 0) && j > 0));
        Fh3.c(this.Y, c4205fb1.u);
        this.Z.setValue(Boolean.valueOf(j > 0));
        this.a0.setValue(Boolean.valueOf(c4205fb1.s));
        this.b0.setValue(Integer.valueOf(c4205fb1.t));
        C7324rE0 c7324rE0 = WM0.w;
        Context context = this.U;
        this.c0.setValue(Boolean.valueOf(c7324rE0.v(context).s()));
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C5931m22 c5931m22 = new C5931m22(context, null);
        this.S = 2;
        obj = AbstractC5030if3.h(executorC8203uX, c5931m22, this);
        if (obj == xu) {
            return xu;
        }
        xr = (XR) obj;
        if (xr != null) {
            ur = xr.a;
        }
        if (ur != null) {
            z = true;
        } else {
            z = false;
        }
        this.d0.setValue(Boolean.valueOf(z));
        this.e0.setValue(Boolean.valueOf(xr == null && xr.b));
        this.f0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
