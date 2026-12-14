package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1094Kn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ C8322uy1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ C8322uy1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1094Kn(S72 s72, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = c8322uy1;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
        this.b0 = interfaceC6123mk6;
        this.c0 = interfaceC6123mk7;
        this.d0 = c8322uy2;
        this.e0 = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1094Kn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1094Kn(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = AbstractC7301r83.d(this.T.f, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.V.setValue(Boolean.valueOf(c4205fb1.h0));
        this.W.setValue(c4205fb1.i0);
        this.X.i(c4205fb1.j0);
        this.Y.setValue(Boolean.valueOf(c4205fb1.k0));
        this.Z.setValue(Boolean.valueOf(c4205fb1.l0));
        this.a0.setValue(Boolean.valueOf(c4205fb1.m0));
        this.b0.setValue(Boolean.valueOf(c4205fb1.n0));
        this.c0.setValue(Boolean.valueOf(c4205fb1.o0));
        this.d0.i(C7398rW2.V.n(this.U).h().size());
        this.e0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
