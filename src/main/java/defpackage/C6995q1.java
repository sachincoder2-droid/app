package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6995q1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6995q1(Context context, int i) {
        super(3);
        this.P = i;
        this.Q = context;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x053d A[Catch: all -> 0x0574, PHI: r0
  0x053d: PHI (r0v49 android.graphics.Typeface) = (r0v48 android.graphics.Typeface), (r0v58 android.graphics.Typeface) binds: [B:113:0x050d, B:131:0x0539] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0574, blocks: (B:102:0x04f1, B:104:0x04f9, B:138:0x0576, B:107:0x0500, B:109:0x0504, B:112:0x0509, B:114:0x050f, B:125:0x052b, B:128:0x0531, B:124:0x0525, B:129:0x0534, B:130:0x0537, B:133:0x053d, B:139:0x057d, B:121:0x051d), top: B:251:0x04f1, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0573  */
    /* JADX WARN: Code duplicated, block: B:21:0x0182  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        Object nu1;
        boolean z;
        int i = 8;
        int i2 = 7;
        int i3 = 11;
        int i4 = 15;
        int i5 = 12;
        int i6 = 5;
        int i7 = 10;
        int i8 = 2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(C2527Yh1.b, AbstractC7156qc1.d, AbstractC7156qc1.c);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i9 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    String strI = AbstractC5952m63.i(R.string.a11y_dont_press_stop, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    C6986pz0 c6986pz0G0 = AbstractC6726p03.g0();
                    String strI2 = AbstractC5952m63.i(R.string.a11y_row_battery_title, c7639sQ);
                    String strI3 = AbstractC5952m63.i(R.string.a11y_row_battery_sub, c7639sQ);
                    Context context = this.Q;
                    AbstractC2904ai3.i(c6986pz0G0, strI2, new E0(context, 1), null, strI3, null, 0L, false, "a11y.battery", c7639sQ, 100663296, 232);
                    C6986pz0 c6986pz0N0 = AbstractC6726p03.n0();
                    String strI4 = AbstractC5952m63.i(R.string.a11y_row_autostart_title, c7639sQ);
                    String strI5 = AbstractC5952m63.i(R.string.a11y_row_autostart_sub, c7639sQ);
                    int i10 = Build.VERSION.SDK_INT;
                    AbstractC2904ai3.i(c6986pz0N0, strI4, new E0(context, i8), null, strI5, null, 0L, i10 >= 33, "a11y.autostart", c7639sQ, 113246208, 104);
                    if (i10 >= 33) {
                        AbstractC2904ai3.i(AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.a11y_row_restricted_title, c7639sQ), new E0(context, 3), null, AbstractC5952m63.i(R.string.a11y_row_restricted_sub, c7639sQ), null, 0L, false, "a11y.restricted", c7639sQ, 113246208, 104);
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_chess_theme_label, c7639sQ2), null, 0L, c7639sQ2, 0);
                    c7639sQ2.b0(1315464482);
                    List listI = AbstractC6820pM.i(Integer.valueOf(R.string.toolsui_chess_theme_wood), Integer.valueOf(R.string.toolsui_chess_theme_green), Integer.valueOf(R.string.toolsui_chess_theme_blue));
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
                    Iterator it = listI.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C7477ro0(AbstractC5952m63.i(((Number) it.next()).intValue(), c7639sQ2), null));
                    }
                    c7639sQ2.r(false);
                    int iH = AbstractC8931xE.c.h();
                    Context context2 = this.Q;
                    AbstractC7956tb3.c(arrayList, iH, new C6742p4(context2, 3), null, null, c7639sQ2, 8, 24);
                    AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_chess_set_label, c7639sQ2), null, 0L, c7639sQ2, 0);
                    c7639sQ2.b0(1315474754);
                    List listI2 = AbstractC6820pM.i(Integer.valueOf(R.string.toolsui_chess_set_3d), Integer.valueOf(R.string.toolsui_chess_set_flat));
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listI2, 10));
                    Iterator it2 = listI2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new C7477ro0(AbstractC5952m63.i(((Number) it2.next()).intValue(), c7639sQ2), null));
                    }
                    c7639sQ2.r(false);
                    AbstractC7956tb3.c(arrayList2, AbstractC8931xE.d.h(), new C6742p4(context2, 4), null, null, c7639sQ2, 8, 24);
                }
                return UG2.a;
            case 2:
                ((Number) obj3).intValue();
                Context context3 = this.Q;
                AbstractC8492vb3.a(new DV0(context3, i2), new DV0(context3, i), null, (C7639sQ) obj2, 0);
                return UG2.a;
            case 3:
                String str = (String) obj;
                String str2 = (String) obj2;
                C3447ck2 c3447ck2 = (C3447ck2) obj3;
                C0673Gl2 c0673Gl2 = C0673Gl2.a;
                Context context4 = this.Q;
                C2432Xj2 c2432Xj2 = C0673Gl2.b;
                if (c2432Xj2 == null) {
                    c2432Xj2 = new C2432Xj2(context4);
                    C0673Gl2.b = c2432Xj2;
                }
                c2432Xj2.c(str, "hunter-ondevice", str2, c3447ck2);
                return UG2.a;
            case 4:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q.getPackageManager().canRequestPackageInstalls() ? R.string.toolsui_term_get_install : R.string.toolsui_term_get_allow, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65534);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    EnumC2025Tm enumC2025Tm = (EnumC2025Tm) AbstractC7282r5.a.getValue();
                    Context context5 = this.Q;
                    AbstractC7282r5.a(context5);
                    float f = 10;
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(f), AbstractC8255ui.g(f), 0, 0, null, ZF2.m(971845209, c7639sQ4, new C3562dA2(1, enumC2025Tm, context5)), c7639sQ4, 1573296, 57);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    int i11 = 0;
                    for (Object obj4 : AbstractC8227uc1.a) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        F91 f91 = (F91) obj4;
                        c7639sQ5.b0(1970392849);
                        if (i11 > 0) {
                            AbstractC4857i13.a(c7639sQ5, d.f(C2527Yh1.b, AbstractC7156qc1.b));
                        }
                        c7639sQ5.r(false);
                        String str3 = f91.a;
                        C4506gi c4506gi = C4506gi.a;
                        AbstractC3137bb3.k(f91, AbstractC2894ag3.b(str3, C4506gi.c().a), new C7038q92(i3, this.Q, f91), c7639sQ5, 0);
                        i11 = i12;
                    }
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C0443Eg0 c0443Eg0 = C0443Eg0.a;
                    C5954m70 c5954m70 = EnumC4319g11.a0;
                    ArrayList<EnumC4319g11> arrayList3 = new ArrayList();
                    for (Object obj5 : c5954m70) {
                        EnumC4319g11 enumC4319g11 = (EnumC4319g11) obj5;
                        synchronized (C0443Eg0.a) {
                            try {
                                HashMap map = C0443Eg0.d;
                                Object objValueOf = map.get(enumC4319g11);
                                if (objValueOf == null) {
                                    if (enumC4319g11 != EnumC4319g11.V && enumC4319g11 != EnumC4319g11.U && enumC4319g11 != EnumC4319g11.T) {
                                        Typeface typefaceA = C0443Eg0.a(enumC4319g11);
                                        if (typefaceA == null) {
                                            int iOrdinal = enumC4319g11.ordinal();
                                            if (iOrdinal == 3) {
                                                typefaceA = Typeface.SERIF;
                                            } else if (iOrdinal == 4) {
                                                typefaceA = Typeface.MONOSPACE;
                                            } else if (iOrdinal != i6) {
                                                typefaceA = null;
                                            } else {
                                                try {
                                                    nu1 = Typeface.create("cursive", 0);
                                                } catch (Throwable th) {
                                                    nu1 = new NU1(th);
                                                }
                                                if (nu1 instanceof NU1) {
                                                    nu1 = null;
                                                }
                                                typefaceA = (Typeface) nu1;
                                            }
                                            if (typefaceA != null) {
                                                C0443Eg0 c0443Eg1 = C0443Eg0.a;
                                                Paint paint = new Paint(1);
                                                paint.setTextSize(48.0f);
                                                paint.setTypeface(typefaceA);
                                                float fMeasureText = paint.measureText("Maya illiWW 0123");
                                                Typeface typeface = Typeface.DEFAULT;
                                                Paint paint2 = new Paint(1);
                                                paint2.setTextSize(48.0f);
                                                paint2.setTypeface(typeface);
                                                z = Math.abs(fMeasureText - paint2.measureText("Maya illiWW 0123")) > 0.01f;
                                            }
                                            break;
                                        } else {
                                            C0443Eg0 c0443Eg2 = C0443Eg0.a;
                                            Paint paint3 = new Paint(1);
                                            paint3.setTextSize(48.0f);
                                            paint3.setTypeface(typefaceA);
                                            float fMeasureText2 = paint3.measureText("Maya illiWW 0123");
                                            Typeface typeface2 = Typeface.DEFAULT;
                                            Paint paint4 = new Paint(1);
                                            paint4.setTextSize(48.0f);
                                            paint4.setTypeface(typeface2);
                                            if (Math.abs(fMeasureText2 - paint4.measureText("Maya illiWW 0123")) > 0.01f) {
                                            }
                                        }
                                    }
                                    objValueOf = Boolean.valueOf(z);
                                    map.put(enumC4319g11, objValueOf);
                                }
                                zBooleanValue = ((Boolean) objValueOf).booleanValue();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (zBooleanValue) {
                            arrayList3.add(obj5);
                        }
                        i6 = 5;
                    }
                    Context context6 = this.Q;
                    for (EnumC4319g11 enumC4319g12 : arrayList3) {
                        String strI6 = AbstractC5952m63.i(enumC4319g12.P, c7639sQ6);
                        C4506gi c4506gi2 = C4506gi.a;
                        AbstractC3137bb3.i(strI6, ((EnumC4319g11) C4506gi.c.getValue()) == enumC4319g12, new C7038q92(i5, context6, enumC4319g12), c7639sQ6, 0);
                    }
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    for (EnumC7691sc1 enumC7691sc1 : EnumC7691sc1.V) {
                        String strI7 = AbstractC5952m63.i(enumC7691sc1.R, c7639sQ7);
                        C4506gi c4506gi3 = C4506gi.a;
                        AbstractC3137bb3.i(strI7, C4506gi.e() == enumC7691sc1, new C7038q92(13, this.Q, enumC7691sc1), c7639sQ7, 0);
                    }
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    AbstractC2904ai3.b(0, 2, c7639sQ8, null, AbstractC5952m63.i(R.string.settings_core_theme_typeface, c7639sQ8));
                    Ki3 ki3 = AbstractC8255ui.a;
                    float f2 = AbstractC7156qc1.b;
                    C7184qi c7184qiG = AbstractC8255ui.g(f2);
                    Context context7 = this.Q;
                    AbstractC3956ef0.a(null, c7184qiG, null, 0, 0, null, ZF2.m(709848401, c7639sQ8, new C6995q1(context7, i2)), c7639sQ8, 1572912, 61);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f3 = AbstractC7156qc1.a;
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh1, f3));
                    C4506gi c4506gi4 = C4506gi.a;
                    String strI8 = AbstractC5952m63.i(((EnumC4319g11) C4506gi.c.getValue()).Q, c7639sQ8);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi4.a();
                    DA2.b(strI8, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ8, 0, 0, 65530);
                    AbstractC2904ai3.f(null, c7639sQ8, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ8, null, AbstractC5952m63.i(R.string.settings_core_theme_size, c7639sQ8));
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(f2), null, 0, 0, null, ZF2.m(-108354694, c7639sQ8, new C6995q1(context7, i)), c7639sQ8, 1572912, 61);
                    String strH = AbstractC7896tN0.h(c2527Yh1, f3, c7639sQ8, R.string.settings_core_theme_phone_font_note, c7639sQ8);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi4.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ8, 0, 0, 65530);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    for (EnumC7423rc1 enumC7423rc1 : EnumC7423rc1.X) {
                        String strI9 = AbstractC5952m63.i(enumC7423rc1.P, c7639sQ9);
                        C4506gi c4506gi5 = C4506gi.a;
                        AbstractC3137bb3.i(strI9, C4506gi.d() == enumC7423rc1, new C7038q92(14, this.Q, enumC7423rc1), c7639sQ9, 0);
                    }
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    for (EnumC3516d11 enumC3516d11 : EnumC3516d11.U) {
                        String strI10 = AbstractC5952m63.i(enumC3516d11.Q, c7639sQ10);
                        C4506gi c4506gi6 = C4506gi.a;
                        AbstractC3137bb3.i(strI10, C4506gi.b() == enumC3516d11, new C7038q92(i4, this.Q, enumC3516d11), c7639sQ10, 0);
                    }
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    AbstractC2904ai3.b(0, 2, c7639sQ11, null, AbstractC5952m63.i(R.string.settings_core_theme_style, c7639sQ11));
                    Ki3 ki4 = AbstractC8255ui.a;
                    float f4 = AbstractC7156qc1.b;
                    C7184qi c7184qiG2 = AbstractC8255ui.g(f4);
                    Context context8 = this.Q;
                    AbstractC3956ef0.a(null, c7184qiG2, null, 0, 0, null, ZF2.m(1433138834, c7639sQ11, new C6995q1(context8, i7)), c7639sQ11, 1572912, 61);
                    AbstractC4857i13.a(c7639sQ11, d.f(C2527Yh1.b, AbstractC7156qc1.a));
                    C4506gi c4506gi7 = C4506gi.a;
                    String strI11 = AbstractC5952m63.i(C4506gi.d().Q, c7639sQ11);
                    ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi7.a();
                    DA2.b(strI11, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ11, 0, 0, 65530);
                    AbstractC2904ai3.f(null, c7639sQ11, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ11, null, AbstractC5952m63.i(R.string.settings_core_theme_corners, c7639sQ11));
                    AbstractC3956ef0.a(null, AbstractC8255ui.g(f4), null, 0, 0, null, ZF2.m(614935739, c7639sQ11, new C6995q1(context8, i3)), c7639sQ11, 1572912, 61);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    AbstractC3137bb3.n(0, c7639sQ12);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, AbstractC7156qc1.e));
                    C6986pz0 c6986pz0U0 = AbstractC6726p03.u0();
                    String strI12 = AbstractC5952m63.i(R.string.shell_agents_pick_title, c7639sQ12);
                    Context context9 = this.Q;
                    AbstractC2904ai3.j(c6986pz0U0, strI12, null, null, 0L, null, false, "theme.helper_emoji", ZF2.m(-1736771426, c7639sQ12, new C6995q1(context9, i6)), c7639sQ12, 113246208, 124);
                    float f5 = AbstractC7156qc1.d;
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                    AbstractC2904ai3.j(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_theme_title, c7639sQ12), null, AbstractC5952m63.i(R.string.settings_core_theme_sub, c7639sQ12), 0L, null, false, "theme.colours", ZF2.m(-243846891, c7639sQ12, new C6995q1(context9, 6)), c7639sQ12, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                    AbstractC2904ai3.j(P53.a(), AbstractC5952m63.i(R.string.settings_core_theme_text_title, c7639sQ12), null, AbstractC5952m63.i(R.string.settings_core_theme_text_sub, c7639sQ12), 0L, null, false, "theme.text", ZF2.m(479443542, c7639sQ12, new C6995q1(context9, 9)), c7639sQ12, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                    AbstractC2904ai3.j(Jg3.f(), AbstractC5952m63.i(R.string.settings_core_theme_surfaces_title, c7639sQ12), null, AbstractC5952m63.i(R.string.settings_core_theme_surfaces_sub, c7639sQ12), 0L, null, false, "theme.surfaces", ZF2.m(1202733975, c7639sQ12, new C6995q1(context9, i5)), c7639sQ12, 113246208, 116);
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                    c7639sQ12.b0(-1464063977);
                    C4506gi c4506gi8 = C4506gi.a;
                    if (AbstractC2894ag3.b(C4506gi.c().a, AbstractC8227uc1.b.a)) {
                        EnumC4319g11 enumC4319g13 = (EnumC4319g11) C4506gi.c.getValue();
                        EnumC4319g11.R.getClass();
                        if (enumC4319g13 == EnumC4319g11.S) {
                            EnumC7691sc1 enumC7691sc1E = C4506gi.e();
                            EnumC7691sc1.S.getClass();
                            if (enumC7691sc1E == EnumC7691sc1.T) {
                                EnumC3516d11 enumC3516d11B = C4506gi.b();
                                EnumC3516d11.R.getClass();
                                if (enumC3516d11B == EnumC3516d11.S) {
                                    EnumC7423rc1 enumC7423rc1D = C4506gi.d();
                                    EnumC7423rc1.R.getClass();
                                    if (enumC7423rc1D != EnumC7423rc1.S) {
                                        AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_core_theme_reset, c7639sQ12), new C3557d92(context9, i4), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ12, 384, 56);
                                        AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                                    }
                                } else {
                                    AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_core_theme_reset, c7639sQ12), new C3557d92(context9, i4), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ12, 384, 56);
                                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                                }
                            } else {
                                AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_core_theme_reset, c7639sQ12), new C3557d92(context9, i4), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ12, 384, 56);
                                AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                            }
                        } else {
                            AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_core_theme_reset, c7639sQ12), new C3557d92(context9, i4), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ12, 384, 56);
                            AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                        }
                    } else {
                        AbstractC3248c11.c(AbstractC5952m63.i(R.string.settings_core_theme_reset, c7639sQ12), new C3557d92(context9, i4), d.d(c2527Yh2, 1.0f), null, false, 0L, c7639sQ12, 384, 56);
                        AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, f5));
                    }
                    c7639sQ12.r(false);
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_theme_orb_note, c7639sQ12), null, EnumC4567gx.O, c7639sQ12, 384, 2);
                    AbstractC4857i13.a(c7639sQ12, d.f(c2527Yh2, AbstractC7156qc1.f));
                }
                return UG2.a;
        }
    }
}
