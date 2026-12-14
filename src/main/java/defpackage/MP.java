package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class MP extends HH0 implements InterfaceC0555Fi0 {
    public static final MP Q = new MP(2, 0);
    public static final MP R = new MP(2, 1);
    public static final MP S = new MP(2, 2);
    public static final MP T = new MP(2, 3);
    public static final MP U = new MP(2, 4);
    public static final MP V = new MP(2, 5);
    public static final MP W = new MP(2, 6);
    public static final MP X = new MP(2, 7);
    public static final MP Y = new MP(2, 8);
    public static final MP Z = new MP(2, 9);
    public static final MP a0 = new MP(2, 10);
    public static final MP b0 = new MP(2, 11);
    public static final MP c0 = new MP(2, 12);
    public static final MP d0 = new MP(2, 13);
    public static final MP e0 = new MP(2, 14);
    public static final MP f0 = new MP(2, 15);
    public static final MP g0 = new MP(2, 16);
    public static final MP h0 = new MP(2, 17);
    public static final MP i0 = new MP(2, 18);
    public static final MP j0 = new MP(2, 19);
    public static final MP k0 = new MP(2, 20);
    public static final MP l0 = new MP(2, 21);
    public static final MP m0 = new MP(2, 22);
    public static final MP n0 = new MP(2, 23);
    public static final MP o0 = new MP(2, 24);
    public static final MP p0 = new MP(2, 25);
    public static final MP q0 = new MP(2, 26);
    public static final MP r0 = new MP(2, 27);
    public static final MP s0 = new MP(2, 28);
    public static final MP t0 = new MP(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MP(int i, int i2) {
        super(i);
        this.P = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [ai1] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r8v10, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UM um;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_picker_title, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_picker_search, c7639sQ3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131070);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_voice_enroll_name_hint, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C6986pz0 c6986pz0B = AbstractC6726p03.B();
                    String strI = AbstractC5952m63.i(R.string.settings_safety_common_remove, c7639sQ5);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B, strI, null, C4506gi.c().q, c7639sQ5, 0, 4);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_wagroups_group_name_hint, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    C6986pz0 c6986pz0A = P53.a();
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_common_edit, c7639sQ7);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0A, strI2, null, C4506gi.c().q, c7639sQ7, 0, 4);
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C6986pz0 c6986pz0B2 = AbstractC6726p03.B();
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_common_delete, c7639sQ8);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0B2, strI3, null, C4506gi.c().q, c7639sQ8, 0, 4);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b("daily production report", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 6, 0, 131070);
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b("Daily Report {date}\nShift: {shift}\nProduction: {production} MT\nRemarks: {remarks}", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 6, 0, 131070);
                }
                return ug2;
            case 10:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    C6986pz0 c6986pz0B3 = AbstractC7986th3.a;
                    if (c6986pz0B3 == null) {
                        C6450nz0 c6450nz0 = new C6450nz0("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = ZJ2.a;
                        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1G = AbstractC3708dj.g(19.0f, 6.41f, 17.59f, 5.0f);
                        c0724Gy1G.g(12.0f, 10.59f);
                        c0724Gy1G.g(6.41f, 5.0f);
                        c0724Gy1G.g(5.0f, 6.41f);
                        c0724Gy1G.g(10.59f, 12.0f);
                        c0724Gy1G.g(5.0f, 17.59f);
                        c0724Gy1G.g(6.41f, 19.0f);
                        c0724Gy1G.g(12.0f, 13.41f);
                        c0724Gy1G.g(17.59f, 19.0f);
                        c0724Gy1G.g(19.0f, 17.59f);
                        c0724Gy1G.g(13.41f, 12.0f);
                        c0724Gy1G.b();
                        C6450nz0.a(c6450nz0, c0724Gy1G.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B3 = c6450nz0.b();
                        AbstractC7986th3.a = c6986pz0B3;
                    }
                    AbstractC3760dw0.a(c6986pz0B3, AbstractC5952m63.i(R.string.shell_study_close, c7639sQ11), null, AbstractC8462vU2.c, c7639sQ11, 3072, 4);
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                }
                return ug2;
            case 12:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_yaad_edit_title, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_yaad_delete_title, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_yaad_delete_title, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                ((InterfaceC5228jQ) obj).getClass();
                return ug2;
            case 16:
                ((HI0) ((InterfaceC5228jQ) obj)).a0((InterfaceC2611Zc1) obj2);
                return ug2;
            case TYPE_SINT32_VALUE:
                ((HI0) ((InterfaceC5228jQ) obj)).b0((InterfaceC3170bi1) obj2);
                return ug2;
            case TYPE_SINT64_VALUE:
                AQ aq = (AQ) obj2;
                HI0 hi0 = (HI0) ((InterfaceC5228jQ) obj);
                hi0.i0 = aq;
                C7204qm2 c7204qm2 = CQ.f;
                C9457zB1 c9457zB1 = (C9457zB1) aq;
                c9457zB1.getClass();
                hi0.X((GY) AbstractC4510gi3.o(c9457zB1, c7204qm2));
                hi0.Y((EnumC8144uI0) AbstractC4510gi3.o(c9457zB1, CQ.l));
                hi0.c0((JL2) AbstractC4510gi3.o(c9457zB1, CQ.q));
                AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) hi0.k0.f;
                if ((abstractC2902ai1.R & 32768) != 0) {
                    while (abstractC2902ai1 != null) {
                        if ((abstractC2902ai1.Q & 32768) != 0) {
                            ?? B = abstractC2902ai1;
                            ?? c8266uk1 = 0;
                            while (B != 0) {
                                if (B instanceof InterfaceC9247yQ) {
                                    AbstractC2902ai1 abstractC2902ai2 = ((AbstractC2902ai1) ((InterfaceC9247yQ) B)).O;
                                    if (abstractC2902ai2.a0) {
                                        AbstractC0576Fn1.d(abstractC2902ai2);
                                    } else {
                                        abstractC2902ai2.X = true;
                                    }
                                } else if ((B.Q & 32768) != 0 && (B instanceof AbstractC5260jY)) {
                                    AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) B).c0;
                                    int i2 = 0;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                    while (abstractC2902ai3 != null) {
                                        if ((abstractC2902ai3.Q & 32768) != 0) {
                                            i2++;
                                            c8266uk1 = c8266uk1;
                                            if (i2 == 1) {
                                                B = abstractC2902ai3;
                                            } else {
                                                if (c8266uk1 == 0) {
                                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (B != 0) {
                                                    c8266uk1.c(B);
                                                    B = 0;
                                                }
                                                c8266uk1.c(abstractC2902ai3);
                                            }
                                        }
                                        abstractC2902ai3 = abstractC2902ai3.T;
                                        B = B;
                                        c8266uk1 = c8266uk1;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = S03.b(c8266uk1);
                            }
                        }
                        if ((abstractC2902ai1.R & 32768) != 0) {
                            abstractC2902ai1 = abstractC2902ai1.T;
                        }
                    }
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                NU nu = (NU) obj2;
                PU puF0 = ((PU) obj).f0(nu.getKey());
                O50 o50 = O50.O;
                if (puF0 == o50) {
                    return nu;
                }
                Ki3 ki3 = Ki3.S;
                InterfaceC4978iU interfaceC4978iU = (InterfaceC4978iU) puF0.N(ki3);
                if (interfaceC4978iU == null) {
                    um = new UM(puF0, nu);
                } else {
                    PU puF1 = puF0.f0(ki3);
                    if (puF1 == o50) {
                        return new UM(nu, interfaceC4978iU);
                    }
                    um = new UM(new UM(puF1, nu), interfaceC4978iU);
                }
                return um;
            case 20:
                return ((PU) obj).H((NU) obj2);
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 22:
                return 0;
            case 23:
                C0232Cf1 c0232Cf1 = (C0232Cf1) obj;
                Throwable cancellationException = (Throwable) obj2;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ((C4682hN) c0232Cf1.b).v0(cancellationException);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return (EnumC5666l30) ((C9126xy1) ((C5398k30) obj2).a.g).getValue();
            case 25:
                long jLongValue = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                C2544Yl2 c2544Yl2 = AbstractC6078mb0.i;
                C3936eb0 c3936eb0 = new C3936eb0(jLongValue, 246892L);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c3936eb0);
                return ug2;
            case 26:
                return Boolean.valueOf(AbstractC2894ag3.b(obj, obj2));
            case 27:
                return Float.valueOf(((C7963td0) obj2).a);
            case 28:
                ((Number) obj2).intValue();
                return new C2338Wm0(AbstractC3702dh3.a(1));
            default:
                DJ0 dj0 = (DJ0) obj2;
                return AbstractC6820pM.i(Integer.valueOf(dj0.b.a()), Integer.valueOf(dj0.b.b()));
        }
    }
}
