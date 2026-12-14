package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;

/* JADX INFO: renamed from: Wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2341Wn extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ C8322uy1 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ S72 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2341Wn(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, S72 s72, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.T = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = s72;
        this.Q = c8322uy1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        UG2 ug2 = UG2.a;
        WU wu = this.R;
        boolean z = false;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    for (C5911ly1 c5911ly1 : AbstractC6820pM.i(new C5911ly1(U42.ALERT, AbstractC5952m63.i(R.string.settings_voice_awareness_alert, c7639sQ)), new C5911ly1(U42.BALANCED, AbstractC5952m63.i(R.string.settings_voice_awareness_balanced, c7639sQ)), new C5911ly1(U42.RESERVED, AbstractC5952m63.i(R.string.settings_voice_awareness_reserved, c7639sQ)))) {
                        U42 u42 = (U42) c5911ly1.O;
                        String str = (String) c5911ly1.P;
                        InterfaceC6123mk1 interfaceC6123mk1 = this.T;
                        boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), u42.name());
                        WU wu2 = wu;
                        C2133Un c2133Un = new C2133Un(u42, (C3639dU) wu, interfaceC6123mk1, this.S, this.Q, this.U, this.V, this.W, this.X, this.Y);
                        JN jnM = ZF2.m(-519575967, c7639sQ, new C2237Vn(str, 0));
                        float f = AbstractC8231ud0.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long jB = C8427vM.b(0.25f, C4506gi.c().k);
                        c4506gi.a();
                        IH.d(zB, c2133Un, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, jB, C4506gi.c().p, c7639sQ, 3455), null, null, null, c7639sQ, 384, 0, 3832);
                        wu = wu2;
                    }
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Iterator it = AbstractC6820pM.i(0, 10, 20, 30).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        C8322uy1 c8322uy1 = this.Q;
                        boolean z2 = c8322uy1.h() == iIntValue ? true : z;
                        C2549Yn c2549Yn = new C2549Yn(iIntValue, (C3639dU) wu, this.T, this.U, this.V, this.W, this.X, this.Y, c8322uy1, this.S);
                        JN jnM2 = ZF2.m(-769231147, c7639sQ2, new C7524s(iIntValue, 10));
                        float f2 = AbstractC8231ud0.a;
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        long jB2 = C8427vM.b(0.25f, C4506gi.c().k);
                        c4506gi2.a();
                        IH.d(z2, c2549Yn, jnM2, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, jB2, C4506gi.c().p, c7639sQ2, 3455), null, null, null, c7639sQ2, 384, 0, 3832);
                        z = false;
                    }
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2341Wn(C8322uy1 c8322uy1, C3639dU c3639dU, S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.Q = c8322uy1;
        this.R = c3639dU;
        this.S = s72;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }
}
