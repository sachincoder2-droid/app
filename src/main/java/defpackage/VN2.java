package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class VN2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ CG2 P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ C2628Zg2 U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VN2(CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11) {
        super(1);
        this.P = cg2;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = c2628Zg2;
        this.V = c2628Zg3;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str = (String) obj;
        Bf3.k(this.Q, false);
        this.R.setValue(null);
        InterfaceC6123mk1 interfaceC6123mk1 = this.S;
        interfaceC6123mk1.setValue(str);
        InterfaceC6123mk1 interfaceC6123mk2 = this.T;
        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            if (C9238yN2.y()) {
                C9238yN2.k0(true);
                interfaceC6123mk1.setValue(this.P.a(new Object[]{str}, R.string.settings_voice_guardian_now_on));
            }
        }
        interfaceC6123mk2.setValue(Boolean.FALSE);
        Bf3.m(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0);
        return UG2.a;
    }
}
