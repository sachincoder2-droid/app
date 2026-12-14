package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: renamed from: Vn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2239Vn1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2239Vn1(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = context;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        WU wu = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                interfaceC6123mk1.setValue(Boolean.TRUE);
                this.S.setValue(Boolean.FALSE);
                AbstractC5030if3.f(wu, null, 0, new C2135Un1(null, this.U, this.V, this.W, this.T), 3);
                break;
            default:
                ArrayList arrayList = AbstractC6827pN2.a;
                interfaceC6123mk1.setValue(Boolean.TRUE);
                InterfaceC6123mk1 interfaceC6123mk2 = this.W;
                AbstractC5030if3.f(wu, null, 0, new SM2(null, this.S, this.U, this.V, this.R, interfaceC6123mk2, this.T), 3);
                break;
        }
        return ug2;
    }
}
