package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6484o6 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(C0835Ia0 c0835Ia0, boolean z, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.S = c0835Ia0;
        this.Q = z;
        this.R = c8322uy1;
        this.T = interfaceC6123mk1;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:148:0x06de  */
    /* JADX WARN: Code duplicated, block: B:151:0x0709  */
    /* JADX WARN: Code duplicated, block: B:156:0x0720  */
    /* JADX WARN: Code duplicated, block: B:158:0x0738  */
    /* JADX WARN: Code duplicated, block: B:161:0x0744  */
    /* JADX WARN: Code duplicated, block: B:96:0x058d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        String strC;
        boolean z;
        ?? r1;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        boolean zG;
        boolean z2;
        Object obj4;
        C1703Qj1 c1703Qj1;
        boolean z3;
        boolean z4;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i;
        String strG;
        C6536oI c6536oI = C6300nQ.a;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        boolean z5 = this.Q;
        Object obj5 = this.R;
        Object obj6 = this.T;
        Object obj7 = this.S;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                    if (!z5) {
                        strC = PU1.c(c7639sQ, -685021036, R.string.settings_voice_coming_soon, c7639sQ, false);
                    } else if (((Boolean) interfaceC6123mk1.getValue()) == null) {
                        strC = PU1.c(c7639sQ, -685017992, R.string.settings_voice_common_checking, c7639sQ, false);
                    } else {
                        if (AbstractC2894ag3.b((Boolean) interfaceC6123mk1.getValue(), Boolean.TRUE)) {
                            strC = PU1.c(c7639sQ, -685014822, R.string.settings_voice_guardian_on_phone, c7639sQ, false);
                        } else {
                            c7639sQ.b0(239456700);
                            c7639sQ.r(false);
                            str = null;
                        }
                        if (z5 || !AbstractC2894ag3.b((Boolean) interfaceC6123mk1.getValue(), Boolean.TRUE)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        C7792t c7792t = C7792t.W;
                        C6986pz0 c6986pz0A = Hf3.a();
                        c7639sQ.b0(-685005616);
                        String strI = z5 ? null : AbstractC5952m63.i(R.string.settings_voice_coming_soon, c7639sQ);
                        c7639sQ.r(false);
                        AbstractC2904ai3.e("Hunter STT", str, z, c7792t, null, this.Q, c6986pz0A, strI, !z5, null, "voice_engine.ears", c7639sQ, 3078, 6, 528);
                        c7639sQ.b0(-684999581);
                        if (z5) {
                            c7639sQ.b0(-684998062);
                            interfaceC0035Ai0 = (InterfaceC0035Ai0) obj5;
                            zG = c7639sQ.g(interfaceC0035Ai0);
                            Object objQ = c7639sQ.Q();
                            if (!zG || objQ == c6536oI) {
                                z2 = false;
                                C6216n6 c6216n6 = new C6216n6((KF0) interfaceC0035Ai0, interfaceC6123mk1, false ? 1 : 0);
                                c7639sQ.l0(c6216n6);
                                obj4 = c6216n6;
                            } else {
                                z2 = false;
                                obj4 = objQ;
                            }
                            c7639sQ.r(z2);
                            Te3.a((List) obj7, (InterfaceC0035Ai0) obj4, c7639sQ, 8);
                            r1 = z2;
                        } else {
                            r1 = 0;
                        }
                        c7639sQ.r(r1);
                        if (AbstractC6822pM1.a("actingMode")) {
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
                            Y83.g(r1, c7639sQ);
                        }
                    }
                    str = strC;
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    C7792t c7792t2 = C7792t.W;
                    C6986pz0 c6986pz0A2 = Hf3.a();
                    c7639sQ.b0(-685005616);
                    String strI2 = z5 ? null : AbstractC5952m63.i(R.string.settings_voice_coming_soon, c7639sQ);
                    c7639sQ.r(false);
                    AbstractC2904ai3.e("Hunter STT", str, z, c7792t2, null, this.Q, c6986pz0A2, strI2, !z5, null, "voice_engine.ears", c7639sQ, 3078, 6, 528);
                    c7639sQ.b0(-684999581);
                    if (z5) {
                        c7639sQ.b0(-684998062);
                        interfaceC0035Ai0 = (InterfaceC0035Ai0) obj5;
                        zG = c7639sQ.g(interfaceC0035Ai0);
                        Object objQ2 = c7639sQ.Q();
                        if (zG) {
                            z2 = false;
                            C6216n6 c6216n7 = new C6216n6((KF0) interfaceC0035Ai0, interfaceC6123mk1, false ? 1 : 0);
                            c7639sQ.l0(c6216n7);
                            obj4 = c6216n7;
                        } else {
                            z2 = false;
                            C6216n6 c6216n8 = new C6216n6((KF0) interfaceC0035Ai0, interfaceC6123mk1, false ? 1 : 0);
                            c7639sQ.l0(c6216n8);
                            obj4 = c6216n8;
                        }
                        c7639sQ.r(z2);
                        Te3.a((List) obj7, (InterfaceC0035Ai0) obj4, c7639sQ, 8);
                        r1 = z2;
                    } else {
                        r1 = 0;
                    }
                    c7639sQ.r(r1);
                    if (AbstractC6822pM1.a("actingMode")) {
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
                        Y83.g(r1, c7639sQ);
                    }
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ2.b0(-756081143);
                InterfaceC2598Yz0 interfaceC2598Yz0 = (InterfaceC2598Yz0) c7639sQ2.l(androidx.compose.foundation.d.a);
                if (interfaceC2598Yz0 instanceof InterfaceC3292cA0) {
                    c7639sQ2.b0(617140216);
                    c7639sQ2.r(false);
                    c1703Qj1 = null;
                } else {
                    c7639sQ2.b0(617248189);
                    Object objQ3 = c7639sQ2.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = AbstractC1329Mu.a(c7639sQ2);
                    }
                    c7639sQ2.r(false);
                    c1703Qj1 = (C1703Qj1) objQ3;
                }
                InterfaceC3170bi1 interfaceC3170bi1C = a.c(C2527Yh1.b, c1703Qj1, interfaceC2598Yz0, this.Q, (String) obj7, (C6058mW1) obj6, (InterfaceC0035Ai0) obj5);
                c7639sQ2.r(false);
                return interfaceC3170bi1C;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    int i2 = 0;
                    for (Object obj8 : AbstractC6820pM.i(new C5911ly1(EnumC0523Fa0.SETTINGS, Integer.valueOf(R.string.settings_safety_flset_area_settings)), new C5911ly1(EnumC0523Fa0.CHATS, Integer.valueOf(R.string.settings_safety_flset_area_chat)), new C5911ly1(EnumC0523Fa0.MEMORIES, Integer.valueOf(R.string.settings_safety_flset_area_memories)))) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C5911ly1 c5911ly1 = (C5911ly1) obj8;
                        EnumC0523Fa0 enumC0523Fa0 = (EnumC0523Fa0) c5911ly1.O;
                        int iIntValue = ((Number) c5911ly1.P).intValue();
                        c7639sQ3.b0(801707333);
                        if (i2 > 0) {
                            z3 = false;
                            AbstractC2904ai3.f(null, c7639sQ3, 0);
                        } else {
                            z3 = false;
                        }
                        c7639sQ3.r(z3);
                        C8322uy1 c8322uy1 = (C8322uy1) obj5;
                        C0835Ia0 c0835Ia0 = (C0835Ia0) obj7;
                        if (c8322uy1.h() >= 0) {
                            c0835Ia0.getClass();
                            if (c0835Ia0.a.getBoolean(AbstractC1329Mu.h("lock_", enumC0523Fa0.O), false)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        String strI3 = AbstractC5952m63.i(iIntValue, c7639sQ3);
                        boolean z6 = z5 || z4;
                        int iOrdinal = enumC0523Fa0.ordinal();
                        AbstractC2904ai3.k(strI3, z4, new C5670l4((Object) c0835Ia0, (Object) enumC0523Fa0, (Object) c8322uy1, (InterfaceC6123mk1) obj6, 10), AbstractC5952m63.i(iOrdinal != 0 ? iOrdinal != 1 ? R.string.settings_safety_flset_area_memories_sub : R.string.settings_safety_flset_area_chat_sub : R.string.settings_safety_flset_area_settings_sub, c7639sQ3), null, z6, "face_lock.inside", c7639sQ3, 1572864, 16);
                        i2 = i3;
                    }
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.Y, c7639sQ4, 54);
                    int i4 = c7639sQ4.P;
                    AB1 ab1N = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ4, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ4, i4, mp);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ4.b0(1168949396);
                    if (z5) {
                        AbstractC3341cM1.a(d.l(c2527Yh1, 18), C0247Cj0.q, 2, C0247Cj0.g, 0, c7639sQ4, 390, 16);
                    }
                    c7639sQ4.r(false);
                    ZA2 za2 = AbstractC0143Bj0.K;
                    long j = C0247Cj0.i;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b((String) obj6, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ4, 0, 1572864, 65528);
                    c7639sQ4.r(true);
                    String str2 = (String) obj7;
                    if (str2 != null && (interfaceC0035Ai1 = (InterfaceC0035Ai0) obj5) != null) {
                        float f = 14;
                        float f2 = 8;
                        Bb3.f(str2, interfaceC0035Ai1, AbstractC4532go0.m, d.h(c2527Yh1, AbstractC0039Aj0.k0, 0.0f, 2), false, false, new C2175Ux1(f, f2, f, f2), c7639sQ4, 1576320, 48);
                    }
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    FD2 fd2 = (FD2) obj7;
                    if (z5) {
                        c7639sQ5.b0(-1215459445);
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj6;
                        AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_touchguard_voice_label, c7639sQ5), ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk2, 0), AbstractC5952m63.i(R.string.settings_safety_touchguard_voice_sub, c7639sQ5), null, false, "touch_guard.voice", c7639sQ5, 1572864, 48);
                        c7639sQ5.r(false);
                        i = 0;
                    } else {
                        c7639sQ5.b0(-1215034280);
                        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_touchguard_voice_unavailable, c7639sQ5), null, EnumC4567gx.O, c7639sQ5, 384, 2);
                        i = 0;
                        c7639sQ5.r(false);
                    }
                    AbstractC2904ai3.f(null, c7639sQ5, i);
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_touchguard_unlock_note, c7639sQ5);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ5, 0, 0, 65530);
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj5;
                    AbstractC2904ai3.k(AbstractC7896tN0.h(c2527Yh1, 12, c7639sQ5, R.string.settings_safety_touchguard_open_disarm_label, c7639sQ5), ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk3, 1), AbstractC5952m63.i(R.string.settings_safety_touchguard_open_disarm_sub, c7639sQ5), null, false, "touch_guard.open_disarm", c7639sQ5, 1572864, 48);
                    if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                        AbstractC2904ai3.a(AbstractC7896tN0.h(c2527Yh1, 10, c7639sQ5, R.string.settings_safety_touchguard_open_disarm_warn, c7639sQ5), null, EnumC4567gx.Q, c7639sQ5, 384, 2);
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    String strI5 = AbstractC5952m63.i(R.string.shell_lic_update_title, c7639sQ6);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ6, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 4));
                    String strJ = AbstractC5952m63.j(R.string.shell_lic_update_current, new Object[]{"5.2.73"}, c7639sQ6);
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                    float f3 = 14;
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, f3));
                    C4665hI2 c4665hI2 = (C4665hI2) obj7;
                    if (c4665hI2 != null) {
                        c7639sQ6.b0(-1051748194);
                        String strJ2 = AbstractC5952m63.j(R.string.shell_lic_update_new, new Object[]{c4665hI2.b}, c7639sQ6);
                        c4506gi.a();
                        DA2.b(strJ2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ6, 0, 0, 65530);
                        c7639sQ6.b0(1213004717);
                        if (!AbstractC8011tn2.o(c4665hI2.c)) {
                            AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 8));
                            InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(d.d(c2527Yh1, 1.0f), 0.0f, 220, 1), AbstractC9058xh3.c(0, c7639sQ6, 0, 1));
                            c4506gi.a();
                            DA2.b(c4665hI2.c, interfaceC3170bi1D, C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(18), 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 6, 64504);
                        }
                        c7639sQ6.r(false);
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 16));
                        c4506gi.a();
                        Ue3.a((C4665hI2) obj7, C4506gi.c().k, null, false, c7639sQ6, 3072, 4);
                        c7639sQ6.r(false);
                    } else {
                        c7639sQ6.b0(-1050527321);
                        Boolean bool = (Boolean) obj6;
                        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                            strG = AbstractC7896tN0.g(c7639sQ6, 1213044207, R.string.shell_lic_update_checked_latest, c7639sQ6, false);
                        } else if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                            strG = AbstractC7896tN0.g(c7639sQ6, 1213046957, R.string.shell_lic_update_check_failed, c7639sQ6, false);
                        } else {
                            if (bool != null) {
                                throw AbstractC3708dj.f(1212696311, c7639sQ6, false);
                            }
                            strG = AbstractC7896tN0.g(c7639sQ6, 1213049607, R.string.shell_lic_update_latest, c7639sQ6, false);
                        }
                        String str3 = strG;
                        c4506gi.a();
                        DA2.b(str3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, f3));
                        C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                        c4506gi.a();
                        IH.g((InterfaceC0035Ai0) obj5, null, true ^ z5, null, AbstractC0186Bu.e(C4506gi.c().l, 0L, c7639sQ6, 13), null, null, null, null, ZF2.m(-133337127, c7639sQ6, new C0862Ih(z5, 5)), c7639sQ6, 805306368, 490);
                        c7639sQ6.r(false);
                    }
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(C4665hI2 c4665hI2, Boolean bool, C1591Ph1 c1591Ph1, boolean z) {
        super(3);
        this.S = c4665hI2;
        this.T = bool;
        this.R = c1591Ph1;
        this.Q = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(String str, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, String str2) {
        super(3);
        this.S = str;
        this.R = interfaceC0035Ai0;
        this.Q = z;
        this.T = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(boolean z, InterfaceC6123mk1 interfaceC6123mk1, FD2 fd2, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.Q = z;
        this.T = interfaceC6123mk1;
        this.S = fd2;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(boolean z, String str, C6058mW1 c6058mW1, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(3);
        this.Q = z;
        this.S = str;
        this.T = c6058mW1;
        this.R = interfaceC0035Ai0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6484o6(boolean z, List list, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.Q = z;
        this.S = list;
        this.R = kf0;
        this.T = interfaceC6123mk1;
    }
}
