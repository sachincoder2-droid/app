package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: tj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7993tj0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7993tj0(int i, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        Context context = this.Q;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.R;
        switch (this.P) {
            case 0:
                C7190qj0 c7190qj0 = C7190qj0.a;
                C7190qj0.d(context, !AbstractC4738ha3.c(interfaceC2232Vl2));
                break;
            default:
                C7190qj0 c7190qj1 = C7190qj0.a;
                C7190qj0.d(context, !AbstractC4738ha3.c(interfaceC2232Vl2));
                break;
        }
        return ug2;
    }
}
