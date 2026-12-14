package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: pj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6922pj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6922pj0(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6922pj0 c6922pj0 = (C6922pj0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6922pj0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6922pj0 c6922pj0 = new C6922pj0(interfaceC4174fU, this.T, this.U);
        c6922pj0.S = obj;
        return c6922pj0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            this.T.getSharedPreferences("games_sound", 0).edit().putBoolean("games_sound_on", this.U).apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
