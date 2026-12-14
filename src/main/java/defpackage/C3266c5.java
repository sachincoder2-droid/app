package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3266c5 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3266c5(C3724dn c3724dn, GB2 gb2, G3 g3, boolean z, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.X = c3724dn;
        this.Y = gb2;
        this.Z = g3;
        this.T = z;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.U = context;
        this.W = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C3724dn c3724dn = (C3724dn) this.X;
                GB2 gb2Q = L83.q(c3724dn, false, (GB2) this.Y);
                if (gb2Q != null) {
                    this.R.setValue(new C5911ly1(c3724dn.c, gb2Q));
                } else {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.Z;
                    String str = c3724dn.a;
                    interfaceC0139Bi0.k(str);
                    if (!this.T) {
                        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                        if (((String) interfaceC6123mk1.getValue()) == null) {
                            interfaceC6123mk1.setValue(str);
                            this.V.setValue(null);
                            AbstractC5030if3.f(this.Q, null, 0, new C2999b5((C3724dn) this.X, null, this.V, this.S, this.W, this.U), 3);
                        }
                    }
                }
                break;
            default:
                Ve3.e(this.Q, this.R, this.S, this.T, (InterfaceC0035Ai0) this.X, this.U, this.Y, this.V, this.W, (InterfaceC6123mk1) this.Z);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3266c5(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, boolean z, KF0 kf0, Context context, Object obj, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = z;
        this.X = kf0;
        this.U = context;
        this.Y = obj;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
    }
}
