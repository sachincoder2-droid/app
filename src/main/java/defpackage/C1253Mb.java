package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1253Mb extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1253Mb(Object obj, int i) {
        super(4);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x0208  */
    /* JADX WARN: Code duplicated, block: B:116:0x020e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0229  */
    /* JADX WARN: Code duplicated, block: B:122:0x0232  */
    /* JADX WARN: Code duplicated, block: B:125:0x0237  */
    /* JADX WARN: Code duplicated, block: B:127:0x023b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x025f  */
    /* JADX WARN: Code duplicated, block: B:131:0x026b  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:167:0x035e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0366  */
    /* JADX WARN: Code duplicated, block: B:170:0x0368  */
    /* JADX WARN: Code duplicated, block: B:173:0x0371  */
    /* JADX WARN: Code duplicated, block: B:176:0x037d  */
    /* JADX WARN: Code duplicated, block: B:177:0x037f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:206:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x02c3, please report this as an issue */
    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        AO2 ao2;
        long j;
        C6137mo c6137mo;
        boolean z;
        String string;
        C6137mo c6137mo2;
        String str;
        String str2;
        int iC;
        String str3;
        LS1 ls1;
        Object nu1;
        EnumC2929ap enumC2929ap;
        Object nu2;
        String string2;
        ReentrantLock reentrantLock;
        boolean z2 = false;
        switch (this.P) {
            case 0:
                int i = ((C1378Ng0) obj3).a;
                int i2 = ((C1482Og0) obj4).a;
                C1357Nb c1357Nb = (C1357Nb) this.Q;
                InterfaceC5995mG2 interfaceC5995mG2B = ((C7710sg0) c1357Nb.e).b((AbstractC7442rg0) obj, (C1794Rg0) obj2, i, i2);
                if (interfaceC5995mG2B instanceof C5727lG2) {
                    return (Typeface) ((C5727lG2) interfaceC5995mG2B).O;
                }
                C2231Vl1 c2231Vl1 = new C2231Vl1(interfaceC5995mG2B, c1357Nb.j);
                c1357Nb.j = c2231Vl1;
                return (Typeface) c2231Vl1.R;
            case 1:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                ((InterfaceC2036To2) this.Q).d(new C9055xh0(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            case 2:
                ((Number) obj4).intValue();
                We3.a((WM0) this.Q, (C7639sQ) obj3, 8);
                return UG2.a;
            case 3:
                GD0 gd0 = MayaForegroundService.T5;
                C5503kR2 c5503kR2 = (C5503kR2) ((MayaForegroundService) this.Q).A5.getValue();
                c5503kR2.getClass();
                AbstractC5030if3.f(c5503kR2.b, AbstractC5651l00.b, 0, new C4701hR2(c5503kR2, (String) obj, (String) obj2, (String) obj3, (String) obj4, null), 2);
                return UG2.a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj2;
                long jA = ((C1935Sp1) obj3).a;
                S22 s22 = (S22) obj4;
                long jS = interfaceC7876tI0.S();
                float fE = (int) (jS >> 32);
                float f = (int) (jS & 4294967295L);
                float fE2 = C1935Sp1.e(jA);
                if (0.0f > fE2 || fE2 > fE) {
                    if (C1935Sp1.e(jA) < 0.0f) {
                        fE = 0.0f;
                    } else if (C1935Sp1.e(jA) <= fE) {
                        fE = C1935Sp1.e(jA);
                    }
                    if (C1935Sp1.f(jA) < 0.0f) {
                        f = 0.0f;
                    } else if (C1935Sp1.f(jA) <= f) {
                        f = C1935Sp1.f(jA);
                    }
                    jA = R73.a(fE, f);
                } else {
                    float f2 = C1935Sp1.f(jA);
                    if (0.0f > f2 || f2 > f) {
                        if (C1935Sp1.e(jA) < 0.0f) {
                            fE = 0.0f;
                        } else if (C1935Sp1.e(jA) <= fE) {
                            fE = C1935Sp1.e(jA);
                        }
                        if (C1935Sp1.f(jA) < 0.0f) {
                            f = 0.0f;
                        } else if (C1935Sp1.f(jA) <= f) {
                            f = C1935Sp1.f(jA);
                        }
                        jA = R73.a(fE, f);
                    }
                }
                C7811t32 c7811t32 = (C7811t32) this.Q;
                long jA2 = C7811t32.a(c7811t32, interfaceC7876tI0, jA);
                if (R73.g(jA2)) {
                    c7811t32.l(zBooleanValue);
                    c7811t32.r = null;
                    c7811t32.o(jA2, 9205357640488583168L, false, s22);
                    c7811t32.h.b();
                    c7811t32.s = false;
                    c7811t32.p();
                }
                return UG2.a;
            default:
                int iIntValue = ((Number) obj).intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                String str4 = (String) obj3;
                C3464cp c3464cp = (C3464cp) obj4;
                AO2 ao3 = (AO2) this.Q;
                if (ao3.l0(250L)) {
                    try {
                        YM ym = ao3.r2;
                        if (ym == null) {
                            reentrantLock = ao3.J3;
                        } else if (ao3.f4 != 3 || ao3.O3) {
                            ao3.J3.unlock();
                            z2 = false;
                        } else {
                            long jP0 = ao3.P0();
                            ao2 = ao3;
                            try {
                                C6137mo c6137moB = ym.b(iIntValue, zBooleanValue2, str4, jP0, c3464cp);
                                if (c6137moB.Q == 1) {
                                    reentrantLock = ao2.J3;
                                } else {
                                    InterfaceC0035Ai0 interfaceC0035Ai0 = ao2.s2;
                                    ao2.s2 = null;
                                    long jNanoTime = (System.nanoTime() - ao2.N3) / 1000000;
                                    ao2.J3.unlock();
                                    C6405no c6405no = (C6405no) c6137moB.R;
                                    if (c6137moB.Q == 2 && zBooleanValue2) {
                                        j = jP0;
                                        if (ao2.g0(j, str4)) {
                                            if (c6405no == null) {
                                                string2 = "";
                                            } else {
                                                StringBuilder sbL = AbstractC1329Mu.l(" class=", c6405no.b, AbstractC3708dj.b(c6405no.a), " words=", " left_ms=");
                                                sbL.append(j);
                                                string2 = sbL.toString();
                                            }
                                            String strB = AbstractC2951au1.b(ao2.e4);
                                            StringBuilder sbL2 = AbstractC0094Ax.l("BARGE words kept=true commit_ms=", jNanoTime, string2, " then=resume why=own_voice by=");
                                            sbL2.append(strB);
                                            AO2.N0(sbL2.toString());
                                            LS1 ls2 = AbstractC3999ep.a;
                                            if (iIntValue > 0) {
                                                AbstractC3999ep.d = iIntValue;
                                                LS1 ls3 = AbstractC3999ep.a;
                                                if (ls3 != null) {
                                                    ((C1954Su0) ls3.O).r = "own_voice";
                                                    ((C1954Su0) ls3.O).q = iIntValue;
                                                }
                                            }
                                            int i3 = c6405no != null ? c6405no.b : 0;
                                            String strB2 = AbstractC2951au1.b(ao2.e4);
                                            StringBuilder sb = new StringBuilder(" words=");
                                            sb.append(i3);
                                            sb.append(" left_ms=");
                                            sb.append(j);
                                            AO2.D0(ao2, "own_voice", NK.h(sb, " by=", strB2), false, 4);
                                        }
                                        z2 = true;
                                    } else {
                                        j = jP0;
                                    }
                                    if (c6137moB.Q == 2 && zBooleanValue2) {
                                        Future future = ao2.T1;
                                        EnumC2929ap enumC2929apU = EnumC2929ap.SKIP;
                                        if (future == null || ao2.R1 != iIntValue) {
                                            c6137mo = c6137moB;
                                        } else {
                                            try {
                                                c6137mo = c6137moB;
                                                try {
                                                    nu2 = (EnumC2929ap) future.get(2500L, TimeUnit.MILLISECONDS);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    nu2 = new NU1(th);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c6137mo = c6137moB;
                                            }
                                            if (nu2 instanceof NU1) {
                                                nu2 = null;
                                            }
                                            enumC2929ap = (EnumC2929ap) nu2;
                                            if (enumC2929ap == null || enumC2929ap == enumC2929apU) {
                                            }
                                            z = enumC2929ap == EnumC2929ap.OTHER;
                                            if (c6405no == null) {
                                                string = "";
                                            } else {
                                                StringBuilder sbL3 = AbstractC1329Mu.l(" class=", c6405no.b, AbstractC3708dj.b(c6405no.a), " words=", " left_ms=");
                                                sbL3.append(j);
                                                string = sbL3.toString();
                                            }
                                            c6137mo2 = c6137mo;
                                            if (c6137mo2.Q == 2 || z) {
                                                str = "resume";
                                            } else {
                                                str = "cut";
                                            }
                                            if (z) {
                                                str2 = "other_voice";
                                            } else {
                                                str2 = (String) c6137mo2.S;
                                            }
                                            StringBuilder sb2 = new StringBuilder("BARGE words kept=");
                                            sb2.append(zBooleanValue2);
                                            sb2.append(" commit_ms=");
                                            sb2.append(jNanoTime);
                                            AbstractC0707Gu0.p(sb2, string, " then=", str, " why=");
                                            sb2.append(str2);
                                            AO2.N0(sb2.toString());
                                            if (z) {
                                                LS1 ls4 = AbstractC3999ep.a;
                                                AbstractC3999ep.c = iIntValue;
                                                if (iIntValue > 0 && (ls1 = AbstractC3999ep.a) != null) {
                                                    ((C1954Su0) ls1.O).r = "resumed";
                                                    ((C1954Su0) ls1.O).q = iIntValue;
                                                }
                                                AO2.D0(ao2, "other_voice", null, false, 6);
                                                z2 = true;
                                            } else {
                                                iC = AbstractC0094Ax.C(c6137mo2.Q);
                                                if (iC == 1) {
                                                    if (ao2.M2) {
                                                        synchronized (ao2.s1) {
                                                            ao2.s1.k++;
                                                        }
                                                        if (c6405no == null) {
                                                            str3 = "";
                                                        } else {
                                                            str3 = " class=" + AbstractC3708dj.b(c6405no.a) + " words=" + c6405no.b;
                                                        }
                                                        StringBuilder sbM = AbstractC0094Ax.m("BARGE listen cut by=final", str3, " left_ms=", j);
                                                        sbM.append(" listen_ms=");
                                                        sbM.append(jNanoTime);
                                                        AO2.N0(sbM.toString());
                                                    }
                                                    ao2.J0(interfaceC0035Ai0);
                                                } else if (iC == 2) {
                                                    if (!c6137mo2.P && c6405no != null) {
                                                        StringBuilder sbK = AbstractC0094Ax.k(" words=", c6405no.b, " class=", AbstractC3708dj.b(c6405no.a), " left_ms=");
                                                        sbK.append(j);
                                                        AO2.D0(ao2, "backchannel", sbK.toString(), false, 4);
                                                    } else if (AbstractC2894ag3.b((String) c6137mo2.S, "noise")) {
                                                        long j2 = c3464cp.a;
                                                        int i4 = c3464cp.c;
                                                        String str5 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3464cp.b)}, 1));
                                                        StringBuilder sb3 = new StringBuilder(" speech_ms=");
                                                        sb3.append(j2);
                                                        sb3.append(" chars=");
                                                        sb3.append(i4);
                                                        AO2.D0(ao2, "noise", NK.h(sb3, " conf=", str5), false, 4);
                                                    } else {
                                                        AO2.D0(ao2, "no_words", null, false, 6);
                                                    }
                                                }
                                                z2 = c6137mo2.P;
                                            }
                                        }
                                        if (ao2.M2) {
                                            AO2.N0("BARGE speaker verdict=skip why=listen");
                                        } else {
                                            byte[] bArr = c3464cp.d;
                                            try {
                                                C9238yN2 c9238yN2 = C9238yN2.a;
                                                nu1 = Boolean.valueOf(C9238yN2.F() && C9238yN2.y());
                                            } catch (Throwable th3) {
                                                nu1 = new NU1(th3);
                                            }
                                            Object obj5 = Boolean.FALSE;
                                            if (nu1 instanceof NU1) {
                                                nu1 = obj5;
                                            }
                                            boolean zBooleanValue3 = ((Boolean) nu1).booleanValue();
                                            if (bArr == null || !zBooleanValue3) {
                                                AO2.N0("BARGE speaker verdict=skip why=".concat(bArr == null ? "no_audio" : "guardian_off"));
                                            } else {
                                                int i5 = AbstractC9316yf3.i(ao2.Q1 & (-2), 0, bArr.length);
                                                enumC2929apU = ao2.u(i5 / 32, "clip", AbstractC0450Ei.r(bArr, i5, bArr.length));
                                            }
                                        }
                                        enumC2929ap = enumC2929apU;
                                        if (enumC2929ap == EnumC2929ap.OTHER) {
                                        }
                                        if (c6405no == null) {
                                            string = "";
                                        } else {
                                            StringBuilder sbL4 = AbstractC1329Mu.l(" class=", c6405no.b, AbstractC3708dj.b(c6405no.a), " words=", " left_ms=");
                                            sbL4.append(j);
                                            string = sbL4.toString();
                                        }
                                        c6137mo2 = c6137mo;
                                        if (c6137mo2.Q == 2) {
                                            str = "resume";
                                        } else {
                                            str = "resume";
                                        }
                                        if (z) {
                                            str2 = "other_voice";
                                        } else {
                                            str2 = (String) c6137mo2.S;
                                        }
                                        StringBuilder sb4 = new StringBuilder("BARGE words kept=");
                                        sb4.append(zBooleanValue2);
                                        sb4.append(" commit_ms=");
                                        sb4.append(jNanoTime);
                                        AbstractC0707Gu0.p(sb4, string, " then=", str, " why=");
                                        sb4.append(str2);
                                        AO2.N0(sb4.toString());
                                        if (z) {
                                            LS1 ls5 = AbstractC3999ep.a;
                                            AbstractC3999ep.c = iIntValue;
                                            if (iIntValue > 0) {
                                                ((C1954Su0) ls1.O).r = "resumed";
                                                ((C1954Su0) ls1.O).q = iIntValue;
                                            }
                                            AO2.D0(ao2, "other_voice", null, false, 6);
                                            z2 = true;
                                        } else {
                                            iC = AbstractC0094Ax.C(c6137mo2.Q);
                                            if (iC == 1) {
                                                if (ao2.M2) {
                                                    synchronized (ao2.s1) {
                                                        ao2.s1.k++;
                                                        if (c6405no == null) {
                                                            str3 = "";
                                                        } else {
                                                            str3 = " class=" + AbstractC3708dj.b(c6405no.a) + " words=" + c6405no.b;
                                                        }
                                                        StringBuilder sbM2 = AbstractC0094Ax.m("BARGE listen cut by=final", str3, " left_ms=", j);
                                                        sbM2.append(" listen_ms=");
                                                        sbM2.append(jNanoTime);
                                                        AO2.N0(sbM2.toString());
                                                    }
                                                }
                                                ao2.J0(interfaceC0035Ai0);
                                            } else if (iC == 2) {
                                                if (!c6137mo2.P) {
                                                    if (AbstractC2894ag3.b((String) c6137mo2.S, "noise")) {
                                                        long j3 = c3464cp.a;
                                                        int i6 = c3464cp.c;
                                                        String str6 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3464cp.b)}, 1));
                                                        StringBuilder sb5 = new StringBuilder(" speech_ms=");
                                                        sb5.append(j3);
                                                        sb5.append(" chars=");
                                                        sb5.append(i6);
                                                        AO2.D0(ao2, "noise", NK.h(sb5, " conf=", str6), false, 4);
                                                    } else {
                                                        AO2.D0(ao2, "no_words", null, false, 6);
                                                    }
                                                } else if (AbstractC2894ag3.b((String) c6137mo2.S, "noise")) {
                                                    long j4 = c3464cp.a;
                                                    int i7 = c3464cp.c;
                                                    String str7 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3464cp.b)}, 1));
                                                    StringBuilder sb6 = new StringBuilder(" speech_ms=");
                                                    sb6.append(j4);
                                                    sb6.append(" chars=");
                                                    sb6.append(i7);
                                                    AO2.D0(ao2, "noise", NK.h(sb6, " conf=", str7), false, 4);
                                                } else {
                                                    AO2.D0(ao2, "no_words", null, false, 6);
                                                }
                                            }
                                            z2 = c6137mo2.P;
                                        }
                                    } else {
                                        c6137mo = c6137moB;
                                    }
                                    if (c6405no == null) {
                                        string = "";
                                    } else {
                                        StringBuilder sbL5 = AbstractC1329Mu.l(" class=", c6405no.b, AbstractC3708dj.b(c6405no.a), " words=", " left_ms=");
                                        sbL5.append(j);
                                        string = sbL5.toString();
                                    }
                                    c6137mo2 = c6137mo;
                                    if (c6137mo2.Q == 2) {
                                        str = "resume";
                                    } else {
                                        str = "resume";
                                    }
                                    if (z) {
                                        str2 = "other_voice";
                                    } else {
                                        str2 = (String) c6137mo2.S;
                                    }
                                    StringBuilder sb7 = new StringBuilder("BARGE words kept=");
                                    sb7.append(zBooleanValue2);
                                    sb7.append(" commit_ms=");
                                    sb7.append(jNanoTime);
                                    AbstractC0707Gu0.p(sb7, string, " then=", str, " why=");
                                    sb7.append(str2);
                                    AO2.N0(sb7.toString());
                                    if (z) {
                                        LS1 ls6 = AbstractC3999ep.a;
                                        AbstractC3999ep.c = iIntValue;
                                        if (iIntValue > 0) {
                                            ((C1954Su0) ls1.O).r = "resumed";
                                            ((C1954Su0) ls1.O).q = iIntValue;
                                        }
                                        AO2.D0(ao2, "other_voice", null, false, 6);
                                        z2 = true;
                                    } else {
                                        iC = AbstractC0094Ax.C(c6137mo2.Q);
                                        if (iC == 1) {
                                            if (ao2.M2) {
                                                synchronized (ao2.s1) {
                                                    ao2.s1.k++;
                                                    if (c6405no == null) {
                                                        str3 = "";
                                                    } else {
                                                        str3 = " class=" + AbstractC3708dj.b(c6405no.a) + " words=" + c6405no.b;
                                                    }
                                                    StringBuilder sbM3 = AbstractC0094Ax.m("BARGE listen cut by=final", str3, " left_ms=", j);
                                                    sbM3.append(" listen_ms=");
                                                    sbM3.append(jNanoTime);
                                                    AO2.N0(sbM3.toString());
                                                }
                                            }
                                            ao2.J0(interfaceC0035Ai0);
                                        } else if (iC == 2) {
                                            if (!c6137mo2.P) {
                                                if (AbstractC2894ag3.b((String) c6137mo2.S, "noise")) {
                                                    long j5 = c3464cp.a;
                                                    int i8 = c3464cp.c;
                                                    String str8 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3464cp.b)}, 1));
                                                    StringBuilder sb8 = new StringBuilder(" speech_ms=");
                                                    sb8.append(j5);
                                                    sb8.append(" chars=");
                                                    sb8.append(i8);
                                                    AO2.D0(ao2, "noise", NK.h(sb8, " conf=", str8), false, 4);
                                                } else {
                                                    AO2.D0(ao2, "no_words", null, false, 6);
                                                }
                                            } else if (AbstractC2894ag3.b((String) c6137mo2.S, "noise")) {
                                                long j6 = c3464cp.a;
                                                int i9 = c3464cp.c;
                                                String str9 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c3464cp.b)}, 1));
                                                StringBuilder sb9 = new StringBuilder(" speech_ms=");
                                                sb9.append(j6);
                                                sb9.append(" chars=");
                                                sb9.append(i9);
                                                AO2.D0(ao2, "noise", NK.h(sb9, " conf=", str9), false, 4);
                                            } else {
                                                AO2.D0(ao2, "no_words", null, false, 6);
                                            }
                                        }
                                        z2 = c6137mo2.P;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                ao2.J3.unlock();
                                throw th;
                            }
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th5) {
                        th = th5;
                        ao2 = ao3;
                    }
                    break;
                }
                return Boolean.valueOf(z2);
        }
    }
}
