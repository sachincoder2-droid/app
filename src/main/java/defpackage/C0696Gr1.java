package defpackage;

import android.content.Context;
import android.media.AudioManager;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Gr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0696Gr1 {
    public static final C0696Gr1 a = new C0696Gr1();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:90:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final Object a(Context context, String str, long j, InterfaceC4174fU interfaceC4174fU) {
        C0280Cr1 c0280Cr1;
        Context context2;
        C0696Gr1 c0696Gr1;
        String str2;
        long jCurrentTimeMillis;
        Context context3;
        C0696Gr1 c0696Gr2;
        String str3;
        C0176Br1 c0176Br1;
        InterfaceC0096Ax1 interfaceC0096Ax1A;
        C9658zx1 c9658zx1;
        String strD;
        S60 s60;
        EnumC0072Ar1 enumC0072Ar1;
        S60 s61;
        C0176Br1 c0176Br1B;
        String strH;
        S60 s62;
        InterfaceC8830wr1 interfaceC8830wr1;
        String str4;
        C0696Gr1 c0696Gr3 = a;
        if (interfaceC4174fU instanceof C0280Cr1) {
            c0280Cr1 = (C0280Cr1) interfaceC4174fU;
            int i = c0280Cr1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0280Cr1.X = i - Integer.MIN_VALUE;
            } else {
                c0280Cr1 = new C0280Cr1(interfaceC4174fU);
            }
        } else {
            c0280Cr1 = new C0280Cr1(interfaceC4174fU);
        }
        Object objH = c0280Cr1.W;
        XU xu = XU.O;
        int i2 = c0280Cr1.X;
        UG2 ug2 = UG2.a;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    str2 = (String) c0280Cr1.T;
                    Context context4 = (Context) c0280Cr1.S;
                    c0696Gr1 = c0280Cr1.R;
                    Gg3.i(objH);
                    context2 = context4;
                } else {
                    if (i2 == 2) {
                        jCurrentTimeMillis = c0280Cr1.V;
                        c0176Br1 = (C0176Br1) c0280Cr1.U;
                        str3 = (String) c0280Cr1.T;
                        context3 = (Context) c0280Cr1.S;
                        C0696Gr1 c0696Gr4 = c0280Cr1.R;
                        Gg3.i(objH);
                        c0696Gr2 = c0696Gr4;
                        do {
                            c0696Gr2.getClass();
                            if (!c(context3)) {
                                interfaceC0096Ax1A = C4545gr1.a(C4545gr1.a, context3);
                                if (interfaceC0096Ax1A instanceof C9658zx1) {
                                    c9658zx1 = (C9658zx1) interfaceC0096Ax1A;
                                } else {
                                    c9658zx1 = null;
                                }
                                if (c9658zx1 != null || (s62 = c9658zx1.a) == null) {
                                    strD = null;
                                } else {
                                    strD = s62.d();
                                }
                                if (!AbstractC2894ag3.b(strD, c0176Br1.a.d())) {
                                    c0176Br1B = b(context3, str3);
                                    String strB = c0176Br1.a.b();
                                    if (c0176Br1B != null || (strH = AbstractC1329Mu.h("checking ", c0176Br1B.a.b())) == null) {
                                        strH = "nothing to check";
                                    }
                                    StringBuilder sbN = AbstractC0094Ax.n("TTS-LOCAL speed auto (", str3, "): the voice moved from ", strB, " while waiting: ");
                                    sbN.append(strH);
                                    try {
                                        AbstractC3806e6.c(sbN.toString());
                                    } catch (Throwable unused) {
                                    }
                                    if (c0176Br1B != null) {
                                        c0176Br1 = c0176Br1B;
                                    }
                                }
                                s60 = c0176Br1.a;
                                enumC0072Ar1 = c0176Br1.b;
                                C0488Er1 c0488Er1 = new C0488Er1(context3, s60, new Object(), null);
                                c0280Cr1.R = c0696Gr2;
                                c0280Cr1.S = str3;
                                c0280Cr1.T = s60;
                                c0280Cr1.U = enumC0072Ar1;
                                c0280Cr1.X = 3;
                                objH = AbstractC8746wY2.h(c0488Er1, c0280Cr1);
                                if (objH == xu) {
                                    return xu;
                                }
                                s61 = s60;
                            } else if (System.currentTimeMillis() - jCurrentTimeMillis > 10800000) {
                                AbstractC3806e6.c(AbstractC6079mb1.e("TTS-LOCAL speed auto (", str3, "): not run, no quiet moment in 180 min"));
                            } else {
                                c0280Cr1.R = c0696Gr2;
                                c0280Cr1.S = context3;
                                c0280Cr1.T = str3;
                                c0280Cr1.U = c0176Br1;
                                c0280Cr1.V = jCurrentTimeMillis;
                                c0280Cr1.X = 2;
                            }
                            return ug2;
                        } while (R03.b(30000L, c0280Cr1) != xu);
                        return xu;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC0072Ar1 = (EnumC0072Ar1) c0280Cr1.U;
                    s61 = (S60) c0280Cr1.T;
                    str3 = (String) c0280Cr1.S;
                    c0696Gr2 = c0280Cr1.R;
                    Gg3.i(objH);
                }
                interfaceC8830wr1 = (InterfaceC8830wr1) objH;
                if (interfaceC8830wr1 instanceof C8562vr1) {
                    str4 = "usable";
                } else if (interfaceC8830wr1 instanceof C8294ur1) {
                    str4 = "too_slow";
                } else if (interfaceC8830wr1 instanceof C8026tr1) {
                    str4 = "too_slow late";
                } else {
                    if (interfaceC8830wr1 instanceof C7758sr1) {
                        throw new C6288nN();
                    }
                    str4 = "failed";
                }
                String lowerCase = enumC0072Ar1.name().toLowerCase(Locale.ROOT);
                String strB2 = s61.b();
                StringBuilder sbN2 = AbstractC0094Ax.n("TTS-LOCAL speed auto (", str3, ", ", lowerCase, "): ");
                sbN2.append(str4);
                sbN2.append(" pack=");
                sbN2.append(strB2);
                String string = sbN2.toString();
                c0696Gr2.getClass();
                AbstractC3806e6.c(string);
                return ug2;
            }
            Gg3.i(objH);
            c0280Cr1.R = c0696Gr3;
            context2 = context;
            c0280Cr1.S = context2;
            c0280Cr1.T = str;
            c0280Cr1.X = 1;
            if (R03.b(j, c0280Cr1) == xu) {
                return xu;
            }
            c0696Gr1 = c0696Gr3;
            str2 = str;
            C4545gr1 c4545gr1 = C4545gr1.a;
            if (!C4545gr1.b) {
                C4545gr1.h(context2);
            }
            c0696Gr1.getClass();
            C0176Br1 c0176Br1B2 = b(context2, str2);
            if (c0176Br1B2 != null) {
                jCurrentTimeMillis = System.currentTimeMillis();
                C0696Gr1 c0696Gr5 = c0696Gr1;
                context3 = context2;
                c0696Gr2 = c0696Gr5;
                str3 = str2;
                c0176Br1 = c0176Br1B2;
                do {
                    c0696Gr2.getClass();
                    if (!c(context3)) {
                        interfaceC0096Ax1A = C4545gr1.a(C4545gr1.a, context3);
                        if (interfaceC0096Ax1A instanceof C9658zx1) {
                            c9658zx1 = (C9658zx1) interfaceC0096Ax1A;
                        } else {
                            c9658zx1 = null;
                        }
                        if (c9658zx1 != null) {
                            strD = null;
                        } else {
                            strD = null;
                        }
                        if (!AbstractC2894ag3.b(strD, c0176Br1.a.d())) {
                            c0176Br1B = b(context3, str3);
                            String strB3 = c0176Br1.a.b();
                            if (c0176Br1B != null) {
                                strH = "nothing to check";
                            } else {
                                strH = "nothing to check";
                            }
                            StringBuilder sbN3 = AbstractC0094Ax.n("TTS-LOCAL speed auto (", str3, "): the voice moved from ", strB3, " while waiting: ");
                            sbN3.append(strH);
                            AbstractC3806e6.c(sbN3.toString());
                            if (c0176Br1B != null) {
                                c0176Br1 = c0176Br1B;
                            }
                        }
                        s60 = c0176Br1.a;
                        enumC0072Ar1 = c0176Br1.b;
                        C0488Er1 c0488Er2 = new C0488Er1(context3, s60, new Object(), null);
                        c0280Cr1.R = c0696Gr2;
                        c0280Cr1.S = str3;
                        c0280Cr1.T = s60;
                        c0280Cr1.U = enumC0072Ar1;
                        c0280Cr1.X = 3;
                        objH = AbstractC8746wY2.h(c0488Er2, c0280Cr1);
                        if (objH == xu) {
                            return xu;
                        }
                        s61 = s60;
                        interfaceC8830wr1 = (InterfaceC8830wr1) objH;
                        if (interfaceC8830wr1 instanceof C8562vr1) {
                            str4 = "usable";
                        } else if (interfaceC8830wr1 instanceof C8294ur1) {
                            str4 = "too_slow";
                        } else if (interfaceC8830wr1 instanceof C8026tr1) {
                            str4 = "too_slow late";
                        } else {
                            if (interfaceC8830wr1 instanceof C7758sr1) {
                                throw new C6288nN();
                            }
                            str4 = "failed";
                        }
                        String lowerCase2 = enumC0072Ar1.name().toLowerCase(Locale.ROOT);
                        String strB4 = s61.b();
                        StringBuilder sbN4 = AbstractC0094Ax.n("TTS-LOCAL speed auto (", str3, ", ", lowerCase2, "): ");
                        sbN4.append(str4);
                        sbN4.append(" pack=");
                        sbN4.append(strB4);
                        String string2 = sbN4.toString();
                        c0696Gr2.getClass();
                        AbstractC3806e6.c(string2);
                    } else if (System.currentTimeMillis() - jCurrentTimeMillis > 10800000) {
                        AbstractC3806e6.c(AbstractC6079mb1.e("TTS-LOCAL speed auto (", str3, "): not run, no quiet moment in 180 min"));
                    } else {
                        c0280Cr1.R = c0696Gr2;
                        c0280Cr1.S = context3;
                        c0280Cr1.T = str3;
                        c0280Cr1.U = c0176Br1;
                        c0280Cr1.V = jCurrentTimeMillis;
                        c0280Cr1.X = 2;
                    }
                } while (R03.b(30000L, c0280Cr1) != xu);
                return xu;
            }
        } catch (Throwable unused2) {
        }
        return ug2;
    }

    public static C0176Br1 b(Context context, String str) {
        S60 s60;
        EnumC0072Ar1 enumC0072Ar1;
        InterfaceC0096Ax1 interfaceC0096Ax1A = C4545gr1.a(C4545gr1.a, context);
        C9658zx1 c9658zx1 = interfaceC0096Ax1A instanceof C9658zx1 ? (C9658zx1) interfaceC0096Ax1A : null;
        if (c9658zx1 == null || (s60 = c9658zx1.a) == null) {
            return null;
        }
        if (s60 instanceof R60) {
            C7833t8 c7833t8 = C7833t8.a;
            if (C7833t8.d.a(s60.b()) != EnumC0616Fx1.O) {
                try {
                    AbstractC3806e6.c(AbstractC6079mb1.e("TTS-LOCAL speed auto (", str, "): not run, the pack's key is not in hand yet"));
                } catch (Throwable unused) {
                }
                return null;
            }
        }
        String strZ = C8770wd3.z(s60);
        int iP = C8770wd3.p();
        C7490rr1 c7490rr1C0 = C8770wd3.c0(context, s60.b());
        boolean zJ = AbstractC7404rY0.j();
        long jCurrentTimeMillis = System.currentTimeMillis();
        EnumC0072Ar1 enumC0072Ar2 = EnumC0072Ar1.O;
        if (c7490rr1C0 == null || !AbstractC2894ag3.b(c7490rr1C0.a, strZ)) {
            enumC0072Ar1 = EnumC0072Ar1.P;
        } else if (AbstractC2894ag3.b(c7490rr1C0.h, "debug") != zJ) {
            enumC0072Ar1 = EnumC0072Ar1.S;
        } else if (c7490rr1C0.b != iP) {
            enumC0072Ar1 = EnumC0072Ar1.Q;
        } else {
            enumC0072Ar1 = (c7490rr1C0.c || jCurrentTimeMillis - c7490rr1C0.f <= 86400000) ? enumC0072Ar2 : EnumC0072Ar1.R;
        }
        if (enumC0072Ar1 == enumC0072Ar2) {
            return null;
        }
        String str2 = s60.b() + "|" + strZ + "|" + iP;
        ConcurrentHashMap concurrentHashMap = d;
        Integer num = (Integer) concurrentHashMap.get(str2);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue >= 3) {
            return null;
        }
        concurrentHashMap.put(str2, Integer.valueOf(iIntValue + 1));
        return new C0176Br1(s60, enumC0072Ar1);
    }

    public static boolean c(Context context) {
        Object nu1;
        try {
            EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.i6.O.getValue();
            boolean z = true;
            boolean z2 = enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S;
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
            int mode = audioManager != null ? audioManager.getMode() : 0;
            if (!z2 || mode != 0) {
                z = false;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static void d(long j, Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        if (c.compareAndSet(false, true)) {
            AbstractC5030if3.f(b, null, 0, new C0592Fr1(applicationContext, str, j, null), 3);
        }
    }
}
