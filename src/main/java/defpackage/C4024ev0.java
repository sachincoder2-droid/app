package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: ev0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4024ev0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7773sv0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4024ev0(C7773sv0 c7773sv0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk3, boolean z, KF0 kf0, Context context, Object obj, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7773sv0;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = c3639dU;
        this.W = interfaceC6123mk3;
        this.X = z;
        this.Y = kf0;
        this.Z = context;
        this.a0 = obj;
        this.b0 = interfaceC6123mk4;
        this.c0 = interfaceC6123mk5;
        this.d0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4024ev0 c4024ev0 = (C4024ev0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4024ev0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4024ev0(this.S, this.T, this.U, (C3639dU) this.V, this.W, this.X, (KF0) this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S.a == EnumC8041tv0.V) {
            InterfaceC6123mk1 interfaceC6123mk1 = this.T;
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue() && !Ve3.c(this.U)) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
                Ve3.e(this.V, this.U, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0);
            }
        }
        return UG2.a;
    }
}
