package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class W91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W91(Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, S72 s72, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12) {
        super(0);
        this.Q = context;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = s72;
        this.c0 = interfaceC6123mk10;
        this.d0 = interfaceC6123mk11;
        this.e0 = interfaceC6123mk12;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        EnumC8344v3 enumC8344v3;
        switch (this.P) {
            case 0:
                return C3937eb1.b((EnumC4104fC1) this.Z, (C4205fb1) this.a0, (C3937eb1) this.b0, (String) this.R, (QH0) this.c0, (String) this.S, (String) this.T, (String) this.U, (String) this.V, (String) this.W, (String) this.X, (String) this.Y, (InterfaceC0035Ai0) this.d0, (EU) ((InterfaceC0035Ai0) this.e0), (String) this.Q, true, false, true);
            default:
                ((InterfaceC6123mk1) this.S).setValue(EnumC8612w3.P);
                boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.T).getValue()).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.U;
                Xf3 xf3A = Yf3.a(FC0.Q, new BC0(zBooleanValue, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), ((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue(), ((Boolean) ((InterfaceC6123mk1) this.W).getValue()).booleanValue(), ((Boolean) ((InterfaceC6123mk1) this.X).getValue()).booleanValue(), ((Number) ((InterfaceC6123mk1) this.Y).getValue()).intValue(), Zf3.d((Context) this.Q)));
                if (xf3A instanceof C9460zC0) {
                    Fh3.d((InterfaceC6123mk1) this.Z, true);
                    Fh3.c((InterfaceC6123mk1) this.a0, true);
                    AbstractC5030if3.f((WU) this.R, null, 0, new C7270r22((S72) this.b0, null), 3);
                } else if (xf3A instanceof AC0) {
                    CC0 cc0 = ((AC0) xf3A).a;
                    int iOrdinal = cc0.ordinal();
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.d0;
                    if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                        if (((Boolean) ((InterfaceC6123mk1) this.c0).getValue()).booleanValue()) {
                            enumC8344v3 = !((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? EnumC8344v3.P : EnumC8344v3.Q;
                        } else {
                            enumC8344v3 = EnumC8344v3.O;
                        }
                        interfaceC6123mk2.setValue(enumC8344v3);
                    } else {
                        ((InterfaceC6123mk1) this.e0).setValue(cc0);
                        interfaceC6123mk2.setValue(EnumC8344v3.S);
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W91(String str, EnumC4104fC1 enumC4104fC1, C4205fb1 c4205fb1, C3937eb1 c3937eb1, String str2, QH0 qh0, String str3, String str4, String str5, String str6, String str7, String str8, String str9, InterfaceC0035Ai0 interfaceC0035Ai0, EU eu) {
        super(0);
        this.Q = str;
        this.Z = enumC4104fC1;
        this.a0 = c4205fb1;
        this.b0 = c3937eb1;
        this.R = str2;
        this.c0 = qh0;
        this.S = str3;
        this.T = str4;
        this.U = str5;
        this.V = str6;
        this.W = str7;
        this.X = str8;
        this.Y = str9;
        this.d0 = interfaceC0035Ai0;
        this.e0 = eu;
    }
}
