package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3529d4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ S72 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;
    public final /* synthetic */ InterfaceC6123mk1 j0;
    public final /* synthetic */ InterfaceC6123mk1 k0;
    public final /* synthetic */ InterfaceC6123mk1 l0;
    public final /* synthetic */ InterfaceC6123mk1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3529d4(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk4, S72 s72, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC6123mk1 interfaceC6123mk13, InterfaceC6123mk1 interfaceC6123mk14, InterfaceC6123mk1 interfaceC6123mk15, InterfaceC6123mk1 interfaceC6123mk16, InterfaceC6123mk1 interfaceC6123mk17, InterfaceC6123mk1 interfaceC6123mk18, InterfaceC6123mk1 interfaceC6123mk19, InterfaceC6123mk1 interfaceC6123mk20) {
        super(3);
        this.P = z;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = context;
        this.U = c3639dU;
        this.V = interfaceC6123mk4;
        this.W = s72;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
        this.Z = interfaceC6123mk7;
        this.a0 = interfaceC6123mk8;
        this.b0 = interfaceC6123mk9;
        this.c0 = interfaceC6123mk10;
        this.d0 = interfaceC6123mk11;
        this.e0 = interfaceC6123mk12;
        this.f0 = interfaceC6123mk13;
        this.g0 = interfaceC6123mk14;
        this.h0 = interfaceC6123mk15;
        this.i0 = interfaceC6123mk16;
        this.j0 = interfaceC6123mk17;
        this.k0 = interfaceC6123mk18;
        this.l0 = interfaceC6123mk19;
        this.m0 = interfaceC6123mk20;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (((Boolean) this.Q.getValue()).booleanValue()) {
            boolean zC = AbstractC5813lb3.c(EnumC3872eL1.Q, c7639sQ);
            GB2 gb2G = AbstractC5813lb3.g(c7639sQ);
            if (zC) {
                z = false;
            } else {
                C2129Um c2129Um = C2129Um.a;
                if (!C2129Um.b(null, (List) this.R.getValue()).isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean z2 = zC || z;
            boolean z3 = z2 && !((Boolean) this.S.getValue()).booleanValue();
            C6986pz0 c6986pz0C = AbstractC3409cc3.c();
            String strI = AbstractC5952m63.i(R.string.settings_core_adv_look_title, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_core_adv_look_sub, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = this.l0;
            WU wu = this.U;
            AbstractC2904ai3.j(c6986pz0C, strI, null, strI2, 0L, null, false, "appearance.look", ZF2.m(-1429142121, c7639sQ, new C2726a4(z3, z2, zC, z, this.T, this.P, (C3639dU) wu, this.S, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, interfaceC6123mk1)), c7639sQ, 113246208, 116);
            AbstractC2904ai3.j(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_adv_wallpaper_title, c7639sQ), null, this.P ? PU1.c(c7639sQ, -244486902, R.string.settings_core_adv_wallpaper_sub_lowram, c7639sQ, false) : PU1.c(c7639sQ, -244483805, R.string.settings_core_adv_wallpaper_sub, c7639sQ, false), 0L, null, false, "appearance.wallpaper", ZF2.m(895580878, c7639sQ, new C3261c4(this.T, this.m0, (C3639dU) wu, this.W, this.R)), c7639sQ, 113246208, 116);
            c7639sQ.b0(-244401386);
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                String strI3 = AbstractC5952m63.i(R.string.settings_core_adv_upsell_3d_title, c7639sQ);
                GB2 gb2 = GB2.P;
                c7639sQ.b0(-244393567);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new r(interfaceC6123mk2, 4);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                Ye3.b(strI3, gb2, gb2G, (InterfaceC0035Ai0) objQ, c7639sQ, 3120);
            }
            c7639sQ.r(false);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 24));
        }
        return UG2.a;
    }
}
