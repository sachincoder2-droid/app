package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: oG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6529oG0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC8132uF0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6529oG0(Context context, EnumC8132uF0 enumC8132uF0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = enumC8132uF0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6529oG0 c6529oG0 = (C6529oG0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6529oG0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6529oG0 c6529oG0 = new C6529oG0(this.T, this.U, interfaceC4174fU);
        c6529oG0.S = obj;
        return c6529oG0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.T;
        EnumC8132uF0 enumC8132uF0 = this.U;
        try {
            String strJ = Cg3.j(S72.g.d(context).q());
            C3639dU c3639dU = AbstractC7065qG0.a;
            AbstractC7065qG0.f = strJ.equals(AbstractC7065qG0.g) ? 1 + AbstractC7065qG0.f : 1;
            AbstractC7065qG0.g = strJ;
            AbstractC7065qG0.e = new C8400vF0(enumC8132uF0, strJ, System.currentTimeMillis());
            C3639dU c3639dU2 = AbstractC1698Qi0.a;
            AbstractC1698Qi0.b(context, "KEYGATE key refused at session start reason=" + enumC8132uF0.O + " times=" + AbstractC7065qG0.f);
            AbstractC7065qG0.b("rejected_at_start");
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
