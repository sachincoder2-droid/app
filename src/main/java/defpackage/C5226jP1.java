package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5226jP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ Context b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226jP1(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, WU wu, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, Context context2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = wu;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = interfaceC6123mk6;
        this.b0 = context2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5226jP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5226jP1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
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
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2716a2(c5124j2L, str, str2, null), this);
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
        Kf3.f(this.W, false);
        if (enumC3086bP1 == EnumC3086bP1.O) {
            Kf3.h(this.X, this.Y, this.Z, this.T, this.a0, "account");
        } else {
            this.Z.setValue(Kf3.g(this.b0, enumC3086bP1));
        }
        return UG2.a;
    }
}
