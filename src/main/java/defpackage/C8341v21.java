package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: v21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8341v21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public int c0;
    public /* synthetic */ Object d0;
    public final /* synthetic */ MayaForegroundService e0;
    public final /* synthetic */ Context f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8341v21(MayaForegroundService mayaForegroundService, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.e0 = mayaForegroundService;
        this.f0 = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8341v21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8341v21 c8341v21 = new C8341v21(this.e0, this.f0, interfaceC4174fU);
        c8341v21.d0 = obj;
        return c8341v21;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0238  */
    /* JADX WARN: Code duplicated, block: B:104:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x023e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0243  */
    /* JADX WARN: Code duplicated, block: B:108:0x0246  */
    /* JADX WARN: Code duplicated, block: B:111:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0252  */
    /* JADX WARN: Code duplicated, block: B:113:0x025f  */
    /* JADX WARN: Code duplicated, block: B:116:0x027d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x0283  */
    /* JADX WARN: Code duplicated, block: B:122:0x028b  */
    /* JADX WARN: Code duplicated, block: B:124:0x028e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0293  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:138:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:140:0x0311  */
    /* JADX WARN: Code duplicated, block: B:142:0x031b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0321  */
    /* JADX WARN: Code duplicated, block: B:156:0x0394  */
    /* JADX WARN: Code duplicated, block: B:52:0x0188  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01da  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01df  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0204  */
    /* JADX WARN: Code duplicated, block: B:81:0x0207  */
    /* JADX WARN: Code duplicated, block: B:83:0x020a  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0213  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objH;
        Object nu1;
        Object objH2;
        boolean z;
        YG0 yg0;
        boolean z2;
        C3320cH0 c3320cH0;
        int i;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        int i3;
        Object objH3;
        XU xu;
        int iIntValue;
        long jCurrentTimeMillis;
        boolean z7;
        boolean z8;
        boolean z9;
        String str;
        XG0 xg0;
        XG0 xg1;
        String str2;
        Object objH4;
        YG0 yg1;
        int iC;
        String str3;
        MayaForegroundService mayaForegroundService;
        String str4;
        String str5;
        Object objH5;
        XG0 xg2;
        YG0 yg2;
        boolean zBooleanValue;
        String str6;
        String str7;
        XU xu2 = XU.O;
        int i4 = this.c0;
        UG2 ug2 = UG2.a;
        String str8 = " kill=";
        String str9 = " after_ms=";
        if (i4 != 0) {
            if (i4 == 1) {
                Gg3.i(obj);
                objH = obj;
            } else {
                if (i4 == 2) {
                    boolean z10 = this.b0;
                    z2 = this.a0;
                    int i5 = this.U;
                    boolean z11 = this.Z;
                    boolean z12 = this.Y;
                    boolean z13 = this.X;
                    boolean z14 = this.W;
                    int i6 = this.T;
                    C3320cH0 c3320cH1 = (C3320cH0) this.S;
                    yg0 = (YG0) this.d0;
                    Gg3.i(obj);
                    z = z10;
                    objH2 = obj;
                    i2 = i5;
                    i = i6;
                    z5 = z12;
                    c3320cH0 = c3320cH1;
                    z4 = z13;
                    z6 = z11;
                    z3 = z14;
                    if (!((Boolean) objH2).booleanValue() || WM0.w.v(this.f0).s()) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C7269r21 c7269r21 = new C7269r21(this.f0, null);
                    this.d0 = yg0;
                    this.S = c3320cH0;
                    this.T = i;
                    this.W = z3;
                    this.X = z4;
                    this.Y = z5;
                    this.Z = z6;
                    this.U = i2;
                    this.a0 = z2;
                    this.b0 = z;
                    this.V = i3;
                    this.c0 = 3;
                    objH3 = AbstractC5030if3.h(executorC8203uX, c7269r21, this);
                    xu = xu2;
                    if (objH3 == xu) {
                        return xu;
                    }
                    iIntValue = ((Number) objH3).intValue();
                    boolean z15 = z4;
                    jCurrentTimeMillis = System.currentTimeMillis() - yg0.a;
                    if (this.e0.P0) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (i2 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i3 != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    c3320cH0.getClass();
                    if (z7) {
                        xg1 = new XG0(3, "storm");
                    } else {
                        if (!z5) {
                            str = "mic_permission";
                        } else if (z8) {
                            str = "in_call";
                        } else if (z2) {
                            str = "app_locked";
                        } else if (!z9) {
                            str = "free";
                        } else if (iIntValue >= 1) {
                            str = "auto_used";
                        } else if (0 <= jCurrentTimeMillis) {
                            str = "late";
                        } else {
                            str = "late";
                        }
                        if (str == null) {
                            if (z6) {
                                str2 = "app_visible";
                            } else if (i < 30) {
                                str2 = "sdk_below_30";
                            } else {
                                str2 = "mic_type_held";
                            }
                            xg0 = new XG0(1, str2);
                        } else if (z6) {
                            xg0 = new XG0(3, "app_open_".concat(str));
                        } else {
                            xg0 = new XG0(2, str);
                        }
                        xg1 = xg0;
                    }
                    ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                    C7537s21 c7537s21 = new C7537s21(this.f0, null);
                    this.d0 = xg1;
                    this.S = null;
                    this.c0 = 4;
                    objH4 = AbstractC5030if3.h(executorC8203uX2, c7537s21, this);
                    if (objH4 == xu) {
                        return xu;
                    }
                    yg1 = (YG0) objH4;
                    if (yg1 == null) {
                        return ug2;
                    }
                    iC = AbstractC0094Ax.C(xg1.a);
                    if (iC != 0) {
                        str3 = str8;
                        String str10 = str9;
                        if (this.e0.e0) {
                            mayaForegroundService = this.e0;
                            if (mayaForegroundService.P == null) {
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                            } else {
                                File file2 = AbstractC3806e6.a;
                                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                            }
                        } else {
                            File file3 = AbstractC3806e6.a;
                            AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                        }
                    } else if (iC != 1) {
                        str4 = str8;
                        str5 = str9;
                        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                        C8073u21 c8073u21 = new C8073u21(this.f0, yg1, null);
                        this.d0 = xg1;
                        this.S = yg1;
                        this.c0 = 5;
                        objH5 = AbstractC5030if3.h(executorC8203uX3, c8073u21, this);
                        if (objH5 == xu) {
                            return xu;
                        }
                        xg2 = xg1;
                        yg2 = yg1;
                    } else if (iC == 2) {
                        String str11 = xg1.b;
                        File file4 = AbstractC3806e6.a;
                        StringBuilder sbM = AbstractC0094Ax.m("KILL resume how=none why=", str11, str9, AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L));
                        sbM.append(str8);
                        AbstractC0094Ax.y(sbM, yg1.c);
                    }
                    return ug2;
                }
                if (i4 == 3) {
                    i3 = this.V;
                    z = this.b0;
                    z2 = this.a0;
                    i2 = this.U;
                    z6 = this.Z;
                    z5 = this.Y;
                    z4 = this.X;
                    z3 = this.W;
                    i = this.T;
                    c3320cH0 = (C3320cH0) this.S;
                    yg0 = (YG0) this.d0;
                    Gg3.i(obj);
                    ug2 = ug2;
                    str8 = " kill=";
                    str9 = " after_ms=";
                    xu = xu2;
                    objH3 = obj;
                    iIntValue = ((Number) objH3).intValue();
                    boolean z16 = z4;
                    jCurrentTimeMillis = System.currentTimeMillis() - yg0.a;
                    if (this.e0.P0 || C1799Rh1.A(this.f0)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i2 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i3 != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    c3320cH0.getClass();
                    if (z7) {
                        xg1 = new XG0(3, "storm");
                    } else {
                        if (!z5) {
                            str = "mic_permission";
                        } else if (z8) {
                            str = "in_call";
                        } else if (z2) {
                            str = "app_locked";
                        } else if (!z9) {
                            str = "free";
                        } else if (iIntValue >= 1) {
                            str = "auto_used";
                        } else if (0 <= jCurrentTimeMillis || jCurrentTimeMillis >= 180001) {
                            str = "late";
                        } else if (!z) {
                            str = "saver";
                        } else if (!z3) {
                            str = "not_foreground";
                        } else if (z16) {
                            str = (!z6 && i >= 30 && i < 34) ? "mic_unproven" : null;
                        } else {
                            str = "no_mic_type";
                        }
                        if (str == null) {
                            if (z6) {
                                str2 = "app_visible";
                            } else if (i < 30) {
                                str2 = "sdk_below_30";
                            } else {
                                str2 = "mic_type_held";
                            }
                            xg0 = new XG0(1, str2);
                        } else if (z6) {
                            xg0 = new XG0(3, "app_open_".concat(str));
                        } else {
                            xg0 = new XG0(2, str);
                        }
                        xg1 = xg0;
                    }
                    ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                    C7537s21 c7537s22 = new C7537s21(this.f0, null);
                    this.d0 = xg1;
                    this.S = null;
                    this.c0 = 4;
                    objH4 = AbstractC5030if3.h(executorC8203uX4, c7537s22, this);
                    if (objH4 == xu) {
                        return xu;
                    }
                    yg1 = (YG0) objH4;
                    if (yg1 == null) {
                        return ug2;
                    }
                    iC = AbstractC0094Ax.C(xg1.a);
                    if (iC != 0) {
                        str3 = str8;
                        String str12 = str9;
                        if (this.e0.e0) {
                            mayaForegroundService = this.e0;
                            if (mayaForegroundService.P == null) {
                                File file5 = AbstractC3806e6.a;
                                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                            } else {
                                File file6 = AbstractC3806e6.a;
                                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                            }
                        } else {
                            File file7 = AbstractC3806e6.a;
                            AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                        }
                    } else if (iC != 1) {
                        str4 = str8;
                        str5 = str9;
                        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                        C8073u21 c8073u22 = new C8073u21(this.f0, yg1, null);
                        this.d0 = xg1;
                        this.S = yg1;
                        this.c0 = 5;
                        objH5 = AbstractC5030if3.h(executorC8203uX5, c8073u22, this);
                        if (objH5 == xu) {
                            return xu;
                        }
                        xg2 = xg1;
                        yg2 = yg1;
                    } else if (iC == 2) {
                        String str13 = xg1.b;
                        File file8 = AbstractC3806e6.a;
                        StringBuilder sbM2 = AbstractC0094Ax.m("KILL resume how=none why=", str13, str9, AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L));
                        sbM2.append(str8);
                        AbstractC0094Ax.y(sbM2, yg1.c);
                    }
                    return ug2;
                }
                if (i4 == 4) {
                    xg1 = (XG0) this.d0;
                    Gg3.i(obj);
                    ug2 = ug2;
                    str8 = " kill=";
                    str9 = " after_ms=";
                    xu = xu2;
                    objH4 = obj;
                    yg1 = (YG0) objH4;
                    if (yg1 == null) {
                        return ug2;
                    }
                    iC = AbstractC0094Ax.C(xg1.a);
                    if (iC != 0) {
                        str3 = str8;
                        String str14 = str9;
                        if (this.e0.e0) {
                            mayaForegroundService = this.e0;
                            if (mayaForegroundService.P == null || mayaForegroundService.K3()) {
                                File file9 = AbstractC3806e6.a;
                                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                            } else {
                                String str15 = xg1.b;
                                File file10 = AbstractC3806e6.a;
                                StringBuilder sbM3 = AbstractC0094Ax.m("KILL resume how=session why=", str15, str14, AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L));
                                sbM3.append(str3);
                                AbstractC0094Ax.y(sbM3, yg1.c);
                                MayaForegroundService mayaForegroundService2 = this.e0;
                                if (mayaForegroundService2.e0 && mayaForegroundService2.P == null && !mayaForegroundService2.K3()) {
                                    mayaForegroundService2.R5 = 1;
                                    mayaForegroundService2.f0 = false;
                                    mayaForegroundService2.p0 = false;
                                    mayaForegroundService2.H4 = System.currentTimeMillis();
                                    mayaForegroundService2.J4 = mayaForegroundService2.H4;
                                    try {
                                        SharedPreferences sharedPreferences = mayaForegroundService2.getApplicationContext().getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
                                        sharedPreferences.edit().putInt("auto_resumes", sharedPreferences.getInt("auto_resumes", 0) + 1).apply();
                                    } catch (Throwable unused) {
                                    }
                                    MayaForegroundService.G3(mayaForegroundService2, false, false, 3);
                                    mayaForegroundService2.g4(0);
                                }
                            }
                        } else {
                            File file11 = AbstractC3806e6.a;
                            AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                        }
                    } else if (iC != 1) {
                        str4 = str8;
                        str5 = str9;
                        ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                        C8073u21 c8073u23 = new C8073u21(this.f0, yg1, null);
                        this.d0 = xg1;
                        this.S = yg1;
                        this.c0 = 5;
                        objH5 = AbstractC5030if3.h(executorC8203uX6, c8073u23, this);
                        if (objH5 == xu) {
                            return xu;
                        }
                        xg2 = xg1;
                        yg2 = yg1;
                    } else if (iC == 2) {
                        String str16 = xg1.b;
                        File file12 = AbstractC3806e6.a;
                        StringBuilder sbM4 = AbstractC0094Ax.m("KILL resume how=none why=", str16, str9, AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L));
                        sbM4.append(str8);
                        AbstractC0094Ax.y(sbM4, yg1.c);
                    }
                    return ug2;
                }
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yg2 = (YG0) this.S;
                xg2 = (XG0) this.d0;
                Gg3.i(obj);
                objH5 = obj;
                ug2 = ug2;
                str4 = " kill=";
                str5 = " after_ms=";
            }
            zBooleanValue = ((Boolean) objH5).booleanValue();
            if (zBooleanValue) {
                str6 = "notification";
            } else {
                str6 = "none";
            }
            if (zBooleanValue) {
                str7 = xg2.b;
            } else {
                str7 = "notifications_off";
            }
            File file13 = AbstractC3806e6.a;
            long jC = AbstractC9316yf3.c(System.currentTimeMillis() - yg2.a, 0L);
            StringBuilder sbN = AbstractC0094Ax.n("KILL resume how=", str6, " why=", str7, str5);
            sbN.append(jC);
            sbN.append(str4);
            AbstractC0094Ax.y(sbN, yg2.c);
            return ug2;
        }
        Gg3.i(obj);
        WU wu = (WU) this.d0;
        ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
        C7805t21 c7805t21 = new C7805t21(this.f0, null);
        this.d0 = wu;
        this.c0 = 1;
        objH = AbstractC5030if3.h(executorC8203uX7, c7805t21, this);
        if (objH == xu2) {
            return xu2;
        }
        YG0 yg3 = (YG0) objH;
        if (yg3 == null) {
            return ug2;
        }
        C3320cH0 c3320cH2 = C3320cH0.a;
        int i7 = Build.VERSION.SDK_INT;
        boolean z17 = this.e0.K5;
        boolean z18 = this.e0.F5;
        boolean zV2 = this.e0.v2();
        C7324rE0 c7324rE0 = MainActivity.n0;
        boolean z19 = MainActivity.o0;
        int i8 = (this.e0.n2() || this.e0.t0) ? 1 : 0;
        try {
            C0442Eg c0442Eg = C0442Eg.a;
            nu1 = Boolean.valueOf(C0442Eg.b.d() && C0442Eg.b.j());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) nu1).booleanValue();
        boolean zX2 = this.e0.x2();
        ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
        C7002q21 c7002q21 = new C7002q21(this.f0, null);
        this.d0 = yg3;
        this.S = c3320cH2;
        this.T = i7;
        this.W = z17;
        this.X = z18;
        this.Y = zV2;
        this.Z = z19;
        this.U = i8;
        this.a0 = zBooleanValue2;
        this.b0 = zX2;
        this.c0 = 2;
        objH2 = AbstractC5030if3.h(executorC8203uX8, c7002q21, this);
        if (objH2 == xu2) {
            return xu2;
        }
        z = zX2;
        yg0 = yg3;
        z2 = zBooleanValue2;
        c3320cH0 = c3320cH2;
        i = i7;
        z3 = z17;
        int i9 = i8;
        z4 = z18;
        i2 = i9;
        z5 = zV2;
        z6 = z19;
        if (((Boolean) objH2).booleanValue()) {
            i3 = 1;
        } else {
            i3 = 1;
        }
        ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
        C7269r21 c7269r22 = new C7269r21(this.f0, null);
        this.d0 = yg0;
        this.S = c3320cH0;
        this.T = i;
        this.W = z3;
        this.X = z4;
        this.Y = z5;
        this.Z = z6;
        this.U = i2;
        this.a0 = z2;
        this.b0 = z;
        this.V = i3;
        this.c0 = 3;
        objH3 = AbstractC5030if3.h(executorC8203uX9, c7269r22, this);
        xu = xu2;
        if (objH3 == xu) {
            return xu;
        }
        iIntValue = ((Number) objH3).intValue();
        boolean z110 = z4;
        jCurrentTimeMillis = System.currentTimeMillis() - yg0.a;
        if (this.e0.P0) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (i2 != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (i3 != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        c3320cH0.getClass();
        if (z7) {
            xg1 = new XG0(3, "storm");
        } else {
            if (!z5) {
                str = "mic_permission";
            } else if (z8) {
                str = "in_call";
            } else if (z2) {
                str = "app_locked";
            } else if (!z9) {
                str = "free";
            } else if (iIntValue >= 1) {
                str = "auto_used";
            } else if (0 <= jCurrentTimeMillis) {
                str = "late";
            } else {
                str = "late";
            }
            if (str == null) {
                if (z6) {
                    str2 = "app_visible";
                } else if (i < 30) {
                    str2 = "sdk_below_30";
                } else {
                    str2 = "mic_type_held";
                }
                xg0 = new XG0(1, str2);
            } else if (z6) {
                xg0 = new XG0(3, "app_open_".concat(str));
            } else {
                xg0 = new XG0(2, str);
            }
            xg1 = xg0;
        }
        ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
        C7537s21 c7537s23 = new C7537s21(this.f0, null);
        this.d0 = xg1;
        this.S = null;
        this.c0 = 4;
        objH4 = AbstractC5030if3.h(executorC8203uX10, c7537s23, this);
        if (objH4 == xu) {
            return xu;
        }
        yg1 = (YG0) objH4;
        if (yg1 == null) {
            return ug2;
        }
        iC = AbstractC0094Ax.C(xg1.a);
        if (iC != 0) {
            str3 = str8;
            String str17 = str9;
            if (this.e0.e0) {
                mayaForegroundService = this.e0;
                if (mayaForegroundService.P == null) {
                    File file14 = AbstractC3806e6.a;
                    AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                } else {
                    File file15 = AbstractC3806e6.a;
                    AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
                }
            } else {
                File file16 = AbstractC3806e6.a;
                AbstractC0094Ax.y(AbstractC2868ab2.a(AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L), "KILL resume how=none why=busy after_ms=", str3), yg1.c);
            }
        } else if (iC != 1) {
            str4 = str8;
            str5 = str9;
            ExecutorC8203uX executorC8203uX11 = AbstractC5651l00.b;
            C8073u21 c8073u24 = new C8073u21(this.f0, yg1, null);
            this.d0 = xg1;
            this.S = yg1;
            this.c0 = 5;
            objH5 = AbstractC5030if3.h(executorC8203uX11, c8073u24, this);
            if (objH5 == xu) {
                return xu;
            }
            xg2 = xg1;
            yg2 = yg1;
            zBooleanValue = ((Boolean) objH5).booleanValue();
            if (zBooleanValue) {
                str6 = "notification";
            } else {
                str6 = "none";
            }
            if (zBooleanValue) {
                str7 = xg2.b;
            } else {
                str7 = "notifications_off";
            }
            File file17 = AbstractC3806e6.a;
            long jC2 = AbstractC9316yf3.c(System.currentTimeMillis() - yg2.a, 0L);
            StringBuilder sbN2 = AbstractC0094Ax.n("KILL resume how=", str6, " why=", str7, str5);
            sbN2.append(jC2);
            sbN2.append(str4);
            AbstractC0094Ax.y(sbN2, yg2.c);
        } else if (iC == 2) {
            String str18 = xg1.b;
            File file18 = AbstractC3806e6.a;
            StringBuilder sbM5 = AbstractC0094Ax.m("KILL resume how=none why=", str18, str9, AbstractC9316yf3.c(System.currentTimeMillis() - yg1.a, 0L));
            sbM5.append(str8);
            AbstractC0094Ax.y(sbM5, yg1.c);
        }
        return ug2;
    }
}
