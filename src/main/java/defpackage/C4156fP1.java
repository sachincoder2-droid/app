package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: fP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4156fP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ WU Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ Context c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4156fP1(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, WU wu, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, Context context2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = wu;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
        this.c0 = context2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4156fP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4156fP1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5124j2 c5124j2L = C5124j2.f.l(this.T);
            String str = (String) this.U.getValue();
            String str2 = (String) this.V.getValue();
            String str3 = (String) this.W.getValue();
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2984b2(c5124j2L, null, str, str2, str3), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        EnumC3086bP1 enumC3086bP1 = (EnumC3086bP1) obj;
        Kf3.f(this.X, false);
        if (enumC3086bP1 == EnumC3086bP1.O) {
            Kf3.h(this.Y, this.Z, this.a0, this.T, this.b0, "account_code");
        } else {
            this.a0.setValue(Kf3.g(this.c0, enumC3086bP1));
        }
        return UG2.a;
    }
}
