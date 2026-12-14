package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: e92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3824e92 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C6956pr2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ EnumC6721p T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3824e92(C6956pr2 c6956pr2, boolean z, boolean z2, boolean z3, EnumC6721p enumC6721p, int i, InterfaceC6123mk1 interfaceC6123mk1, boolean z4, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = c6956pr2;
        this.Q = z;
        this.R = z2;
        this.S = z3;
        this.T = enumC6721p;
        this.U = i;
        this.V = interfaceC6123mk1;
        this.W = z4;
        this.X = context;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strG;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC5312ji3.m(this.P, false, c7639sQ, 0, 2);
            String strI = AbstractC5952m63.i(R.string.shell_setup_access_subtitle, c7639sQ);
            ZA2 za2 = AbstractC7766st1.u;
            long j = AbstractC7766st1.i;
            DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 384, 1572864, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 12));
            C6986pz0 c6986pz0G0 = AbstractC6726p03.g0();
            String strI2 = AbstractC5952m63.i(R.string.shell_setup_battery_title, c7639sQ);
            String strI3 = AbstractC5952m63.i(R.string.shell_setup_battery_why, c7639sQ);
            Context context = this.X;
            boolean z2 = this.Q;
            AbstractC4624h83.k(c6986pz0G0, strI2, strI3, z2, z2 ? null : new C1833Rq(18, this.Y, context), ZF2.m(1663137885, c7639sQ, new C1110Kr(z2, 5)), c7639sQ, 196608);
            C6986pz0 c6986pz0B0 = AbstractC6726p03.b0();
            String strI4 = AbstractC5952m63.i(R.string.shell_setup_overlay_title, c7639sQ);
            String strI5 = AbstractC5952m63.i(R.string.shell_setup_overlay_why, c7639sQ);
            boolean z3 = this.R;
            AbstractC4624h83.k(c6986pz0B0, strI4, strI5, z3, z3 ? null : new C3557d92(context, 1), ZF2.m(1584382932, c7639sQ, new C1110Kr(z3, 6)), c7639sQ, 196608);
            C6986pz0 c6986pz0J0 = AbstractC6726p03.j0();
            String strI6 = AbstractC5952m63.i(R.string.shell_setup_notif_title, c7639sQ);
            String strI7 = AbstractC5952m63.i(R.string.shell_setup_notif_why, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
            boolean z4 = this.S;
            AbstractC4624h83.k(c6986pz0J0, strI6, strI7, z4, z4 ? null : new C1833Rq(19, interfaceC6123mk1, context), ZF2.m(1756797013, c7639sQ, new C1110Kr(z4, 7)), c7639sQ, 196608);
            EnumC6721p enumC6721p = EnumC6721p.O;
            EnumC6721p enumC6721p2 = this.T;
            boolean z5 = enumC6721p2 == enumC6721p || enumC6721p2 == EnumC6721p.P;
            C6986pz0 c6986pz0D = AbstractC6726p03.d();
            String strI8 = AbstractC5952m63.i(R.string.shell_setup_a11y_title, c7639sQ);
            int iOrdinal = enumC6721p2.ordinal();
            if (iOrdinal == 1) {
                z = false;
                strG = AbstractC7896tN0.g(c7639sQ, 215079017, R.string.shell_setup_a11y_why_rebinding, c7639sQ, false);
            } else if (iOrdinal != 2) {
                z = false;
                strG = AbstractC7896tN0.g(c7639sQ, 215081695, R.string.shell_setup_a11y_why, c7639sQ, false);
            } else {
                z = false;
                strG = AbstractC7896tN0.g(c7639sQ, 215075911, R.string.shell_setup_a11y_why_stopped, c7639sQ, false);
            }
            AbstractC4624h83.k(c6986pz0D, strI8, strG, z5, z5 ? null : new TW0((Object) enumC6721p2, context, (Object) interfaceC6123mk1, 25), ZF2.m(1929211094, c7639sQ, new C1110Kr(z5, 8)), c7639sQ, 196608);
            c7639sQ.b0(215102342);
            if (this.U >= 33 && (!this.S || enumC6721p2 == EnumC6721p.R)) {
                InterfaceC6123mk1 interfaceC6123mk2 = this.V;
                boolean zBooleanValue = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
                c7639sQ.b0(215108598);
                boolean zG = c7639sQ.g(interfaceC6123mk2);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C9176y82(interfaceC6123mk2, 4);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(z);
                AbstractC4624h83.h(zBooleanValue, (InterfaceC0035Ai0) objQ, new DV0(context, 29), null, c7639sQ, 0);
            }
            c7639sQ.r(z);
            C6986pz0 c6986pz0P = AbstractC6086mc3.p();
            String strI9 = AbstractC5952m63.i(R.string.shell_setup_assistant_title, c7639sQ);
            String strI10 = AbstractC5952m63.i(R.string.shell_setup_assistant_why, c7639sQ);
            boolean z6 = this.W;
            AbstractC4624h83.k(c6986pz0P, strI9, strI10, z6, z6 ? null : new C3557d92(context, 0), ZF2.m(2101625175, c7639sQ, new C1110Kr(z6, 4)), c7639sQ, 196608);
            DA2.b(AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ, R.string.shell_setup_access_hint, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 384, 1572864, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 16));
        }
        return UG2.a;
    }
}
