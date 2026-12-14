package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: d5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3534d5 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 5;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(Q40 q40, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, T40 t40, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8) {
        super(3);
        this.W = q40;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.X = t40;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
        this.Z = interfaceC6123mk7;
        this.V = interfaceC6123mk8;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x060d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0610  */
    /* JADX WARN: Code duplicated, block: B:124:0x061b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0625  */
    /* JADX WARN: Code duplicated, block: B:128:0x0693  */
    /* JADX WARN: Code duplicated, block: B:130:0x0697  */
    /* JADX WARN: Code duplicated, block: B:132:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:135:0x0773  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        String strI;
        boolean z;
        String strJ;
        int i;
        String strJ2;
        String strJ3;
        String strH;
        C8322uy1 c8322uy1;
        C4512gj0 c4512gj0;
        boolean zG;
        Object objQ;
        Object obj4;
        boolean z2;
        EnumC4567gx enumC4567gx;
        C6536oI c6536oI = C6300nQ.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj5 = this.W;
        Object obj6 = this.Y;
        Object obj7 = this.V;
        Object obj8 = this.Z;
        Object obj9 = this.U;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.T;
        Object obj10 = this.S;
        Object obj11 = this.X;
        switch (this.P) {
            case 0:
                Object obj12 = null;
                C3724dn c3724dn = (C3724dn) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ.b0(816575506);
                boolean z3 = c3724dn.i;
                if (z3) {
                    strI = c3724dn.d;
                    if (AbstractC8011tn2.o(strI)) {
                        strI = AbstractC5952m63.i(R.string.settings_core_adv_wp_live_scene, c7639sQ);
                    }
                } else {
                    Iterator it = EnumC4104fC1.W.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        str = c3724dn.b;
                        if (zHasNext) {
                            Object next = it.next();
                            if (AbstractC2894ag3.b(((EnumC4104fC1) next).O, str)) {
                                obj12 = next;
                            }
                        }
                    }
                    EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) obj12;
                    if (enumC4104fC1 == null || (strI = AbstractC4640hC1.a(enumC4104fC1).b) == null) {
                        strI = str;
                    }
                }
                c7639sQ.r(false);
                Map map = (Map) interfaceC6123mk2.getValue();
                String str2 = c3724dn.a;
                boolean zB = AbstractC2894ag3.b(map.get(str2), Boolean.TRUE);
                boolean zB2 = AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), str2);
                if (zB2) {
                    c7639sQ.b0(-455412001);
                    InterfaceC9080xn interfaceC9080xn = (InterfaceC9080xn) ((InterfaceC6123mk1) obj10).getValue();
                    if (interfaceC9080xn instanceof C8544vn) {
                        c7639sQ.b0(816596844);
                        C8544vn c8544vn = (C8544vn) interfaceC9080xn;
                        if (c8544vn.d >= 0) {
                            c7639sQ.b0(816597332);
                            strJ = AbstractC5952m63.j(R.string.settings_core_downloading_percent, new Object[]{String.valueOf(c8544vn.d)}, c7639sQ);
                            c7639sQ.r(false);
                            z = false;
                        } else {
                            c7639sQ.b0(816600874);
                            strJ = AbstractC5952m63.j(R.string.settings_core_downloading_n_of_m, new Object[]{String.valueOf(c8544vn.a + 1), String.valueOf(c8544vn.b)}, c7639sQ);
                            z = false;
                            c7639sQ.r(false);
                        }
                        c7639sQ.r(z);
                    } else {
                        z = false;
                        strJ = PU1.c(c7639sQ, 816605014, R.string.settings_core_downloading, c7639sQ, false);
                    }
                    c7639sQ.r(z);
                } else if (zB) {
                    c7639sQ.b0(816607945);
                    c7639sQ.r(false);
                    strJ = strI;
                    z = false;
                } else if (!z3 || (i = c3724dn.k) <= 0) {
                    z = false;
                    c7639sQ.b0(816621031);
                    strJ = AbstractC5952m63.j(R.string.settings_core_adv_wp_not_downloaded, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(816617281);
                    strJ = AbstractC5952m63.j(R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{strI, String.valueOf(i)}, c7639sQ);
                    z = false;
                    c7639sQ.r(false);
                }
                boolean zB3 = AbstractC2894ag3.b(str2, (String) obj5);
                boolean z4 = !zB2;
                c7639sQ.b0(816627647);
                GB2 gb2 = (GB2) obj11;
                String strI2 = (L83.q(c3724dn, z, gb2) != null || zB || zB2) ? "" : AbstractC5952m63.i(R.string.settings_core_get, c7639sQ);
                c7639sQ.r(false);
                L83.p(c3724dn.c, strJ, zB3, z4, c3724dn, strI2, L83.q(c3724dn, false, gb2) == null, new C3266c5(c3724dn, (GB2) obj11, (G3) ((InterfaceC0139Bi0) obj6), zB, (C3639dU) ((WU) obj8), (InterfaceC6123mk1) interfaceC2232Vl2, this.R, (InterfaceC6123mk1) obj10, (Context) obj7, (InterfaceC6123mk1) obj9), c7639sQ, 32768);
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(-282135481);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C6643oh(interfaceC6123mk2, interfaceC6123mk1, 1);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    IH.g((InterfaceC0035Ai0) objQ2, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, TN.f, c7639sQ2, 805306422, 508);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    EnumC0431Ed0 enumC0431Ed0 = (EnumC0431Ed0) ((InterfaceC6123mk1) obj10).getValue();
                    CM2 cm2 = (CM2) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue();
                    boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) obj9).getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) ((InterfaceC6123mk1) obj5).getValue()).booleanValue();
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj11;
                    boolean zBooleanValue3 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue();
                    C8322uy1 c8322uy2 = (C8322uy1) obj6;
                    int iH = c8322uy2.h();
                    c7639sQ2.b0(-282121423);
                    Object objQ3 = c7639sQ2.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C8250uh(2, c8322uy2);
                        c7639sQ2.l0(objQ3);
                    }
                    c7639sQ2.r(false);
                    AbstractC4207fb3.k(enumC0431Ed0, cm2, zBooleanValue, zBooleanValue2, zBooleanValue3, iH, (InterfaceC0035Ai0) objQ3, new C8518vh((BU0) obj8, 1), new C9054xh((Context) obj7, interfaceC6123mk3, c8322uy2, 1), c7639sQ2, 1572864);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C6986pz0 c6986pz0I = AbstractC6726p03.i();
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_backup_what_title, c7639sQ3);
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_backup_what_subtitle, c7639sQ3);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC2904ai3.j(c6986pz0I, strI3, null, strI4, C4506gi.c().k, null, false, "backup.what", ZF2.m(374231914, c7639sQ3, new C0162Bo(interfaceC6123mk2, interfaceC6123mk1, (InterfaceC6123mk1) obj10, 0)), c7639sQ3, 113246208, 100);
                    float f = 16;
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                    C6986pz0 c6986pz0O0 = AbstractC6726p03.o0();
                    String strI5 = AbstractC5952m63.i(R.string.settings_safety_backup_export_title, c7639sQ3);
                    String strI6 = AbstractC5952m63.i(R.string.settings_safety_backup_export_subtitle, c7639sQ3);
                    c4506gi.a();
                    AbstractC2904ai3.j(c6986pz0O0, strI5, null, strI6, C4506gi.c().k, null, false, "backup.export", ZF2.m(1824036897, c7639sQ3, new C9148y3((InterfaceC6123mk1) interfaceC2232Vl2, (BU0) obj5, (C3639dU) ((WU) obj8), (Context) obj7, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj11, 2)), c7639sQ3, 113246208, 100);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                    C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                    String strI7 = AbstractC5952m63.i(R.string.settings_safety_backup_restore_title, c7639sQ3);
                    String strI8 = AbstractC5952m63.i(R.string.settings_safety_backup_restore_subtitle, c7639sQ3);
                    c4506gi.a();
                    AbstractC2904ai3.j(c6986pz0I0, strI7, null, strI8, C4506gi.c().k, null, false, "backup.restore", ZF2.m(1858860834, c7639sQ3, new C4064f4(3, (InterfaceC6123mk1) interfaceC2232Vl2, (BU0) obj6)), c7639sQ3, 113246208, 100);
                    String str3 = (String) ((InterfaceC6123mk1) obj11).getValue();
                    c7639sQ3.b0(1252830716);
                    if (str3 != null) {
                        AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                        AbstractC2904ai3.a(str3, null, ((Boolean) ((InterfaceC6123mk1) obj9).getValue()).booleanValue() ? EnumC4567gx.P : EnumC4567gx.O, c7639sQ3, 0, 2);
                    }
                    c7639sQ3.r(false);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 8));
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    c7639sQ4.b0(1517123021);
                    Q40 q40 = (Q40) obj5;
                    if (q40 == null) {
                        strJ2 = null;
                    } else {
                        strJ2 = AbstractC5952m63.j(R.string.settings_safety_email_server_known_with, new Object[]{AbstractC5868ln2.h0((String) interfaceC6123mk2.getValue(), '@', AbstractC5952m63.i(R.string.settings_safety_email_this_address, c7639sQ4)), q40.a + ":" + q40.b}, c7639sQ4);
                    }
                    c7639sQ4.r(false);
                    c7639sQ4.b0(1517122774);
                    if (strJ2 == null) {
                        strJ2 = AbstractC5952m63.i(R.string.settings_safety_email_server_known, c7639sQ4);
                    }
                    c7639sQ4.r(false);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ4, 0, 0, 65530);
                    float f2 = 12;
                    AbstractC2904ai3.b(0, 2, c7639sQ4, null, PU1.d(c2527Yh1, f2, c7639sQ4, R.string.settings_safety_email_host_label, c7639sQ4));
                    IH.i((String) interfaceC6123mk1.getValue(), new W40(this.R, (InterfaceC6123mk1) obj10, (T40) obj11, (InterfaceC6123mk1) interfaceC2232Vl2, this.Q, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj7, 2), d.d(c2527Yh1, 1.0f), false, false, null, null, ZF2.m(-1753226601, c7639sQ4, new C3000b50(q40, 0)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ4), c7639sQ4, 12583296, 12582912, 0, 1965944);
                    AbstractC2904ai3.b(0, 2, c7639sQ4, null, PU1.d(c2527Yh1, f2, c7639sQ4, R.string.settings_safety_email_port_label, c7639sQ4));
                    IH.i((String) ((InterfaceC6123mk1) obj8).getValue(), new W40((InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj10, (T40) obj11, (InterfaceC6123mk1) interfaceC2232Vl2, this.Q, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj6, this.R, (InterfaceC6123mk1) obj7, 3), d.d(c2527Yh1, 1.0f), false, false, null, null, ZF2.m(878679872, c7639sQ4, new C3000b50(q40, 1)), null, null, null, null, null, false, null, new C9476zG0(0, null, 3, 0, 123), null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ4), c7639sQ4, 12583296, 12779520, 0, 1933176);
                    AbstractC4857i13.a(c7639sQ4, d.f(c2527Yh1, 10));
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_email_tls_callout, c7639sQ4), null, EnumC4567gx.O, c7639sQ4, 384, 2);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    float f3 = 8;
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh1, 1.0f), 0.0f, 0.0f, 0.0f, f3, 7);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ5, 0);
                    int i2 = c7639sQ5.P;
                    AB1 ab1N = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1Q);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ5.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD0);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ5, i2, mp);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C);
                    if (AbstractC8011tn2.o((String) interfaceC6123mk2.getValue())) {
                        strJ3 = AbstractC7896tN0.g(c7639sQ5, 1040754314, R.string.settings_safety_photos_title, c7639sQ5, false);
                    } else {
                        c7639sQ5.b0(1040756851);
                        strJ3 = AbstractC5952m63.j(R.string.settings_safety_photos_title_of, new Object[]{(String) interfaceC6123mk2.getValue()}, c7639sQ5);
                        c7639sQ5.r(false);
                    }
                    String str4 = strJ3;
                    C6536oI c6536oI2 = C6536oI.Z;
                    DA2.b(str4, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ5, 0, 0, 65530);
                    if (((String) obj5) == null) {
                        strH = AbstractC7896tN0.g(c7639sQ5, 1040764912, R.string.settings_safety_photos_pick_person, c7639sQ5, false);
                    } else {
                        List list = (List) obj11;
                        if (list == null) {
                            strH = AbstractC7896tN0.g(c7639sQ5, 1040768108, R.string.settings_safety_common_loading, c7639sQ5, false);
                        } else if (list.isEmpty()) {
                            strH = AbstractC7896tN0.g(c7639sQ5, 1040771247, R.string.settings_safety_photos_none_found, c7639sQ5, false);
                        } else {
                            c7639sQ5.b0(1040774201);
                            strH = AbstractC5952m63.h(R.plurals.settings_safety_photos_count_newest, list.size(), new Object[]{String.valueOf(list.size())}, c7639sQ5);
                            c7639sQ5.r(false);
                        }
                    }
                    DA2.b(strH, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                    c7639sQ5.b0(1040784700);
                    String str5 = (String) obj10;
                    if (str5 != null) {
                        DA2.b(AbstractC5868ln2.v0(str5, '/'), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                    }
                    c7639sQ5.r(false);
                    AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, f3));
                    InterfaceC5835lg0 interfaceC5835lg0 = (InterfaceC5835lg0) interfaceC2232Vl2.getValue();
                    InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) obj6;
                    if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        c7639sQ5.b0(1040792591);
                        C8518vh c8518vh = new C8518vh((BU0) obj9, 25);
                        C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                        IH.c(c8518vh, null, false, null, AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ5, 14), null, null, null, null, AbstractC3619dP.a, c7639sQ5, 805306368, 494);
                        c7639sQ5.r(false);
                    } else if (str5 != null && (interfaceC5835lg0 instanceof C5567kg0)) {
                        C5567kg0 c5567kg0 = (C5567kg0) interfaceC5835lg0;
                        if (AbstractC2894ag3.b(c5567kg0.a.d, str5)) {
                            c7639sQ5.b0(-2094746445);
                            DA2.b(AbstractC5952m63.j(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c5567kg0.b), String.valueOf(c5567kg0.c)}, c7639sQ5), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, 4));
                            AbstractC3341cM1.b(new QA0((C5567kg0) interfaceC5835lg0, 28), d.d(c2527Yh1, 1.0f), AbstractC5386k03.f().k, 0L, 0, 0.0f, null, c7639sQ5, 48, 120);
                            AbstractC6905pf3.c(C0828Hy1.V, null, false, null, null, null, null, null, null, AbstractC3619dP.b, c7639sQ5, 805306374, 510);
                            c7639sQ5.r(false);
                        } else if (str5 != null) {
                            c7639sQ5.b0(1040831033);
                            c7639sQ5.r(false);
                        } else if (((InterfaceC4780hj0) interfaceC2232Vl3.getValue()) instanceof C4512gj0) {
                            c7639sQ5.b0(-2093890380);
                            c4512gj0 = (C4512gj0) ((InterfaceC4780hj0) interfaceC2232Vl3.getValue());
                            DA2.b(AbstractC5952m63.j(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c4512gj0.a), String.valueOf(c4512gj0.b)}, c7639sQ5), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, 4));
                            c7639sQ5.b0(1040846828);
                            zG = c7639sQ5.g(c4512gj0);
                            objQ = c7639sQ5.Q();
                            if (zG) {
                                C3931ea0 c3931ea0 = new C3931ea0(c4512gj0, 1);
                                c7639sQ5.l0(c3931ea0);
                                obj4 = c3931ea0;
                            } else {
                                obj4 = objQ;
                                if (objQ == c6536oI) {
                                    C3931ea0 c3931ea1 = new C3931ea0(c4512gj0, 1);
                                    c7639sQ5.l0(c3931ea1);
                                    obj4 = c3931ea1;
                                }
                            }
                            c7639sQ5.r(false);
                            AbstractC3341cM1.b((InterfaceC0035Ai0) obj4, d.d(c2527Yh1, 1.0f), AbstractC5386k03.f().k, 0L, 0, 0.0f, null, c7639sQ5, 48, 120);
                            AbstractC6905pf3.c(C0828Hy1.W, null, false, null, null, null, null, null, null, AbstractC3619dP.c, c7639sQ5, 805306374, 510);
                            c7639sQ5.r(false);
                        } else {
                            c8322uy1 = (C8322uy1) obj8;
                            if (c8322uy1.h() > 0) {
                                c7639sQ5.b0(-2093074367);
                                DA2.b(AbstractC5952m63.h(R.plurals.settings_safety_photos_pending, c8322uy1.h(), new Object[]{String.valueOf(c8322uy1.h()), "1500"}, c7639sQ5), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                                AbstractC6905pf3.c(new DV0((Context) obj7, 25), null, false, null, null, null, null, null, null, AbstractC3619dP.d, c7639sQ5, 805306368, 510);
                                c7639sQ5.r(false);
                            } else {
                                c7639sQ5.b0(-2092491443);
                                c7639sQ5.r(false);
                            }
                        }
                    } else if (str5 != null) {
                        c7639sQ5.b0(1040831033);
                        c7639sQ5.r(false);
                    } else if (((InterfaceC4780hj0) interfaceC2232Vl3.getValue()) instanceof C4512gj0) {
                        c7639sQ5.b0(-2093890380);
                        c4512gj0 = (C4512gj0) ((InterfaceC4780hj0) interfaceC2232Vl3.getValue());
                        DA2.b(AbstractC5952m63.j(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c4512gj0.a), String.valueOf(c4512gj0.b)}, c7639sQ5), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, 4));
                        c7639sQ5.b0(1040846828);
                        zG = c7639sQ5.g(c4512gj0);
                        objQ = c7639sQ5.Q();
                        if (zG) {
                            obj4 = objQ;
                            if (objQ == c6536oI) {
                                C3931ea0 c3931ea2 = new C3931ea0(c4512gj0, 1);
                                c7639sQ5.l0(c3931ea2);
                                obj4 = c3931ea2;
                            }
                        } else {
                            C3931ea0 c3931ea3 = new C3931ea0(c4512gj0, 1);
                            c7639sQ5.l0(c3931ea3);
                            obj4 = c3931ea3;
                        }
                        c7639sQ5.r(false);
                        AbstractC3341cM1.b((InterfaceC0035Ai0) obj4, d.d(c2527Yh1, 1.0f), AbstractC5386k03.f().k, 0L, 0, 0.0f, null, c7639sQ5, 48, 120);
                        AbstractC6905pf3.c(C0828Hy1.W, null, false, null, null, null, null, null, null, AbstractC3619dP.c, c7639sQ5, 805306374, 510);
                        c7639sQ5.r(false);
                    } else {
                        c8322uy1 = (C8322uy1) obj8;
                        if (c8322uy1.h() > 0) {
                            c7639sQ5.b0(-2093074367);
                            DA2.b(AbstractC5952m63.h(R.plurals.settings_safety_photos_pending, c8322uy1.h(), new Object[]{String.valueOf(c8322uy1.h()), "1500"}, c7639sQ5), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                            AbstractC6905pf3.c(new DV0((Context) obj7, 25), null, false, null, null, null, null, null, null, AbstractC3619dP.d, c7639sQ5, 805306368, 510);
                            c7639sQ5.r(false);
                        } else {
                            c7639sQ5.b0(-2092491443);
                            c7639sQ5.r(false);
                        }
                    }
                    c7639sQ5.b0(1040879674);
                    if (str5 == null) {
                        InterfaceC4780hj0 interfaceC4780hj0 = (InterfaceC4780hj0) interfaceC2232Vl3.getValue();
                        C3976ej0 c3976ej0 = interfaceC4780hj0 instanceof C3976ej0 ? (C3976ej0) interfaceC4780hj0 : null;
                        if (c3976ej0 != null) {
                            DA2.b(AbstractC5952m63.i(AbstractC6885pb3.o(c3976ej0.a), c7639sQ5), null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6536oI2.M(), c7639sQ5, 0, 0, 65530);
                        }
                    }
                    c7639sQ5.r(false);
                    c7639sQ5.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                    return ug2;
                }
                InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                boolean zO = AbstractC8011tn2.o((String) interfaceC6123mk4.getValue());
                InterfaceC6123mk1 interfaceC6123mk5 = this.R;
                boolean z5 = zO && (AbstractC8011tn2.o((String) interfaceC6123mk5.getValue()) ^ true);
                EnumC4567gx enumC4567gx2 = EnumC4567gx.O;
                if (z5) {
                    c7639sQ6.b0(-2015723146);
                    AbstractC2904ai3.a(AbstractC5952m63.j(R.string.settings_core_personal_key_saved_note, new Object[]{(String) interfaceC6123mk5.getValue()}, c7639sQ6), null, enumC4567gx2, c7639sQ6, 384, 2);
                    c7639sQ6.r(false);
                } else {
                    c7639sQ6.b0(-2015499171);
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_personal_key_how, c7639sQ6), null, enumC4567gx2, c7639sQ6, 384, 2);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 6));
                    AbstractC6905pf3.c(new DV0((Context) obj7, 28), null, false, null, null, null, null, null, null, AbstractC7635sP.e, c7639sQ6, 805306368, 510);
                    c7639sQ6.r(false);
                }
                AbstractC6905pf3.c((InterfaceC0035Ai0) obj5, null, false, null, null, null, null, null, null, AbstractC7635sP.f, c7639sQ6, 805306368, 510);
                String str6 = (String) AbstractC6494o8.s(c2527Yh1, 4, c7639sQ6, interfaceC6123mk4);
                c7639sQ6.b0(-757702431);
                Object objQ4 = c7639sQ6.Q();
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj10;
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) interfaceC2232Vl2;
                if (objQ4 == c6536oI) {
                    z2 = false;
                    objQ4 = new G82(interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk7, false ? 1 : 0);
                    c7639sQ6.l0(objQ4);
                } else {
                    z2 = false;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ4;
                c7639sQ6.r(z2);
                c7639sQ6.b0(-757698466);
                String strJ4 = z5 ? AbstractC5952m63.j(R.string.settings_core_personal_key_saved_hint, new Object[]{(String) interfaceC6123mk5.getValue()}, c7639sQ6) : "AQ.…";
                c7639sQ6.r(false);
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj9;
                boolean zBooleanValue4 = ((Boolean) interfaceC6123mk8.getValue()).booleanValue();
                c7639sQ6.b0(-757692516);
                Object objQ5 = c7639sQ6.Q();
                if (objQ5 == c6536oI) {
                    objQ5 = new C9176y82(interfaceC6123mk8, 2);
                    c7639sQ6.l0(objQ5);
                }
                c7639sQ6.r(false);
                AbstractC4510gi3.e(str6, interfaceC0139Bi0, strJ4, zBooleanValue4, (InterfaceC0035Ai0) objQ5, c7639sQ6, 24624);
                C3809e62 c3809e62 = S72.g;
                String str7 = (String) interfaceC6123mk4.getValue();
                c3809e62.getClass();
                String strB = C3809e62.b(str7);
                c7639sQ6.b0(-757678018);
                EnumC4567gx enumC4567gx3 = EnumC4567gx.Q;
                if (strB != null) {
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, 8));
                    AbstractC2904ai3.a(strB, null, enumC4567gx3, c7639sQ6, 384, 2);
                }
                c7639sQ6.r(false);
                float f4 = 10;
                AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, f4));
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.Y, c7639sQ6, 54);
                int i3 = c7639sQ6.P;
                AB1 ab1N2 = c7639sQ6.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ6, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ6.f0();
                if (c7639sQ6.O) {
                    c7639sQ6.m(c4643hD1);
                } else {
                    c7639sQ6.o0();
                }
                Ve3.g(c7639sQ6, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ6, C4962iQ.e, ab1N2);
                MP mp2 = C4962iQ.g;
                if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ6, i3, mp2);
                }
                Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C2);
                AbstractC4510gi3.d(((Boolean) interfaceC6123mk6.getValue()).booleanValue(), strB == null, null, new C1591Ph1((S72) obj11, interfaceC6123mk4, interfaceC6123mk6, interfaceC6123mk5, 7), c7639sQ6, 0, 4);
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj6;
                IH.g(new C1591Ph1((C3639dU) ((WU) obj8), interfaceC6123mk9, interfaceC6123mk7, interfaceC6123mk4, 8), null, !((Boolean) interfaceC6123mk9.getValue()).booleanValue() && (AbstractC8011tn2.o((String) interfaceC6123mk4.getValue()) ^ true), null, null, null, null, null, null, ZF2.m(1735730469, c7639sQ6, new C3698dh(interfaceC6123mk9, 18)), c7639sQ6, 805306368, 506);
                c7639sQ6.r(true);
                InterfaceC0850Ie interfaceC0850Ie = (InterfaceC0850Ie) interfaceC6123mk7.getValue();
                if (interfaceC0850Ie == null) {
                    return ug2;
                }
                AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh1, f4));
                c7639sQ6.b0(-410469032);
                C5453kF0 c5453kF0A = C5989mF0.a(new CG2((Context) c7639sQ6.l(AndroidCompositionLocals_androidKt.b)), interfaceC0850Ie);
                int iC = AbstractC0094Ax.C(c5453kF0A.b);
                if (iC == 0) {
                    enumC4567gx = enumC4567gx2;
                } else if (iC == 1) {
                    enumC4567gx = enumC4567gx3;
                } else {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    enumC4567gx = EnumC4567gx.P;
                }
                c7639sQ6.r(false);
                AbstractC2904ai3.a(c5453kF0A.c, null, enumC4567gx, c7639sQ6, 0, 2);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, S72 s72, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk6) {
        super(3);
        this.W = interfaceC0035Ai0;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.V = context;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.X = s72;
        this.Z = c3639dU;
        this.Y = interfaceC6123mk6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1, Context context, String str, String str2, List list) {
        super(3);
        this.W = str;
        this.X = list;
        this.S = str2;
        this.Q = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.R = interfaceC6123mk3;
        this.U = bu0;
        this.Y = interfaceC6123mk4;
        this.Z = c8322uy1;
        this.V = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, BU0 bu0, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, BU0 bu1) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.W = bu0;
        this.Z = c3639dU;
        this.V = context;
        this.U = interfaceC6123mk5;
        this.X = interfaceC6123mk6;
        this.Y = bu1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, C8322uy1 c8322uy1, BU0 bu0, Context context) {
        super(3);
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
        this.X = interfaceC6123mk7;
        this.Y = c8322uy1;
        this.Z = bu0;
        this.V = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3534d5(String str, GB2 gb2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, G3 g3, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk4, Context context, InterfaceC6123mk1 interfaceC6123mk5) {
        super(3);
        this.W = str;
        this.X = gb2;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.Y = g3;
        this.Z = c3639dU;
        this.T = interfaceC6123mk4;
        this.V = context;
        this.U = interfaceC6123mk5;
    }
}
