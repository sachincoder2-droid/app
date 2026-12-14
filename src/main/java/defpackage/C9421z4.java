package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9421z4 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ C3724dn P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ GB2 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC2232Vl2 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9421z4(C3724dn c3724dn, boolean z, GB2 gb2, G3 g3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, Context context, InterfaceC6123mk1 interfaceC6123mk6) {
        super(0);
        this.P = c3724dn;
        this.Q = z;
        this.R = gb2;
        this.S = g3;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = wu;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = context;
        this.a0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C3724dn c3724dn = this.P;
        GB2 gb2Q = L83.q(c3724dn, this.Q, this.R);
        if (gb2Q != null) {
            this.T.setValue(new C5911ly1(c3724dn.c, gb2Q));
        } else {
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.S;
            String str = c3724dn.a;
            interfaceC0139Bi0.k(str);
            if (!AbstractC2894ag3.b(((Map) this.U.getValue()).get(str), Boolean.TRUE)) {
                C3724dn c3724dn2 = this.P;
                L83.m(this.V, this.W, (InterfaceC6123mk1) this.X, this.Y, this.Z, this.a0, c3724dn2);
            }
        }
        return UG2.a;
    }
}
