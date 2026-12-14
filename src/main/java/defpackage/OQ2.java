package defpackage;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class OQ2 {
    public static final OQ2 a = new OQ2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public static final SQ2 a(Context context) {
        Object nu1;
        Object nu2;
        Object nu3;
        Object obj = RQ2.P;
        Object nu4 = RQ2.O;
        RQ2 rq2 = RQ2.Q;
        Object obj2 = RQ2.R;
        try {
            nu1 = WallpaperManager.getInstance(context);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        WallpaperManager wallpaperManager = (WallpaperManager) nu1;
        if (wallpaperManager == null) {
            return f();
        }
        int i = Build.VERSION.SDK_INT;
        PQ2 pq2 = new PQ2(context.getPackageName(), MayaWallpaperService.class.getName());
        boolean z = true;
        try {
            WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo();
            PQ2 pq3 = wallpaperInfo != null ? new PQ2(wallpaperInfo.getPackageName(), wallpaperInfo.getServiceName()) : null;
            boolean z2 = i == 33;
            if (pq3 == null) {
                nu2 = z2 ? obj2 : rq2;
            } else {
                nu2 = pq3.equals(pq2) ? nu4 : obj;
            }
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        RQ2 rq3 = (RQ2) nu2;
        if (i >= 34) {
            try {
                WallpaperInfo wallpaperInfo2 = wallpaperManager.getWallpaperInfo(2);
                PQ2 pq4 = wallpaperInfo2 != null ? new PQ2(wallpaperInfo2.getPackageName(), wallpaperInfo2.getServiceName()) : null;
                if (pq4 == null) {
                    obj = rq2;
                } else if (pq4.equals(pq2)) {
                    obj = nu4;
                }
            } catch (Throwable th3) {
                nu4 = new NU1(th3);
            }
            if (!(obj instanceof NU1)) {
                obj2 = obj;
            }
            rq2 = (RQ2) obj2;
        }
        try {
            if (wallpaperManager.getWallpaperId(2) < 0) {
                z = false;
            }
            nu3 = Boolean.valueOf(z);
        } catch (Throwable th4) {
            nu3 = new NU1(th4);
        }
        return new SQ2(rq3, rq2, ((Number) MayaWallpaperService.Q.getValue()).intValue(), (Boolean) (nu3 instanceof NU1 ? null : nu3));
    }

    public static String c(SQ2 sq2) {
        String strName = sq2.a.name();
        Locale locale = Locale.ROOT;
        StringBuilder sbN = AbstractC0094Ax.n("home=", strName.toLowerCase(locale), " lock=", sq2.b.name().toLowerCase(locale), " engines=");
        sbN.append(sq2.c);
        sbN.append(" lockOwn=");
        sbN.append(sq2.d);
        return sbN.toString();
    }

    public static SQ2 f() {
        return new SQ2(RQ2.R, RQ2.Q, ((Number) MayaWallpaperService.Q.getValue()).intValue(), null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum b(Context context, TQ2 tq2, InterfaceC4174fU interfaceC4174fU) {
        GQ2 gq2;
        int i;
        if (interfaceC4174fU instanceof GQ2) {
            gq2 = (GQ2) interfaceC4174fU;
            int i2 = gq2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gq2.T = i2 - Integer.MIN_VALUE;
            } else {
                gq2 = new GQ2(this, interfaceC4174fU);
            }
        } else {
            gq2 = new GQ2(this, interfaceC4174fU);
        }
        Object objQ = gq2.R;
        XU xu = XU.O;
        int i3 = gq2.T;
        if (i3 == 0) {
            Gg3.i(objQ);
            int iOrdinal = tq2.ordinal();
            if (iOrdinal != 0) {
                i = 2;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    i = 3;
                }
            } else {
                i = 1;
            }
            HQ2 hq2 = new HQ2(AbstractC5030if3.c(b, null, new IQ2(context, i, null), 3), null);
            gq2.T = 1;
            objQ = AbstractC6885pb3.q(8000L, hq2, gq2);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        EQ2 eq2 = (EQ2) objQ;
        return eq2 == null ? EQ2.TIMED_OUT : eq2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    /* JADX WARN: Code duplicated, block: B:84:0x0181  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0117, please report this as an issue */
    public final Object d(Context context, InterfaceC4174fU interfaceC4174fU) {
        JQ2 jq2;
        OQ2 oq2;
        Context context2;
        SQ2 sq2;
        OQ2 oq3;
        Context context3;
        RQ2 rq2;
        OQ2 oq4;
        Context context4;
        RQ2 rq3;
        RQ2 rq4;
        boolean z;
        boolean z2;
        boolean z3;
        TQ2 tq2;
        TQ2 tq3;
        Enum enumB;
        OQ2 oq5;
        SQ2 sq3;
        Context context5;
        TQ2 tq4;
        EQ2 eq2;
        SQ2 sq4;
        SQ2 sq5;
        SQ2 sq6;
        TQ2 tq5;
        Object objG;
        EQ2 eq3;
        OQ2 oq6;
        TQ2 tq6;
        boolean z4;
        String str;
        if (interfaceC4174fU instanceof JQ2) {
            jq2 = (JQ2) interfaceC4174fU;
            int i = jq2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                jq2.X = i - Integer.MIN_VALUE;
            } else {
                jq2 = new JQ2(this, interfaceC4174fU);
            }
        } else {
            jq2 = new JQ2(this, interfaceC4174fU);
        }
        Object objG2 = jq2.V;
        XU xu = XU.O;
        int i2 = jq2.X;
        RQ2 rq5 = RQ2.R;
        RQ2 rq6 = RQ2.O;
        if (i2 != 0) {
            if (i2 == 1) {
                Context context6 = (Context) jq2.S;
                OQ2 oq7 = jq2.R;
                Gg3.i(objG2);
                context2 = context6;
                oq2 = oq7;
            } else {
                if (i2 == 2) {
                    context4 = (Context) jq2.S;
                    oq4 = jq2.R;
                    Gg3.i(objG2);
                    sq2 = (SQ2) objG2;
                    context3 = context4;
                    oq3 = oq4;
                    rq3 = sq2.a;
                    rq4 = sq2.b;
                    if (rq3 != rq6 || rq4 == rq6 || sq2.c > 0) {
                        if (rq3 == rq6) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (rq4 == rq6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (rq4 == RQ2.P) {
                            z3 = true;
                        } else if (AbstractC2894ag3.b(sq2.d, Boolean.TRUE)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        tq2 = TQ2.Q;
                        if (!z && z2) {
                            tq3 = tq2;
                        } else if (z) {
                            if (z3) {
                                tq3 = TQ2.O;
                            } else {
                                tq3 = tq2;
                            }
                        } else if (z2) {
                            tq3 = TQ2.P;
                        } else {
                            tq3 = tq2;
                        }
                    } else {
                        tq3 = null;
                    }
                    if (tq3 == null) {
                        File file = AbstractC3806e6.a;
                        oq3.getClass();
                        AbstractC3806e6.c("WALLPAPER remove: nothing of ours is set (" + c(sq2) + ")");
                        return new FQ2(false, false);
                    }
                    jq2.R = oq3;
                    jq2.S = context3;
                    jq2.T = sq2;
                    jq2.U = tq3;
                    jq2.X = 3;
                    enumB = oq3.b(context3, tq3, jq2);
                    if (enumB == xu) {
                        return xu;
                    }
                    oq5 = oq3;
                    sq3 = sq2;
                    objG2 = enumB;
                    context5 = context3;
                    tq4 = tq3;
                    eq2 = (EQ2) objG2;
                    if (eq2.O) {
                        C7091qM2 c7091qM2 = C7091qM2.k0;
                        jq2.R = oq5;
                        jq2.S = sq3;
                        jq2.T = tq4;
                        jq2.U = eq2;
                        jq2.X = 4;
                        sq6 = sq3;
                        tq5 = tq4;
                        objG = oq5.g(context5, 4000L, c7091qM2, jq2);
                        if (objG == xu) {
                            return xu;
                        }
                        eq3 = eq2;
                        objG2 = objG;
                        sq4 = sq6;
                        oq6 = oq5;
                        tq6 = tq5;
                    } else {
                        sq4 = sq3;
                        sq5 = sq4;
                    }
                    if (sq5.a != rq6) {
                    }
                    File file2 = AbstractC3806e6.a;
                    oq5.getClass();
                    String strC = c(sq4);
                    String strName = tq4.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase = strName.toLowerCase(locale);
                    String lowerCase2 = eq2.name().toLowerCase(locale);
                    String strC2 = c(sq5);
                    if (z4) {
                        str = "STILL SET";
                    } else {
                        str = "gone";
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    String str2 = Build.MANUFACTURER;
                    StringBuilder sbN = AbstractC0094Ax.n("WALLPAPER remove: ", strC, " -> clear ", lowerCase, " ");
                    AbstractC0707Gu0.p(sbN, lowerCase2, " -> ", strC2, " ");
                    NK.i(i3, str, " sdk=", " rom=", sbN);
                    sbN.append(str2);
                    AbstractC3806e6.c(sbN.toString());
                    return new FQ2(true, z4);
                }
                if (i2 == 3) {
                    TQ2 tq7 = (TQ2) jq2.U;
                    SQ2 sq7 = (SQ2) jq2.T;
                    Context context7 = (Context) jq2.S;
                    OQ2 oq8 = jq2.R;
                    Gg3.i(objG2);
                    tq4 = tq7;
                    sq3 = sq7;
                    context5 = context7;
                    oq5 = oq8;
                    eq2 = (EQ2) objG2;
                    if (eq2.O) {
                        C7091qM2 c7091qM3 = C7091qM2.k0;
                        jq2.R = oq5;
                        jq2.S = sq3;
                        jq2.T = tq4;
                        jq2.U = eq2;
                        jq2.X = 4;
                        sq6 = sq3;
                        tq5 = tq4;
                        objG = oq5.g(context5, 4000L, c7091qM3, jq2);
                        if (objG == xu) {
                            return xu;
                        }
                        eq3 = eq2;
                        objG2 = objG;
                        sq4 = sq6;
                        oq6 = oq5;
                        tq6 = tq5;
                    } else {
                        sq4 = sq3;
                        sq5 = sq4;
                    }
                    z4 = sq5.a != rq6 || sq5.b == rq6 || sq5.c > 0;
                    File file3 = AbstractC3806e6.a;
                    oq5.getClass();
                    String strC3 = c(sq4);
                    String strName2 = tq4.name();
                    Locale locale2 = Locale.ROOT;
                    String lowerCase3 = strName2.toLowerCase(locale2);
                    String lowerCase4 = eq2.name().toLowerCase(locale2);
                    String strC4 = c(sq5);
                    if (z4) {
                        str = "STILL SET";
                    } else {
                        str = "gone";
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    String str3 = Build.MANUFACTURER;
                    StringBuilder sbN2 = AbstractC0094Ax.n("WALLPAPER remove: ", strC3, " -> clear ", lowerCase3, " ");
                    AbstractC0707Gu0.p(sbN2, lowerCase4, " -> ", strC4, " ");
                    NK.i(i4, str, " sdk=", " rom=", sbN2);
                    sbN2.append(str3);
                    AbstractC3806e6.c(sbN2.toString());
                    return new FQ2(true, z4);
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eq3 = (EQ2) jq2.U;
                tq6 = (TQ2) jq2.T;
                sq4 = (SQ2) jq2.S;
                oq6 = jq2.R;
                Gg3.i(objG2);
            }
            sq5 = (SQ2) objG2;
            oq5 = oq6;
            eq2 = eq3;
            tq4 = tq6;
            if (sq5.a != rq6) {
            }
            File file4 = AbstractC3806e6.a;
            oq5.getClass();
            String strC5 = c(sq4);
            String strName3 = tq4.name();
            Locale locale3 = Locale.ROOT;
            String lowerCase5 = strName3.toLowerCase(locale3);
            String lowerCase6 = eq2.name().toLowerCase(locale3);
            String strC6 = c(sq5);
            if (z4) {
                str = "STILL SET";
            } else {
                str = "gone";
            }
            int i5 = Build.VERSION.SDK_INT;
            String str4 = Build.MANUFACTURER;
            StringBuilder sbN3 = AbstractC0094Ax.n("WALLPAPER remove: ", strC5, " -> clear ", lowerCase5, " ");
            AbstractC0707Gu0.p(sbN3, lowerCase6, " -> ", strC6, " ");
            NK.i(i5, str, " sdk=", " rom=", sbN3);
            sbN3.append(str4);
            AbstractC3806e6.c(sbN3.toString());
            return new FQ2(true, z4);
        }
        Gg3.i(objG2);
        Context applicationContext = context.getApplicationContext();
        AbstractC3806e6.b(applicationContext);
        jq2.R = this;
        jq2.S = applicationContext;
        jq2.X = 1;
        Object objE = e(applicationContext, jq2);
        if (objE == xu) {
            return xu;
        }
        oq2 = this;
        context2 = applicationContext;
        objG2 = objE;
        sq2 = (SQ2) objG2;
        RQ2 rq7 = sq2.a;
        if (rq7 == rq6 || (rq2 = sq2.b) == rq6 || sq2.c <= 0 || rq7 == rq5 || rq2 == rq5) {
            oq3 = oq2;
            context3 = context2;
        } else {
            C7091qM2 c7091qM4 = C7091qM2.j0;
            jq2.R = oq2;
            jq2.S = context2;
            jq2.X = 2;
            OQ2 oq9 = oq2;
            Context context8 = context2;
            objG2 = oq2.g(context2, 2000L, c7091qM4, jq2);
            if (objG2 == xu) {
                return xu;
            }
            oq4 = oq9;
            context4 = context8;
            sq2 = (SQ2) objG2;
            context3 = context4;
            oq3 = oq4;
        }
        rq3 = sq2.a;
        rq4 = sq2.b;
        if (rq3 != rq6) {
            if (rq3 == rq6) {
                z = true;
            } else {
                z = false;
            }
            if (rq4 == rq6) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (rq4 == RQ2.P) {
                z3 = true;
            } else if (AbstractC2894ag3.b(sq2.d, Boolean.TRUE)) {
                z3 = true;
            } else {
                z3 = false;
            }
            tq2 = TQ2.Q;
            if (!z) {
                if (z) {
                    if (z3) {
                        tq3 = TQ2.O;
                    } else {
                        tq3 = tq2;
                    }
                } else if (z2) {
                    tq3 = TQ2.P;
                } else {
                    tq3 = tq2;
                }
            } else if (z) {
                if (z3) {
                    tq3 = TQ2.O;
                } else {
                    tq3 = tq2;
                }
            } else if (z2) {
                tq3 = TQ2.P;
            } else {
                tq3 = tq2;
            }
        } else {
            if (rq3 == rq6) {
                z = true;
            } else {
                z = false;
            }
            if (rq4 == rq6) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (rq4 == RQ2.P) {
                z3 = true;
            } else if (AbstractC2894ag3.b(sq2.d, Boolean.TRUE)) {
                z3 = true;
            } else {
                z3 = false;
            }
            tq2 = TQ2.Q;
            if (!z) {
                if (z) {
                    if (z3) {
                        tq3 = TQ2.O;
                    } else {
                        tq3 = tq2;
                    }
                } else if (z2) {
                    tq3 = TQ2.P;
                } else {
                    tq3 = tq2;
                }
            } else if (z) {
                if (z3) {
                    tq3 = TQ2.O;
                } else {
                    tq3 = tq2;
                }
            } else if (z2) {
                tq3 = TQ2.P;
            } else {
                tq3 = tq2;
            }
        }
        if (tq3 == null) {
            File file5 = AbstractC3806e6.a;
            oq3.getClass();
            AbstractC3806e6.c("WALLPAPER remove: nothing of ours is set (" + c(sq2) + ")");
            return new FQ2(false, false);
        }
        jq2.R = oq3;
        jq2.S = context3;
        jq2.T = sq2;
        jq2.U = tq3;
        jq2.X = 3;
        enumB = oq3.b(context3, tq3, jq2);
        if (enumB == xu) {
            return xu;
        }
        oq5 = oq3;
        sq3 = sq2;
        objG2 = enumB;
        context5 = context3;
        tq4 = tq3;
        eq2 = (EQ2) objG2;
        if (eq2.O) {
            C7091qM2 c7091qM5 = C7091qM2.k0;
            jq2.R = oq5;
            jq2.S = sq3;
            jq2.T = tq4;
            jq2.U = eq2;
            jq2.X = 4;
            sq6 = sq3;
            tq5 = tq4;
            objG = oq5.g(context5, 4000L, c7091qM5, jq2);
            if (objG == xu) {
                return xu;
            }
            eq3 = eq2;
            objG2 = objG;
            sq4 = sq6;
            oq6 = oq5;
            tq6 = tq5;
            sq5 = (SQ2) objG2;
            oq5 = oq6;
            eq2 = eq3;
            tq4 = tq6;
        } else {
            sq4 = sq3;
            sq5 = sq4;
        }
        if (sq5.a != rq6) {
        }
        File file6 = AbstractC3806e6.a;
        oq5.getClass();
        String strC7 = c(sq4);
        String strName4 = tq4.name();
        Locale locale4 = Locale.ROOT;
        String lowerCase7 = strName4.toLowerCase(locale4);
        String lowerCase8 = eq2.name().toLowerCase(locale4);
        String strC8 = c(sq5);
        if (z4) {
            str = "STILL SET";
        } else {
            str = "gone";
        }
        int i6 = Build.VERSION.SDK_INT;
        String str5 = Build.MANUFACTURER;
        StringBuilder sbN4 = AbstractC0094Ax.n("WALLPAPER remove: ", strC7, " -> clear ", lowerCase7, " ");
        AbstractC0707Gu0.p(sbN4, lowerCase8, " -> ", strC8, " ");
        NK.i(i6, str, " sdk=", " rom=", sbN4);
        sbN4.append(str5);
        AbstractC3806e6.c(sbN4.toString());
        return new FQ2(true, z4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, InterfaceC4174fU interfaceC4174fU) {
        KQ2 kq2;
        OQ2 oq2;
        if (interfaceC4174fU instanceof KQ2) {
            kq2 = (KQ2) interfaceC4174fU;
            int i = kq2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                kq2.U = i - Integer.MIN_VALUE;
            } else {
                kq2 = new KQ2(this, interfaceC4174fU);
            }
        } else {
            kq2 = new KQ2(this, interfaceC4174fU);
        }
        Object objQ = kq2.S;
        XU xu = XU.O;
        int i2 = kq2.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            LQ2 lq2 = new LQ2(AbstractC5030if3.c(b, null, new MQ2(context.getApplicationContext(), null), 3), null);
            kq2.R = this;
            kq2.U = 1;
            objQ = AbstractC6885pb3.q(2000L, lq2, kq2);
            if (objQ == xu) {
                return xu;
            }
            oq2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oq2 = kq2.R;
            Gg3.i(objQ);
        }
        SQ2 sq2 = (SQ2) objQ;
        if (sq2 != null) {
            return sq2;
        }
        oq2.getClass();
        return f();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b0 -> B:14:0x0034). Please report as a decompilation issue!!! */
    public final Object g(Context context, long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        NQ2 nq2;
        OQ2 oq2;
        Context context2;
        long j2;
        SQ2 sq2;
        Context context3;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        if (interfaceC4174fU instanceof NQ2) {
            nq2 = (NQ2) interfaceC4174fU;
            int i = nq2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq2.X = i - Integer.MIN_VALUE;
            } else {
                nq2 = new NQ2(this, interfaceC4174fU);
            }
        } else {
            nq2 = new NQ2(this, interfaceC4174fU);
        }
        Object objE = nq2.V;
        XU xu = XU.O;
        int i2 = nq2.X;
        if (i2 != 0) {
            if (i2 == 1) {
                j2 = nq2.U;
                interfaceC0139Bi0 = nq2.T;
                context2 = nq2.S;
                oq2 = nq2.R;
                Gg3.i(objE);
            } else if (i2 == 2) {
                j2 = nq2.U;
                interfaceC0139Bi1 = nq2.T;
                context3 = nq2.S;
                oq2 = nq2.R;
                Gg3.i(objE);
                nq2.R = oq2;
                nq2.S = context3;
                nq2.T = interfaceC0139Bi1;
                nq2.U = j2;
                nq2.X = 3;
                objE = oq2.e(context3, nq2);
                if (objE == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = nq2.U;
                interfaceC0139Bi1 = nq2.T;
                context3 = nq2.S;
                oq2 = nq2.R;
                Gg3.i(objE);
            }
            Context context4 = context3;
            interfaceC0139Bi0 = interfaceC0139Bi1;
            context2 = context4;
            sq2 = (SQ2) objE;
            if (!((Boolean) interfaceC0139Bi0.k(sq2)).booleanValue() || SystemClock.elapsedRealtime() >= j2) {
                return sq2;
            }
            nq2.R = oq2;
            nq2.S = context2;
            nq2.T = interfaceC0139Bi0;
            nq2.U = j2;
            nq2.X = 2;
            if (R03.b(250L, nq2) == xu) {
                return xu;
            }
            InterfaceC0139Bi0 interfaceC0139Bi2 = interfaceC0139Bi0;
            context3 = context2;
            interfaceC0139Bi1 = interfaceC0139Bi2;
            nq2.R = oq2;
            nq2.S = context3;
            nq2.T = interfaceC0139Bi1;
            nq2.U = j2;
            nq2.X = 3;
            objE = oq2.e(context3, nq2);
            if (objE == xu) {
                return xu;
            }
            Context context5 = context3;
            interfaceC0139Bi0 = interfaceC0139Bi1;
            context2 = context5;
            sq2 = (SQ2) objE;
            if (((Boolean) interfaceC0139Bi0.k(sq2)).booleanValue()) {
            }
            return sq2;
        }
        Gg3.i(objE);
        long jElapsedRealtime = j + SystemClock.elapsedRealtime();
        nq2.R = this;
        nq2.S = context;
        nq2.T = interfaceC0139Bi0;
        nq2.U = jElapsedRealtime;
        nq2.X = 1;
        objE = e(context, nq2);
        if (objE == xu) {
            return xu;
        }
        oq2 = this;
        context2 = context;
        j2 = jElapsedRealtime;
        sq2 = (SQ2) objE;
        if (((Boolean) interfaceC0139Bi0.k(sq2)).booleanValue()) {
        }
        return sq2;
    }
}
