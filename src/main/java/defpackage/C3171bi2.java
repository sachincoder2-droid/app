package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: bi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3171bi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2528Yh2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3171bi2(C2528Yh2 c2528Yh2, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2528Yh2;
        this.T = context;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
        this.a0 = interfaceC6123mk7;
        this.b0 = interfaceC6123mk8;
        this.c0 = interfaceC6123mk9;
        this.d0 = interfaceC6123mk10;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3171bi2 c3171bi2 = (C3171bi2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3171bi2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3171bi2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2528Yh2 c2528Yh2 = this.S;
        String string = c2528Yh2.a.getString("handle", "");
        if (string == null) {
            string = "";
        }
        this.U.setValue(string);
        SharedPreferences sharedPreferences = c2528Yh2.a;
        String string2 = sharedPreferences.getString("caption_tone", "");
        if (string2 == null) {
            string2 = "";
        }
        this.V.setValue(string2);
        String string3 = sharedPreferences.getString("default_platform", "INSTAGRAM");
        this.W.setValue(string3 != null ? string3 : "");
        this.X.setValue(Boolean.valueOf(sharedPreferences.getBoolean("daily_on", false)));
        C2632Zh2 c2632Zh2B = c2528Yh2.b();
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        interfaceC6123mk1.setValue(c2632Zh2B);
        this.Z.setValue(((C2632Zh2) interfaceC6123mk1.getValue()).a());
        this.a0.setValue(Integer.valueOf(c2528Yh2.c().size()));
        this.b0.setValue(Boolean.valueOf(sharedPreferences.getBoolean("daily_auto", false)));
        this.c0.setValue(Boolean.valueOf(C4309fz1.a.h(this.T)));
        this.d0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
