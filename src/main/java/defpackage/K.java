package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.WindowManager;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class K extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(Object obj, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:232:0x0672  */
    /* JADX WARN: Code duplicated, block: B:234:0x0675 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0677  */
    /* JADX WARN: Code duplicated, block: B:238:0x067c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0692  */
    /* JADX WARN: Code duplicated, block: B:247:0x069a  */
    /* JADX WARN: Code duplicated, block: B:248:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:250:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:253:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:256:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:260:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:261:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:264:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:266:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:267:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:268:0x0766  */
    /* JADX WARN: Code duplicated, block: B:269:0x0771  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008f A[Catch: all -> 0x0082, LOOP:0: B:13:0x0047->B:30:0x008f, LOOP_END, TryCatch #0 {all -> 0x0082, blocks: (B:6:0x0024, B:8:0x0034, B:10:0x003a, B:13:0x0047, B:15:0x005a, B:17:0x0064, B:19:0x006e, B:21:0x0078, B:26:0x0084, B:27:0x0087, B:30:0x008f, B:40:0x00b4, B:31:0x0092, B:32:0x0098, B:34:0x009e, B:36:0x00a6, B:39:0x00b0), top: B:340:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:343:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0207 A[PHI: r3
  0x0207: PHI (r3v70 oa2) = (r3v68 oa2), (r3v69 oa2) binds: [B:83:0x0205, B:86:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String str;
        ?? r2;
        int i;
        C4605h5 c4605h5;
        int i2;
        int i3;
        int i4;
        int iMax;
        InterfaceC7011q40 interfaceC7011q40;
        int i5;
        C7546s40 c7546s40;
        int i6;
        int iL;
        int i7;
        String str2 = null;
        InterfaceC2077Tz interfaceC2077TzU = null;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    ((L) this.Q).a(0, c7639sQ);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    CC0 cc0 = (CC0) this.Q;
                    if (cc0 != null) {
                        switch (cc0.ordinal()) {
                            case 0:
                                str = "This needs an active Maya licence. Settings → License to activate one.";
                                break;
                            case 1:
                                str = "Answer the age question first — this mode is 18+.";
                                break;
                            case 2:
                                str = "Read the screen that explains what changes, then confirm.";
                                break;
                            case 3:
                                str = "A safety check switched 18+ off. If you are an adult, turn it on again here.";
                                break;
                            case 4:
                                str = "Consent wasn't saved. Turn it on again so the record can be written.";
                                break;
                            case 5:
                                str = "What this mode does has changed. Read it once more and confirm.";
                                break;
                            case 6:
                                str = "Not available on this device.";
                                break;
                            default:
                                throw new C6288nN();
                        }
                        str2 = str;
                    }
                    c7639sQ2.b0(-1956042117);
                    String strI = str2 == null ? AbstractC5952m63.i(R.string.settings_core_adult_not_available, c7639sQ2) : str2;
                    c7639sQ2.r(false);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(c2527Yh1, 0.0f, 420, 1), AbstractC9058xh3.c(0, c7639sQ3, 0, 1));
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i8 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ3, i8, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    EnumC8612w3 enumC8612w3 = EnumC8612w3.P;
                    EnumC8612w3 enumC8612w4 = (EnumC8612w3) this.Q;
                    String strG = enumC8612w4 == enumC8612w3 ? AbstractC7896tN0.g(c7639sQ3, 38919282, R.string.settings_core_adult_terms_rated_intro, c7639sQ3, false) : AbstractC7896tN0.g(c7639sQ3, 38922863, R.string.settings_core_adult_terms_gf_intro, c7639sQ3, false);
                    ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strG, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 14));
                    c7639sQ3.b0(38938744);
                    if (enumC8612w4 == enumC8612w3) {
                        r2 = 0;
                        G83.g(0, c7639sQ3, AbstractC5952m63.j(R.string.settings_core_adult_terms_age_bullet, new Object[]{"18"}, c7639sQ3));
                    } else {
                        r2 = 0;
                    }
                    c7639sQ3.r(r2);
                    G83.g(r2, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_terms_software, c7639sQ3));
                    G83.g(r2, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_terms_not_doctor, c7639sQ3));
                    G83.g(r2, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_terms_memory, c7639sQ3));
                    G83.g(r2, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_terms_switch_off, c7639sQ3));
                    c7639sQ3.r(true);
                }
                return UG2.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                long jLongValue = ((Number) obj2).longValue();
                C4337g5 c4337g5 = (C4337g5) this.Q;
                c4337g5.getClass();
                if (iIntValue != 1 && iIntValue != 2) {
                    i = 3;
                    if (iIntValue == 3) {
                    }
                    c4605h5 = C4605h5.D;
                    if (iIntValue != i) {
                        c4337g5.k0 = Math.max(c4337g5.k0, c4605h5.o);
                    } else if (iIntValue != 4) {
                        c4337g5.k0 = Math.max(c4337g5.k0, c4605h5.p);
                    } else if (iIntValue != 5) {
                        c4337g5.E = Long.MIN_VALUE;
                        c4337g5.F = Long.MIN_VALUE;
                        c4337g5.d();
                        c4337g5.Q = false;
                        c4337g5.S = 0;
                        AbstractC0450Ei.w(c4337g5.W, 0.0f);
                        c4337g5.X = 0;
                        c4337g5.c0 = false;
                        c4337g5.d0.c();
                        c4337g5.e0.c();
                        c4337g5.i0 = 0;
                        c4337g5.h0 = 0;
                        c4337g5.t = Float.NaN;
                        c4337g5.u = Float.NaN;
                        c4337g5.k0 = c4605h5.n;
                        c4337g5.l0 = Long.MIN_VALUE;
                        c4337g5.m0 = 0;
                        c4337g5.j = Float.NaN;
                        c4337g5.k = Float.NaN;
                        c4337g5.l = Float.NaN;
                        c4337g5.J = true;
                        c4337g5.K = -2305843009213693952L;
                        c4337g5.L = 0;
                        c4337g5.M = Long.MIN_VALUE;
                        C7546s40 c7546s41 = c4337g5.v;
                        c7546s41.a(false);
                        c7546s41.t = 0;
                        c7546s41.v = Float.NaN;
                        c7546s41.g = Long.MIN_VALUE;
                        c7546s41.h = 0;
                        c7546s41.n = false;
                        c7546s41.f = 0;
                        AbstractC0450Ei.z(c7546s41.e);
                        AbstractC0450Ei.w(c7546s41.c, -100.0f);
                        AbstractC0450Ei.w(c7546s41.d, -100.0f);
                        c7546s41.m = -2305843009213693952L;
                        AbstractC0450Ei.x(c7546s41.y, 0L);
                        c4337g5.w = 0;
                        c4337g5.x = Float.NaN;
                        c4337g5.y = Float.NaN;
                        AbstractC0450Ei.x(c4337g5.C, Long.MIN_VALUE);
                    } else if (iIntValue == 6) {
                        i2 = c4337g5.O;
                        int i9 = (int) jLongValue;
                        c4337g5.O = i9;
                        c4337g5.h = i9;
                        if (c4605h5.C && i2 != (i5 = c4337g5.O)) {
                            c7546s40 = c4337g5.v;
                            c7546s40.x = i5;
                            if (i2 != i5) {
                                if (Float.isNaN(c7546s40.v)) {
                                    i6 = c7546s40.t;
                                    if (i6 != 0) {
                                        iL = i2 + i6;
                                    }
                                } else {
                                    iL = AbstractC7404rY0.l(c7546s40.v);
                                }
                                i7 = AbstractC9316yf3.i(iL - i5, (-340) - i5, 790 - i5);
                                if (Math.abs(i7) <= 12) {
                                    i7 = 0;
                                }
                                if (i7 != c7546s40.t) {
                                    c7546s40.t = i7;
                                    c7546s40.w++;
                                }
                            }
                            c4337g5.w = c4337g5.v.t;
                        }
                        i3 = c4337g5.O;
                        i4 = c4605h5.j;
                        if (i4 == -2) {
                            iMax = Math.max(0, i3 - c4605h5.i);
                        } else {
                            iMax = Math.max(-1, i4);
                        }
                        if (iMax != c4337g5.P) {
                            c4337g5.P = iMax;
                            interfaceC7011q40 = c4337g5.N;
                            if (interfaceC7011q40 != null) {
                                interfaceC7011q40.b(iMax);
                            }
                        }
                    }
                    return UG2.a;
                }
                i = 3;
                c4337g5.v.a(iIntValue == i);
                c4605h5 = C4605h5.D;
                if (iIntValue != i) {
                    c4337g5.k0 = Math.max(c4337g5.k0, c4605h5.o);
                } else if (iIntValue != 4) {
                    c4337g5.k0 = Math.max(c4337g5.k0, c4605h5.p);
                } else if (iIntValue != 5) {
                    c4337g5.E = Long.MIN_VALUE;
                    c4337g5.F = Long.MIN_VALUE;
                    c4337g5.d();
                    c4337g5.Q = false;
                    c4337g5.S = 0;
                    AbstractC0450Ei.w(c4337g5.W, 0.0f);
                    c4337g5.X = 0;
                    c4337g5.c0 = false;
                    c4337g5.d0.c();
                    c4337g5.e0.c();
                    c4337g5.i0 = 0;
                    c4337g5.h0 = 0;
                    c4337g5.t = Float.NaN;
                    c4337g5.u = Float.NaN;
                    c4337g5.k0 = c4605h5.n;
                    c4337g5.l0 = Long.MIN_VALUE;
                    c4337g5.m0 = 0;
                    c4337g5.j = Float.NaN;
                    c4337g5.k = Float.NaN;
                    c4337g5.l = Float.NaN;
                    c4337g5.J = true;
                    c4337g5.K = -2305843009213693952L;
                    c4337g5.L = 0;
                    c4337g5.M = Long.MIN_VALUE;
                    C7546s40 c7546s42 = c4337g5.v;
                    c7546s42.a(false);
                    c7546s42.t = 0;
                    c7546s42.v = Float.NaN;
                    c7546s42.g = Long.MIN_VALUE;
                    c7546s42.h = 0;
                    c7546s42.n = false;
                    c7546s42.f = 0;
                    AbstractC0450Ei.z(c7546s42.e);
                    AbstractC0450Ei.w(c7546s42.c, -100.0f);
                    AbstractC0450Ei.w(c7546s42.d, -100.0f);
                    c7546s42.m = -2305843009213693952L;
                    AbstractC0450Ei.x(c7546s42.y, 0L);
                    c4337g5.w = 0;
                    c4337g5.x = Float.NaN;
                    c4337g5.y = Float.NaN;
                    AbstractC0450Ei.x(c4337g5.C, Long.MIN_VALUE);
                } else if (iIntValue == 6) {
                    i2 = c4337g5.O;
                    int i10 = (int) jLongValue;
                    c4337g5.O = i10;
                    c4337g5.h = i10;
                    if (c4605h5.C) {
                        c7546s40 = c4337g5.v;
                        c7546s40.x = i5;
                        if (i2 != i5) {
                            if (Float.isNaN(c7546s40.v)) {
                                iL = AbstractC7404rY0.l(c7546s40.v);
                            } else {
                                i6 = c7546s40.t;
                                if (i6 != 0) {
                                    iL = i2 + i6;
                                }
                            }
                            i7 = AbstractC9316yf3.i(iL - i5, (-340) - i5, 790 - i5);
                            if (Math.abs(i7) <= 12) {
                                i7 = 0;
                            }
                            if (i7 != c7546s40.t) {
                                c7546s40.t = i7;
                                c7546s40.w++;
                            }
                        }
                        c4337g5.w = c4337g5.v.t;
                    }
                    i3 = c4337g5.O;
                    i4 = c4605h5.j;
                    if (i4 == -2) {
                        iMax = Math.max(0, i3 - c4605h5.i);
                    } else {
                        iMax = Math.max(-1, i4);
                    }
                    if (iMax != c4337g5.P) {
                        c4337g5.P = iMax;
                        interfaceC7011q40 = c4337g5.N;
                        if (interfaceC7011q40 != null) {
                            interfaceC7011q40.b(iMax);
                        }
                    }
                }
                return UG2.a;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                C8890x5 c8890x5 = (C8890x5) this.Q;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) c8890x5.e;
                if (layoutParams != null) {
                    layoutParams.x += iIntValue2;
                    layoutParams.y += iIntValue3;
                    c8890x5.o();
                }
                return UG2.a;
            case 5:
                return Boolean.valueOf(((C5407k5) this.Q).g(Lf3.j((RectF) obj), Lf3.j((RectF) obj2)));
            case 6:
                Z60 z60 = (Z60) obj;
                Z60 z61 = (Z60) obj2;
                Z60 z62 = Z60.Q;
                return Boolean.valueOf(z60 == z62 && z61 == z62 && !((B80) this.Q).a.e);
            case 7:
                long jLongValue2 = ((Number) obj2).longValue();
                if (AbstractC9419z32.a((InterfaceC8883x32) this.Q, jLongValue2)) {
                    return Long.valueOf(jLongValue2);
                }
                return null;
            case 8:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C5440kC((EnumC4366gB) obj, ((Boolean) obj2).booleanValue(), null), 3);
                return UG2.a;
            case 9:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    AbstractC5307jh3.x((PE) this.Q, c7639sQ4, 8);
                }
                return UG2.a;
            case 10:
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
                InterfaceC3170bi1 interfaceC3170bi1B = (InterfaceC2631Zh1) obj2;
                if (interfaceC3170bi1B instanceof C6032mQ) {
                    InterfaceC0659Gi0 interfaceC0659Gi0 = ((C6032mQ) interfaceC3170bi1B).c;
                    ZF2.d(3, interfaceC0659Gi0);
                    Object obj3 = C2527Yh1.b;
                    C7639sQ c7639sQ5 = (C7639sQ) this.Q;
                    interfaceC3170bi1B = AbstractC3172bi3.b(c7639sQ5, (InterfaceC3170bi1) interfaceC0659Gi0.i(obj3, c7639sQ5, 0));
                }
                return interfaceC3170bi1.k(interfaceC3170bi1B);
            case 11:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c7639sQ6.F()) {
                    throw null;
                }
                c7639sQ6.V();
                return UG2.a;
            case 12:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.settings_safety_docs_delete_body, new Object[]{((File) this.Q).getName()}, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                float fFloatValue = ((Number) obj2).floatValue();
                ((C9489zJ1) obj).a();
                ((C4964iQ1) this.Q).O = fFloatValue;
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    c7639sQ8.b0(-1396306212);
                    String strA = ((R40) this.Q).a();
                    if (AbstractC8011tn2.o(strA)) {
                        strA = AbstractC5952m63.i(R.string.settings_safety_email_sender_placeholder, c7639sQ8);
                    }
                    c7639sQ8.r(false);
                    DA2.b(strA, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else if (((C6613ob) this.Q) != null) {
                    c7639sQ9.b0(1585586705);
                    AbstractC5030if3.b((C6613ob) this.Q, null, d.d(C2527Yh1.b, 1.0f), C6044mT.c, c7639sQ9, 25016, 232);
                    c7639sQ9.r(false);
                } else {
                    c7639sQ9.b0(1585589957);
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_attempts_photo_failed, c7639sQ9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 0, 0, 131070);
                    c7639sQ9.r(false);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC2951au1.f(ZO2.a(((C7238qv0) this.Q).e), "The voice pack is ", " MB. This phone is on mobile data or a metered connection right now, so the download may come out of your data plan."), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(((C0303Cx0) this.Q).a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                return new C2338Wm0(((C2338Wm0) ((InterfaceC0139Bi0) this.Q).k((C8952xJ0) obj)).a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC0937Iz2) this.Q).e(((C1935Sp1) obj2).a);
                return UG2.a;
            case 20:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_mkt_delete_q, new Object[]{((C5625ku) this.Q).b}, c7639sQ12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 0, 0, 131070);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.shell_app_update_ready_title, new Object[]{((C4665hI2) this.Q).b}, c7639sQ13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 0, 0, 131070);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC6079mb1.e("\"", ((J91) this.Q).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return UG2.a;
            case 23:
                long j = ((C3568dC0) obj).a;
                float fH = C5772lS.h(((C5772lS) obj2).a);
                C6343na2 c6343na2 = (C6343na2) this.Q;
                C2658Zo0 c2658Zo0 = new C2658Zo0(fH, j, c6343na2);
                L20 l20 = new L20();
                c2658Zo0.k(l20);
                LinkedHashMap linkedHashMap = l20.a;
                IU0 iu0 = new IU0(linkedHashMap);
                int iOrdinal = ((EnumC6611oa2) ((RY) c6343na2.c.h).getValue()).ordinal();
                EnumC6611oa2 enumC6611oa2 = EnumC6611oa2.O;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    EnumC6611oa2 enumC6611oa3 = EnumC6611oa2.Q;
                    if (linkedHashMap.containsKey(enumC6611oa3)) {
                        enumC6611oa2 = enumC6611oa3;
                    } else {
                        enumC6611oa3 = EnumC6611oa2.P;
                        if (linkedHashMap.containsKey(enumC6611oa3)) {
                            enumC6611oa2 = enumC6611oa3;
                        }
                    }
                }
                return new C5911ly1(iu0, enumC6611oa2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                InterfaceC3024bA interfaceC3024bA = (InterfaceC3024bA) obj;
                C1091Km0 c1091Km0 = (C1091Km0) obj2;
                AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) this.Q;
                if (abstractC0472En1.Z.F()) {
                    C2587Yw1 snapshotObserver = ((C6608oa) KI0.a(abstractC0472En1.Z)).getSnapshotObserver();
                    QU1 qu1 = AbstractC0472En1.u0;
                    snapshotObserver.a(abstractC0472En1, C0880Il1.c0, new TW0(abstractC0472En1, interfaceC3024bA, c1091Km0, 9));
                    abstractC0472En1.r0 = false;
                } else {
                    abstractC0472En1.r0 = true;
                }
                return UG2.a;
            case 25:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(AbstractC7482rp1.e((EnumC8408vH0) this.Q), c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                return UG2.a;
            case 26:
                ((ByteArrayOutputStream) this.Q).write((byte[]) obj, 0, ((Number) obj2).intValue());
                return Boolean.TRUE;
            case 27:
                int iIntValue4 = ((Number) obj).intValue();
                ((Number) obj2).longValue();
                if (iIntValue4 == 5) {
                    C1959Sv1 c1959Sv1 = (C1959Sv1) this.Q;
                    Arrays.fill(c1959Sv1.r, 0.0f);
                    for (boolean[] zArr : c1959Sv1.s) {
                        Arrays.fill(zArr, false);
                    }
                    Arrays.fill(c1959Sv1.t, 0);
                    Arrays.fill(c1959Sv1.w, false);
                    c1959Sv1.C = Long.MIN_VALUE;
                }
                return UG2.a;
            case 28:
                float fFloatValue2 = ((Number) obj2).floatValue();
                Paint paint = (Paint) this.Q;
                paint.setTextSize(fFloatValue2);
                return Float.valueOf(paint.measureText((String) obj));
            default:
                Set set = (Set) obj;
                HO1 ho1 = (HO1) this.Q;
                synchronized (ho1.b) {
                    try {
                        if (((CO1) ho1.r.getValue()).compareTo(CO1.S) >= 0) {
                            C5319jk1 c5319jk1 = ho1.g;
                            if (set instanceof FY1) {
                                C5319jk1 c5319jk2 = ((FY1) set).O;
                                Object[] objArr = c5319jk2.b;
                                long[] jArr = c5319jk2.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i11 = 0;
                                    while (true) {
                                        long j2 = jArr[i11];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                if ((j2 & 255) < 128) {
                                                    Object obj4 = objArr[(i11 << 3) + i13];
                                                    if (!(obj4 instanceof AbstractC4526gm2) || ((AbstractC4526gm2) obj4).c(1)) {
                                                        c5319jk1.a(obj4);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i12 == 8) {
                                                if (i11 != length) {
                                                    i11++;
                                                }
                                            }
                                        } else if (i11 != length) {
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof AbstractC4526gm2) || ((AbstractC4526gm2) obj5).c(1)) {
                                        c5319jk1.a(obj5);
                                    }
                                }
                            }
                            interfaceC2077TzU = ho1.u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (interfaceC2077TzU != null) {
                    interfaceC2077TzU.l(UG2.a);
                }
                return UG2.a;
        }
    }
}
