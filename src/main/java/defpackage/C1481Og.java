package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1481Og extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC2142Up0 a0;
    public final /* synthetic */ WU b0;
    public final /* synthetic */ InterfaceC0139Bi0 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ Context e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1481Og(boolean z, InterfaceC6123mk1 interfaceC6123mk1, Context context, String str, String str2, String str3, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC2142Up0 interfaceC2142Up0, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk3, Context context2, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = interfaceC6123mk1;
        this.V = context;
        this.W = str;
        this.X = str2;
        this.Y = str3;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC2142Up0;
        this.b0 = c3639dU;
        this.c0 = interfaceC0139Bi0;
        this.d0 = interfaceC6123mk3;
        this.e0 = context2;
        this.f0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1481Og) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.d0;
        return new C1481Og(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (C3639dU) this.b0, this.c0, interfaceC6123mk1, this.e0, this.f0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T && ((Boolean) this.U.getValue()).booleanValue()) {
                this.S = 1;
                if (R03.b(400L, this) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C3639dU c3639dU = (C3639dU) this.b0;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        interfaceC6123mk1.setValue(null);
        Context context = this.V;
        AbstractC3553d83.a(context, this.W, this.X, this.Y, new C2209Vg(context, this.a0, c3639dU, this.c0, this.d0, this.e0, this.f0, interfaceC6123mk1));
        return UG2.a;
    }
}
