package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9054xh extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ C8322uy1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9054xh(Context context, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
        this.S = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Boolean bool = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                interfaceC6123mk1.setValue(bool);
                C7191qj1.n(this.Q, true, new C8786wh(0, interfaceC6123mk1, this.S), 2);
                break;
            default:
                Boolean bool2 = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                interfaceC6123mk2.setValue(bool2);
                C7191qj1.n(this.Q, true, new C8786wh(1, interfaceC6123mk2, this.S), 2);
                break;
        }
        return UG2.a;
    }
}
