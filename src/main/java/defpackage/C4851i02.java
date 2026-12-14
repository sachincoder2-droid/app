package defpackage;

import android.content.Context;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: i02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4851i02 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ WU d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ InterfaceC6123mk1 h0;
    public final /* synthetic */ InterfaceC6123mk1 i0;
    public final /* synthetic */ InterfaceC6123mk1 j0;
    public final /* synthetic */ InterfaceC6123mk1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4851i02(boolean z, boolean z2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk12, InterfaceC6123mk1 interfaceC6123mk13, float f, InterfaceC6123mk1 interfaceC6123mk14, InterfaceC6123mk1 interfaceC6123mk15, InterfaceC6123mk1 interfaceC6123mk16, InterfaceC6123mk1 interfaceC6123mk17) {
        super(3);
        this.P = z;
        this.Q = z2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = context;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = interfaceC6123mk7;
        this.Z = interfaceC6123mk8;
        this.a0 = interfaceC6123mk9;
        this.b0 = interfaceC6123mk10;
        this.c0 = interfaceC6123mk11;
        this.d0 = c3639dU;
        this.e0 = interfaceC6123mk12;
        this.f0 = interfaceC6123mk13;
        this.g0 = f;
        this.h0 = interfaceC6123mk14;
        this.i0 = interfaceC6123mk15;
        this.j0 = interfaceC6123mk16;
        this.k0 = interfaceC6123mk17;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-1479010851);
            if (this.P) {
                c7639sQ.r(false);
                boolean zBooleanValue = ((Boolean) this.R.getValue()).booleanValue();
                boolean z = this.Q;
                AbstractC7718sh3.h(zBooleanValue && z, ((Boolean) this.S.getValue()).booleanValue(), z, c7639sQ, 0);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f = AbstractC7156qc1.d;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                AbstractC2904ai3.j(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_screenlock_unlock_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_screenlock_unlock_subtitle, c7639sQ), 0L, null, false, "screenlock.let", ZF2.m(-1538482114, c7639sQ, new C1479Of1(this.Q, this.T, this.R, this.S, this.U)), c7639sQ, 113246208, 116);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                C6986pz0 c6986pz0F = Jg3.f();
                String strI = AbstractC5952m63.i(R.string.settings_safety_screenlock_pattern_title, c7639sQ);
                List list = (List) this.V.getValue();
                AbstractC2904ai3.j(c6986pz0F, strI, null, list.isEmpty() ? "No pattern saved" : AbstractC0094Ax.e(list.size(), " dots saved"), 0L, null, false, "screenlock.pattern", ZF2.m(751766197, c7639sQ, new C7798t1(this.W, this.V, this.X, this.T, this.Y, this.Z, this.S, this.U, this.R)), c7639sQ, 113246208, 116);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                C6986pz0 c6986pz0A = Gh3.a();
                String strI2 = AbstractC5952m63.i(R.string.settings_safety_screenlock_pin_title, c7639sQ);
                List list2 = BD1.a;
                String str = (String) this.a0.getValue();
                String strE = str.length() == 0 ? "No PIN saved" : AbstractC0094Ax.e(str.length(), " digits saved");
                AbstractC2904ai3.j(c6986pz0A, strI2, null, strE, 0L, null, false, "screenlock.pin", ZF2.m(47903222, c7639sQ, new X4(this.b0, this.Y, this.Z, this.a0, this.S, this.U, this.R, this.T)), c7639sQ, 113246208, 116);
                String str2 = (String) this.Y.getValue();
                c7639sQ.b0(-1478718621);
                if (str2 != null) {
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                    AbstractC2904ai3.a(str2, null, (EnumC4567gx) this.Z.getValue(), c7639sQ, 0, 2);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                AbstractC2904ai3.j(AbstractC6726p03.n(), AbstractC5952m63.i(R.string.settings_safety_screenlock_test_title, c7639sQ), null, AbstractC5952m63.i(R.string.settings_safety_screenlock_test_subtitle, c7639sQ), 0L, null, false, "screenlock.test", ZF2.m(-655959753, c7639sQ, new C6780pC(this.Q, this.c0, (C3639dU) this.d0, this.U, this.T, this.S)), c7639sQ, 113246208, 116);
                String strD = PU1.d(c2527Yh1, f, c7639sQ, R.string.settings_safety_screenlock_tuning_title, c7639sQ);
                String strI3 = AbstractC5952m63.i(R.string.settings_safety_screenlock_tuning_subtitle, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1 = this.e0;
                boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                c7639sQ.b0(-1478643789);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new O91(interfaceC6123mk1, 23);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC7718sh3.d(strD, strI3, zBooleanValue2, (InterfaceC0035Ai0) objQ, c7639sQ, 3072);
                a.b(nm, ((Boolean) interfaceC6123mk1.getValue()).booleanValue(), null, null, null, null, ZF2.m(-105301289, c7639sQ, new C4583h02(this.f0, this.T, this.U, this.g0, this.h0, this.i0, this.j0, this.k0)), c7639sQ, (i & 14) | 1572864);
                AbstractC2904ai3.a(PU1.d(c2527Yh1, f, c7639sQ, R.string.settings_safety_screenlock_storage_note, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.f));
            } else {
                AbstractC2904ai3.a("This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.", null, EnumC4567gx.Q, c7639sQ, 390, 2);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }
}
