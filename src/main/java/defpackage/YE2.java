package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class YE2 {
    public final C0674Gm a;
    public final String b;
    public final B60 c;
    public final FE2 d;
    public final ZE2 e;

    public YE2(C0674Gm c0674Gm, String str, B60 b60, FE2 fe2, ZE2 ze2) {
        this.a = c0674Gm;
        this.b = str;
        this.c = b60;
        this.d = fe2;
        this.e = ze2;
    }

    public final void a(C0982Jl c0982Jl) {
        C2485Xx c2485Xx = new C2485Xx();
        C0674Gm c0674Gm = this.a;
        if (c0674Gm == null) {
            throw new NullPointerException("Null transportContext");
        }
        String str = this.b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        FE2 fe2 = this.d;
        if (fe2 == null) {
            throw new NullPointerException("Null transformer");
        }
        B60 b60 = this.c;
        if (b60 == null) {
            throw new NullPointerException("Null encoding");
        }
        ZE2 ze2 = this.e;
        ze2.getClass();
        C7398rW2 c7398rW2A = C0674Gm.a();
        c7398rW2A.R(c0674Gm.a);
        EnumC3337cL1 enumC3337cL1 = c0982Jl.b;
        if (enumC3337cL1 == null) {
            throw new NullPointerException("Null priority");
        }
        c7398rW2A.R = enumC3337cL1;
        c7398rW2A.Q = c0674Gm.b;
        C0674Gm c0674GmE = c7398rW2A.e();
        C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.f = new HashMap();
        c4561gv1.d = Long.valueOf(ze2.a.a());
        c4561gv1.e = Long.valueOf(ze2.b.a());
        c4561gv1.a = str;
        c4561gv1.c = new C2737a60(b60, (byte[]) fe2.apply(c0982Jl.a));
        c4561gv1.b = null;
        C1086Kl c1086KlF = c4561gv1.f();
        BX bx = (BX) ze2.c;
        bx.getClass();
        bx.b.execute(new RunnableC8852wx(bx, c0674GmE, c2485Xx, c1086KlF, 4));
    }
}
