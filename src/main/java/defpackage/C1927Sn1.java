package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Sn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1927Sn1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ S72 V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1927Sn1(String str, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, S72 s72, Context context, int i) {
        super(0);
        this.P = i;
        this.Q = str;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = s72;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                if (!AbstractC2894ag3.b(this.Q, "swift")) {
                    C3639dU c3639dU = (C3639dU) this.R;
                    Boolean bool = Boolean.FALSE;
                    this.S.setValue(bool);
                    this.T.setValue(bool);
                    this.U.setValue("");
                    AbstractC5030if3.f(c3639dU, null, 0, new C2551Yn1(this.V, "", this.W, null), 3);
                }
                break;
            default:
                if (!AbstractC2894ag3.b(this.Q, "gemini-3.8-live")) {
                    C3639dU c3639dU2 = (C3639dU) this.R;
                    Boolean bool2 = Boolean.FALSE;
                    this.S.setValue(bool2);
                    this.T.setValue(bool2);
                    this.U.setValue("gemini-3.8-live");
                    AbstractC5030if3.f(c3639dU2, null, 0, new C2551Yn1(this.V, "gemini-3.8-live", this.W, null), 3);
                }
                break;
        }
        return UG2.a;
    }
}
