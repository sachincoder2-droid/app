package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: jE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5180jE extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5180jE(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(Boolean.FALSE);
                this.T.setValue(null);
                AbstractC5030if3.f(this.Q, AbstractC5651l00.b, 0, new C4914iE(this.S, null), 2);
                break;
            default:
                Boolean bool = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                interfaceC6123mk1.setValue(bool);
                AbstractC5030if3.f(this.Q, null, 0, new C5362jv0(null, interfaceC6123mk1, this.T, this.S), 3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5180jE(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = context;
        this.T = interfaceC6123mk2;
    }
}
