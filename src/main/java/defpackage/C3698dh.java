package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3698dh extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3698dh(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
            DA2.b(((Boolean) this.Q.getValue()).booleanValue() ? PU1.c(c7639sQ, 1201793269, R.string.toolsui_sites_deleting, c7639sQ, false) : PU1.c(c7639sQ, 1201795735, R.string.toolsui_sites_delete_all, c7639sQ, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
            DA2.b(((Boolean) this.Q.getValue()).booleanValue() ? PU1.c(c7639sQ, 135607958, R.string.toolsui_sites_taking_down, c7639sQ, false) : PU1.c(c7639sQ, 135610519, R.string.toolsui_sites_take_offline, c7639sQ, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = (String) this.Q.getValue();
            c7639sQ.b0(1934006390);
            if (strI == null) {
                strI = AbstractC5952m63.i(R.string.settings_voice_common_pick_preset, c7639sQ);
            }
            c7639sQ.r(false);
            DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else if (((Boolean) this.Q.getValue()).booleanValue()) {
            c7639sQ.b0(1769066833);
            AbstractC3341cM1.a(d.l(C2527Yh1.b, 16), C8427vM.d, 2, 0L, 0, c7639sQ, 438, 24);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(1769210177);
            DA2.b(AbstractC5952m63.i(R.string.shell_comp_update_find, c7639sQ), null, 0L, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131038);
            c7639sQ.r(false);
        }
        return UG2.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(Bf3.f(this.Q) ? R.string.settings_voice_enroll_saving : R.string.settings_voice_enroll_save, c7639sQ);
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131034);
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 2;
        C6536oI c6536oI = C6300nQ.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        int i6 = 0;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    int iIntValue = ((Number) interfaceC6123mk1.getValue()).intValue();
                    DA2.b(AbstractC5952m63.i(iIntValue != 1 ? iIntValue != 2 ? R.string.settings_safety_applock_voice_tap : R.string.settings_safety_applock_checking : R.string.settings_safety_applock_voice_listening, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? R.string.settings_voice_awareness_replaying : R.string.settings_voice_awareness_replay, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 196608, 0, 131034);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    Integer num = (Integer) interfaceC6123mk1.getValue();
                    DA2.b((num != null && num.intValue() == R.string.settings_safety_backup_exporting) ? PU1.c(c7639sQ3, -1628541251, R.string.settings_safety_backup_exporting, c7639sQ3, false) : PU1.c(c7639sQ3, -1628539587, R.string.settings_safety_backup_save_file, c7639sQ3, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    Integer num2 = (Integer) interfaceC6123mk1.getValue();
                    DA2.b((num2 != null && num2.intValue() == R.string.settings_safety_backup_restoring) ? PU1.c(c7639sQ4, -1628443939, R.string.settings_safety_backup_restoring, c7639sQ4, false) : PU1.c(c7639sQ4, -1628442273, R.string.settings_safety_backup_choose_file, c7639sQ4, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    String strC = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? PU1.c(c7639sQ5, -678324516, R.string.toolsui_common_add, c7639sQ5, false) : PU1.c(c7639sQ5, -678322174, R.string.toolsui_common_try_again, c7639sQ5, false);
                    C4506gi.a.a();
                    DA2.b(strC, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131066);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_carrom_again, c7639sQ6);
                    c7639sQ6.b0(1081757144);
                    Object objQ = c7639sQ6.Q();
                    if (objQ == c6536oI) {
                        objQ = new MB(interfaceC6123mk1, 3);
                        c7639sQ6.l0(objQ);
                    }
                    c7639sQ6.r(false);
                    AbstractC7956tb3.q(strI2, (InterfaceC0035Ai0) objQ, null, AbstractC6726p03.k0(), false, c7639sQ6, 48, 20);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.o(d.d(c2527Yh1, 1.0f), 0.0f, 3, 1), RW1.b(14));
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    long j = C4506gi.c().i;
                    GD0 gd0 = AbstractC5416k63.a;
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.b(interfaceC3170bi1A, j, gd0), 12);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ7, 0);
                    int i7 = c7639sQ7.P;
                    AB1 ab1N = c7639sQ7.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ7, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ7.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ7.f0();
                    if (c7639sQ7.O) {
                        c7639sQ7.m(c4643hD0);
                    } else {
                        c7639sQ7.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ7, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ7, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ7.O || !AbstractC2894ag3.b(c7639sQ7.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ7, i7, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ7, mp4, interfaceC3170bi1C);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ7, 48);
                    int i8 = c7639sQ7.P;
                    AB1 ab1N2 = c7639sQ7.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ7, c2527Yh1);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ7.f0();
                    if (c7639sQ7.O) {
                        c7639sQ7.m(c4643hD0);
                    } else {
                        c7639sQ7.o0();
                    }
                    Ve3.g(c7639sQ7, mp, c3118bX1B);
                    Ve3.g(c7639sQ7, mp2, ab1N2);
                    if (c7639sQ7.O || !AbstractC2894ag3.b(c7639sQ7.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ7, i8, mp3);
                    }
                    Ve3.g(c7639sQ7, mp4, interfaceC3170bi1C2);
                    float f = 6;
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(d.l(c2527Yh1, f), RW1.a);
                    c4506gi.a();
                    AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1A2, C4506gi.c().n, gd0), c7639sQ7, 0);
                    String strF = NK.f(c2527Yh1, AbstractC7156qc1.b, c7639sQ7, R.string.toolsui_code_build_running, c7639sQ7);
                    ZA2 za2R = C6536oI.R();
                    c4506gi.a();
                    DA2.b(strF, null, C4506gi.c().n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ7, 0, 0, 65530);
                    c7639sQ7.r(true);
                    AbstractC4857i13.a(c7639sQ7, d.f(c2527Yh1, f));
                    String str = (String) interfaceC6123mk1.getValue();
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ7, 0, 0, 65530);
                    c7639sQ7.r(true);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.settings_safety_flset_save_count, new Object[]{String.valueOf(((Set) interfaceC6123mk1.getValue()).size())}, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    for (String str2 : AbstractC2190Vb0.b) {
                        boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), str2);
                        c7639sQ9.b0(-103240403);
                        boolean zG = c7639sQ9.g(str2);
                        Object objQ2 = c7639sQ9.Q();
                        if (zG || objQ2 == c6536oI) {
                            objQ2 = new C0527Fb0(str2, interfaceC6123mk1, i6);
                            c7639sQ9.l0(objQ2);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ2;
                        c7639sQ9.r(false);
                        JN jnM = ZF2.m(-478025796, c7639sQ9, new C2237Vn(str2, i5));
                        float f2 = AbstractC8231ud0.a;
                        IH.d(zB, interfaceC0035Ai0, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, C8427vM.b(0.25f, AbstractC2190Vb0.h(str2)), 0L, c7639sQ9, 3967), null, null, null, c7639sQ9, 384, 0, 3832);
                    }
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_faces_privacy_title, c7639sQ10);
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(strI3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ10, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(c2527Yh1, 4, c7639sQ10, R.string.settings_safety_faces_privacy_body, c7639sQ10);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ10, 0, 0, 65530);
                    c7639sQ10.b0(225399674);
                    Object objQ3 = c7639sQ10.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C1151Lb0(interfaceC6123mk1, 3);
                        c7639sQ10.l0(objQ3);
                    }
                    c7639sQ10.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ3, null, false, null, null, null, null, null, null, AO.f, c7639sQ10, 805306374, 510);
                }
                return ug2;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.i(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? R.string.settings_voice_common_testing : R.string.settings_voice_images_test, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    Map map = FL0.a;
                    String strC2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? PU1.c(c7639sQ12, 1974701782, R.string.toolsui_leads_tap_again, c7639sQ12, false) : PU1.c(c7639sQ12, 1974704276, R.string.toolsui_common_delete, c7639sQ12, false);
                    C4506gi.a.a();
                    DA2.b(strC2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131066);
                }
                return ug2;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    c7639sQ13.b0(-956178196);
                    C4506gi.a.a();
                    AbstractC3341cM1.a(d.l(c2527Yh1, 18), C4506gi.c().p, 2, 0L, 0, c7639sQ13, 390, 24);
                    c7639sQ13.r(false);
                } else {
                    c7639sQ13.b0(-955934226);
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_retry, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ13, 0, 0, 65534);
                    c7639sQ13.r(false);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    c7639sQ14.b0(-953152379);
                    C4506gi.a.a();
                    AbstractC3341cM1.a(d.l(c2527Yh1, 18), C4506gi.c().p, 2, 0L, 0, c7639sQ14, 390, 24);
                    DA2.b(AbstractC1329Mu.h("  ", AbstractC5952m63.i(R.string.shell_common_checking, c7639sQ14)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ14, 0, 0, 65534);
                    c7639sQ14.r(false);
                } else {
                    c7639sQ14.b0(-952809333);
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_activate, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ14, 0, 0, 65534);
                    c7639sQ14.r(false);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_mkt_no_business, c7639sQ15);
                    ZA2 za2N = C6536oI.N();
                    C4506gi c4506gi3 = C4506gi.a;
                    c4506gi3.a();
                    DA2.b(strI4, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ15, 0, 0, 65530);
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.b, c7639sQ15, R.string.toolsui_mkt_no_business_body, c7639sQ15);
                    ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                    c4506gi3.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ15, 0, 0, 65530);
                    String strH3 = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.c, c7639sQ15, R.string.toolsui_mkt_add_business, c7639sQ15);
                    c7639sQ15.b0(-2049645267);
                    Object objQ4 = c7639sQ15.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new YS0(interfaceC6123mk1, 6);
                        c7639sQ15.l0(objQ4);
                    }
                    c7639sQ15.r(false);
                    AbstractC3248c11.a(strH3, (InterfaceC0035Ai0) objQ4, null, null, false, 0L, c7639sQ15, 48, 60);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5257jX0.b(interfaceC6123mk1) ? PU1.c(c7639sQ16, -7349462, R.string.toolsui_mkt_approving, c7639sQ16, false) : PU1.c(c7639sQ16, -7346520, R.string.toolsui_mkt_approve, c7639sQ16, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                return ug2;
            case 16:
                C7639sQ c7639sQ17 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        i = 261379572;
                        i2 = R.string.toolsui_pc_done_speaking;
                    } else {
                        i = 261381331;
                        i2 = R.string.toolsui_pc_let_me_speak;
                    }
                    DA2.b(PU1.c(c7639sQ17, i, i2, c7639sQ17, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                return ug2;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ18 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(Kf3.c(interfaceC6123mk1) ? R.string.settings_safety_applock_checking : R.string.settings_safety_applock_rec_check, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                return ug2;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ19 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        i3 = -1648123073;
                        i4 = R.string.settings_core_personal_key_testing;
                    } else {
                        i3 = -1648120996;
                        i4 = R.string.settings_core_personal_key_test;
                    }
                    DA2.b(PU1.c(c7639sQ19, i3, i4, c7639sQ19, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ20 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                    DA2.b(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? PU1.c(c7639sQ20, 1201723573, R.string.toolsui_common_loading, c7639sQ20, false) : PU1.c(c7639sQ20, 1201726550, R.string.toolsui_sites_show_more, c7639sQ20, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                return ug2;
            case 20:
                return c(obj, obj2, obj3);
            case 21:
                return e(obj, obj2, obj3);
            case 22:
                C7639sQ c7639sQ21 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    DA2.b(AbstractC5952m63.i(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? R.string.settings_voice_common_testing : R.string.settings_voice_common_test, c7639sQ21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ21, 0, 0, 131070);
                }
                return ug2;
            case 23:
                return f(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return h(obj, obj2, obj3);
            case 25:
                return l(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ22 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    AbstractC4857i13.a(c7639sQ22, d.f(c2527Yh1, 4));
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i9 = c7639sQ22.P;
                    AB1 ab1N3 = c7639sQ22.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ22, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ22.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ22.f0();
                    if (c7639sQ22.O) {
                        c7639sQ22.m(c4643hD1);
                    } else {
                        c7639sQ22.o0();
                    }
                    Ve3.g(c7639sQ22, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ22, C4962iQ.e, ab1N3);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ22.O || !AbstractC2894ag3.b(c7639sQ22.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ22, i9, mp5);
                    }
                    Ve3.g(c7639sQ22, C4962iQ.d, interfaceC3170bi1C3);
                    String strI5 = AbstractC5952m63.i(R.string.shell_yaad_forget_everything, c7639sQ22);
                    C4506gi.a.a();
                    long j2 = C4506gi.c().o;
                    c7639sQ22.b0(2037782841);
                    Object objQ5 = c7639sQ22.Q();
                    if (objQ5 == c6536oI) {
                        objQ5 = new C5372jx2(interfaceC6123mk1, 20);
                        c7639sQ22.l0(objQ5);
                    }
                    c7639sQ22.r(false);
                    Qg3.e(strI5, j2, (InterfaceC0035Ai0) objQ5, c7639sQ22, 384);
                    c7639sQ22.r(true);
                }
                return ug2;
        }
    }
}
