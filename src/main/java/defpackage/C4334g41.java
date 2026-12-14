package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: g41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4334g41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Object T;
    public Object U;
    public int V;
    public boolean W;
    public int X;
    public final /* synthetic */ MayaForegroundService Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4334g41(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.Y = mayaForegroundService;
        this.Z = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4334g41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4334g41(interfaceC4174fU, this.Y, this.Z);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021f  */
    /* JADX WARN: Code duplicated, block: B:105:0x022f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x023c  */
    /* JADX WARN: Code duplicated, block: B:111:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0243  */
    /* JADX WARN: Code duplicated, block: B:115:0x025b  */
    /* JADX WARN: Code duplicated, block: B:116:0x025e  */
    /* JADX WARN: Code duplicated, block: B:118:0x026d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0288  */
    /* JADX WARN: Code duplicated, block: B:123:0x028e  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:140:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:150:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:153:0x0388  */
    /* JADX WARN: Code duplicated, block: B:155:0x038e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0397  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:164:0x03bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:169:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:175:0x0294 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00df A[PHI: r3
  0x00df: PHI (r3v8 fb1) = (r3v6 fb1), (r3v11 fb1) binds: [B:19:0x00bb, B:24:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0113  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x015f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:62:0x0181 A[LOOP:0: B:57:0x016b->B:62:0x0181, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0185  */
    /* JADX WARN: Code duplicated, block: B:65:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0200  */
    /* JADX WARN: Code duplicated, block: B:97:0x0210  */
    /* JADX WARN: Code duplicated, block: B:99:0x0213  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objD;
        C4205fb1 c4205fb1;
        Object objT;
        C4205fb1 c4205fb2;
        int i;
        boolean z;
        String str;
        Object objH;
        String str2;
        String str3;
        int i2;
        String str4;
        C4205fb1 c4205fb3;
        String strH;
        Object objH2;
        String str5;
        String str6;
        String str7;
        int i3;
        Object objH3;
        C4205fb1 c4205fb4;
        String str8;
        boolean zBooleanValue;
        MayaForegroundService mayaForegroundService;
        Object objI;
        MayaForegroundService mayaForegroundService2;
        String str9;
        MayaForegroundService mayaForegroundService3;
        C3937eb1 c3937eb1;
        MayaForegroundService mayaForegroundService4;
        C5592kl2 c5592kl2C;
        boolean z2;
        C2020Tk2 c2020Tk2;
        C2020Tk2 c2020Tk3;
        DQ2 dq2;
        String str10;
        boolean z3;
        C5592kl2 c5592kl2;
        String strI2;
        String strI3;
        MayaForegroundService mayaForegroundService5;
        C3937eb1 c3937eb2;
        C4522gl2 c4522gl2;
        XU xu = XU.O;
        switch (this.X) {
            case 0:
                Gg3.i(obj);
                S72 s72D = S72.g.d(this.Y.getApplicationContext());
                this.X = 1;
                objD = AbstractC7301r83.d(s72D.f, this);
                if (objD == xu) {
                    return xu;
                }
                c4205fb1 = (C4205fb1) objD;
                if (C7273r30.c.z(this.Y.getApplicationContext()).a()) {
                    WM0 wm0V = WM0.w.v(this.Y.getApplicationContext());
                    this.S = c4205fb1;
                    this.X = 2;
                    objT = wm0V.t(this);
                    if (objT == xu) {
                        return xu;
                    }
                    if (((Boolean) objT).booleanValue()) {
                        c4205fb2 = c4205fb1;
                        i = 1;
                    } else {
                        c4205fb2 = c4205fb1;
                        i = 0;
                    }
                } else {
                    c4205fb2 = c4205fb1;
                    i = 0;
                }
                MayaForegroundService mayaForegroundService6 = this.Y;
                GD0 gd0 = MayaForegroundService.T5;
                C7504rv c7504rvL2 = mayaForegroundService6.l2();
                if (i == 0) {
                    c4205fb2.getClass();
                    z = true;
                } else {
                    z = false;
                }
                c4205fb2.getClass();
                c7504rvL2.p = z;
                c7504rvL2.q = AbstractC9316yf3.i(90, 0, 100);
                if (c4205fb2.k && i == 0) {
                    return UG2.a;
                }
                str = this.Z;
                if ((str != null || AbstractC8011tn2.o(str)) && this.Y.X3 == null) {
                    this.S = c4205fb2;
                    this.V = i;
                    this.X = 3;
                    if (R03.b(400L, this) == xu) {
                        return xu;
                    }
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C3798e41 c3798e41 = new C3798e41(null, this.Y, this.Z);
                this.S = c4205fb2;
                this.V = i;
                this.X = 4;
                objH = AbstractC5030if3.h(executorC8203uX, c3798e41, this);
                if (objH == xu) {
                    return xu;
                }
                C5911ly1 c5911ly1 = (C5911ly1) objH;
                str2 = (String) c5911ly1.O;
                str3 = (String) c5911ly1.P;
                if (str3 == null) {
                    MayaForegroundService mayaForegroundService7 = this.Y;
                    this.S = c4205fb2;
                    this.T = str2;
                    this.U = str3;
                    this.V = i;
                    this.X = 5;
                    objH2 = MayaForegroundService.h(mayaForegroundService7, this);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c4205fb3 = c4205fb2;
                    str5 = str3;
                    str6 = str2;
                    str7 = (String) objH2;
                    if (str7 != null) {
                        i3 = 0;
                        while (true) {
                            if (i3 < str7.length()) {
                                if (str6 == null) {
                                    strH = str7;
                                } else {
                                    strH = str6;
                                }
                                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                                C4066f41 c4066f41 = new C4066f41(null, this.Y, str7);
                                this.S = c4205fb3;
                                this.T = strH;
                                this.U = null;
                                this.V = i;
                                this.X = 6;
                                objH3 = AbstractC5030if3.h(executorC8203uX2, c4066f41, this);
                                if (objH3 == xu) {
                                    return xu;
                                }
                                c4205fb4 = c4205fb3;
                                String str11 = (String) objH3;
                                c4205fb3 = c4205fb4;
                                i2 = i;
                                str4 = str11;
                            } else if (Character.isLetter(str7.charAt(i3))) {
                                i2 = i;
                                strH = str6;
                                str4 = str7;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        i2 = i;
                        str4 = str5;
                        strH = str6;
                    }
                } else {
                    i2 = i;
                    str4 = str3;
                    c4205fb3 = c4205fb2;
                    strH = str2;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0 && this.Y.P != null && (enumC5004ia1 == EnumC5004ia1.Q || enumC5004ia1 == EnumC5004ia1.R)) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue && !this.Y.e0) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService8 = this.Y;
                    mayaForegroundService8.u0 = new EU(c3937eb1, z2, mayaForegroundService8);
                    C7504rv c7504rvL3 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL3.t = str4;
                    c7504rvL3.s.clear();
                    c7504rvL3.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL4 = this.Y.l2();
                    c4522gl2 = c7504rvL4.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl3 = new C4522gl2(c7504rvL4.a);
                    c7504rvL4.r = c4522gl3;
                    AbstractC5030if3.f(c7504rvL4.d, null, 0, new C7237qv(c4522gl3, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService9 = this.Y;
                        C5911ly1[] c5911ly1Arr = {new C5911ly1("name", str4)};
                        mayaForegroundService9.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService10 = this.Y;
                    C5911ly1[] c5911ly1Arr2 = {new C5911ly1("who", strI2)};
                    mayaForegroundService10.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr2);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null || mayaForegroundService3.e0) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = this.Y.P;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service2 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io1 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io1.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io1.t = "call";
                c0892Io1.k = 1;
                c0892Io1.d(2, true);
                c0892Io1.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service);
                c0892Io1.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service2);
                notificationManager.notify(23, c0892Io1.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService11 = this.Y;
                mayaForegroundService11.u0 = new EU(c3937eb1, z2, mayaForegroundService11);
                C7504rv c7504rvL5 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL5.t = str4;
                c7504rvL5.s.clear();
                c7504rvL5.u = EnumC0714Gw.Q;
                C7504rv c7504rvL6 = this.Y.l2();
                c4522gl2 = c7504rvL6.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl4 = new C4522gl2(c7504rvL6.a);
                c7504rvL6.r = c4522gl4;
                AbstractC5030if3.f(c7504rvL6.d, null, 0, new C7237qv(c4522gl4, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 1:
                Gg3.i(obj);
                objD = obj;
                c4205fb1 = (C4205fb1) objD;
                if (C7273r30.c.z(this.Y.getApplicationContext()).a()) {
                    WM0 wm0V2 = WM0.w.v(this.Y.getApplicationContext());
                    this.S = c4205fb1;
                    this.X = 2;
                    objT = wm0V2.t(this);
                    if (objT == xu) {
                        return xu;
                    }
                    if (((Boolean) objT).booleanValue()) {
                        c4205fb2 = c4205fb1;
                        i = 1;
                    } else {
                        c4205fb2 = c4205fb1;
                        i = 0;
                    }
                } else {
                    c4205fb2 = c4205fb1;
                    i = 0;
                }
                MayaForegroundService mayaForegroundService12 = this.Y;
                GD0 gd1 = MayaForegroundService.T5;
                C7504rv c7504rvL7 = mayaForegroundService12.l2();
                if (i == 0) {
                    c4205fb2.getClass();
                    z = true;
                } else {
                    z = false;
                }
                c4205fb2.getClass();
                c7504rvL7.p = z;
                c7504rvL7.q = AbstractC9316yf3.i(90, 0, 100);
                if (c4205fb2.k) {
                }
                str = this.Z;
                if (str != null) {
                    this.S = c4205fb2;
                    this.V = i;
                    this.X = 3;
                    if (R03.b(400L, this) == xu) {
                        return xu;
                    }
                } else {
                    this.S = c4205fb2;
                    this.V = i;
                    this.X = 3;
                    if (R03.b(400L, this) == xu) {
                        return xu;
                    }
                }
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                C3798e41 c3798e42 = new C3798e41(null, this.Y, this.Z);
                this.S = c4205fb2;
                this.V = i;
                this.X = 4;
                objH = AbstractC5030if3.h(executorC8203uX3, c3798e42, this);
                if (objH == xu) {
                    return xu;
                }
                C5911ly1 c5911ly2 = (C5911ly1) objH;
                str2 = (String) c5911ly2.O;
                str3 = (String) c5911ly2.P;
                if (str3 == null) {
                    MayaForegroundService mayaForegroundService13 = this.Y;
                    this.S = c4205fb2;
                    this.T = str2;
                    this.U = str3;
                    this.V = i;
                    this.X = 5;
                    objH2 = MayaForegroundService.h(mayaForegroundService13, this);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c4205fb3 = c4205fb2;
                    str5 = str3;
                    str6 = str2;
                    str7 = (String) objH2;
                    if (str7 != null) {
                        i3 = 0;
                        while (true) {
                            if (i3 < str7.length()) {
                                if (str6 == null) {
                                    strH = str7;
                                } else {
                                    strH = str6;
                                }
                                ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                                C4066f41 c4066f42 = new C4066f41(null, this.Y, str7);
                                this.S = c4205fb3;
                                this.T = strH;
                                this.U = null;
                                this.V = i;
                                this.X = 6;
                                objH3 = AbstractC5030if3.h(executorC8203uX4, c4066f42, this);
                                if (objH3 == xu) {
                                    return xu;
                                }
                                c4205fb4 = c4205fb3;
                                String str12 = (String) objH3;
                                c4205fb3 = c4205fb4;
                                i2 = i;
                                str4 = str12;
                            } else if (Character.isLetter(str7.charAt(i3))) {
                                i2 = i;
                                strH = str6;
                                str4 = str7;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        i2 = i;
                        str4 = str5;
                        strH = str6;
                    }
                } else {
                    i2 = i;
                    str4 = str3;
                    c4205fb3 = c4205fb2;
                    strH = str2;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia2 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService14 = this.Y;
                    mayaForegroundService14.u0 = new EU(c3937eb1, z2, mayaForegroundService14);
                    C7504rv c7504rvL8 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL8.t = str4;
                    c7504rvL8.s.clear();
                    c7504rvL8.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL9 = this.Y.l2();
                    c4522gl2 = c7504rvL9.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl5 = new C4522gl2(c7504rvL9.a);
                    c7504rvL9.r = c4522gl5;
                    AbstractC5030if3.f(c7504rvL9.d, null, 0, new C7237qv(c4522gl5, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService15 = this.Y;
                        C5911ly1[] c5911ly1Arr3 = {new C5911ly1("name", str4)};
                        mayaForegroundService15.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr3);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService16 = this.Y;
                    C5911ly1[] c5911ly1Arr4 = {new C5911ly1("who", strI2)};
                    mayaForegroundService16.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr4);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager2 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager2.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service3 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service4 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io2 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io2.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io2.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io2.t = "call";
                c0892Io2.k = 1;
                c0892Io2.d(2, true);
                c0892Io2.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service3);
                c0892Io2.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service4);
                notificationManager2.notify(23, c0892Io2.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService17 = this.Y;
                mayaForegroundService17.u0 = new EU(c3937eb1, z2, mayaForegroundService17);
                C7504rv c7504rvL10 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL10.t = str4;
                c7504rvL10.s.clear();
                c7504rvL10.u = EnumC0714Gw.Q;
                C7504rv c7504rvL11 = this.Y.l2();
                c4522gl2 = c7504rvL11.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl6 = new C4522gl2(c7504rvL11.a);
                c7504rvL11.r = c4522gl6;
                AbstractC5030if3.f(c7504rvL11.d, null, 0, new C7237qv(c4522gl6, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 2:
                c4205fb1 = (C4205fb1) this.S;
                Gg3.i(obj);
                objT = obj;
                if (((Boolean) objT).booleanValue()) {
                    c4205fb2 = c4205fb1;
                    i = 1;
                } else {
                    c4205fb2 = c4205fb1;
                    i = 0;
                }
                MayaForegroundService mayaForegroundService18 = this.Y;
                GD0 gd2 = MayaForegroundService.T5;
                C7504rv c7504rvL12 = mayaForegroundService18.l2();
                if (i == 0) {
                    c4205fb2.getClass();
                    z = true;
                } else {
                    z = false;
                }
                c4205fb2.getClass();
                c7504rvL12.p = z;
                c7504rvL12.q = AbstractC9316yf3.i(90, 0, 100);
                if (c4205fb2.k) {
                }
                str = this.Z;
                if (str != null) {
                    this.S = c4205fb2;
                    this.V = i;
                    this.X = 3;
                    if (R03.b(400L, this) == xu) {
                        return xu;
                    }
                } else {
                    this.S = c4205fb2;
                    this.V = i;
                    this.X = 3;
                    if (R03.b(400L, this) == xu) {
                        return xu;
                    }
                }
                ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                C3798e41 c3798e43 = new C3798e41(null, this.Y, this.Z);
                this.S = c4205fb2;
                this.V = i;
                this.X = 4;
                objH = AbstractC5030if3.h(executorC8203uX5, c3798e43, this);
                if (objH == xu) {
                    return xu;
                }
                C5911ly1 c5911ly3 = (C5911ly1) objH;
                str2 = (String) c5911ly3.O;
                str3 = (String) c5911ly3.P;
                if (str3 == null) {
                    MayaForegroundService mayaForegroundService19 = this.Y;
                    this.S = c4205fb2;
                    this.T = str2;
                    this.U = str3;
                    this.V = i;
                    this.X = 5;
                    objH2 = MayaForegroundService.h(mayaForegroundService19, this);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c4205fb3 = c4205fb2;
                    str5 = str3;
                    str6 = str2;
                    str7 = (String) objH2;
                    if (str7 != null) {
                        i3 = 0;
                        while (true) {
                            if (i3 < str7.length()) {
                                if (str6 == null) {
                                    strH = str7;
                                } else {
                                    strH = str6;
                                }
                                ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                                C4066f41 c4066f43 = new C4066f41(null, this.Y, str7);
                                this.S = c4205fb3;
                                this.T = strH;
                                this.U = null;
                                this.V = i;
                                this.X = 6;
                                objH3 = AbstractC5030if3.h(executorC8203uX6, c4066f43, this);
                                if (objH3 == xu) {
                                    return xu;
                                }
                                c4205fb4 = c4205fb3;
                                String str13 = (String) objH3;
                                c4205fb3 = c4205fb4;
                                i2 = i;
                                str4 = str13;
                            } else if (Character.isLetter(str7.charAt(i3))) {
                                i2 = i;
                                strH = str6;
                                str4 = str7;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        i2 = i;
                        str4 = str5;
                        strH = str6;
                    }
                } else {
                    i2 = i;
                    str4 = str3;
                    c4205fb3 = c4205fb2;
                    strH = str2;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi2 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia3 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService110 = this.Y;
                    mayaForegroundService110.u0 = new EU(c3937eb1, z2, mayaForegroundService110);
                    C7504rv c7504rvL13 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL13.t = str4;
                    c7504rvL13.s.clear();
                    c7504rvL13.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL14 = this.Y.l2();
                    c4522gl2 = c7504rvL14.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl7 = new C4522gl2(c7504rvL14.a);
                    c7504rvL14.r = c4522gl7;
                    AbstractC5030if3.f(c7504rvL14.d, null, 0, new C7237qv(c4522gl7, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService111 = this.Y;
                        C5911ly1[] c5911ly1Arr5 = {new C5911ly1("name", str4)};
                        mayaForegroundService111.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr5);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService112 = this.Y;
                    C5911ly1[] c5911ly1Arr6 = {new C5911ly1("who", strI2)};
                    mayaForegroundService112.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr6);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager3 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager3.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service5 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service6 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io3 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io3.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io3.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io3.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io3.t = "call";
                c0892Io3.k = 1;
                c0892Io3.d(2, true);
                c0892Io3.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service5);
                c0892Io3.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service6);
                notificationManager3.notify(23, c0892Io3.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService113 = this.Y;
                mayaForegroundService113.u0 = new EU(c3937eb1, z2, mayaForegroundService113);
                C7504rv c7504rvL15 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL15.t = str4;
                c7504rvL15.s.clear();
                c7504rvL15.u = EnumC0714Gw.Q;
                C7504rv c7504rvL16 = this.Y.l2();
                c4522gl2 = c7504rvL16.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl8 = new C4522gl2(c7504rvL16.a);
                c7504rvL16.r = c4522gl8;
                AbstractC5030if3.f(c7504rvL16.d, null, 0, new C7237qv(c4522gl8, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 3:
                i = this.V;
                c4205fb2 = (C4205fb1) this.S;
                Gg3.i(obj);
                ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                C3798e41 c3798e44 = new C3798e41(null, this.Y, this.Z);
                this.S = c4205fb2;
                this.V = i;
                this.X = 4;
                objH = AbstractC5030if3.h(executorC8203uX7, c3798e44, this);
                if (objH == xu) {
                    return xu;
                }
                C5911ly1 c5911ly4 = (C5911ly1) objH;
                str2 = (String) c5911ly4.O;
                str3 = (String) c5911ly4.P;
                if (str3 == null) {
                    MayaForegroundService mayaForegroundService114 = this.Y;
                    this.S = c4205fb2;
                    this.T = str2;
                    this.U = str3;
                    this.V = i;
                    this.X = 5;
                    objH2 = MayaForegroundService.h(mayaForegroundService114, this);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c4205fb3 = c4205fb2;
                    str5 = str3;
                    str6 = str2;
                    str7 = (String) objH2;
                    if (str7 != null) {
                        i3 = 0;
                        while (true) {
                            if (i3 < str7.length()) {
                                if (str6 == null) {
                                    strH = str7;
                                } else {
                                    strH = str6;
                                }
                                ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                                C4066f41 c4066f44 = new C4066f41(null, this.Y, str7);
                                this.S = c4205fb3;
                                this.T = strH;
                                this.U = null;
                                this.V = i;
                                this.X = 6;
                                objH3 = AbstractC5030if3.h(executorC8203uX8, c4066f44, this);
                                if (objH3 == xu) {
                                    return xu;
                                }
                                c4205fb4 = c4205fb3;
                                String str14 = (String) objH3;
                                c4205fb3 = c4205fb4;
                                i2 = i;
                                str4 = str14;
                            } else if (Character.isLetter(str7.charAt(i3))) {
                                i2 = i;
                                strH = str6;
                                str4 = str7;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        i2 = i;
                        str4 = str5;
                        strH = str6;
                    }
                } else {
                    i2 = i;
                    str4 = str3;
                    c4205fb3 = c4205fb2;
                    strH = str2;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi3 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia4 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService115 = this.Y;
                    mayaForegroundService115.u0 = new EU(c3937eb1, z2, mayaForegroundService115);
                    C7504rv c7504rvL17 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL17.t = str4;
                    c7504rvL17.s.clear();
                    c7504rvL17.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL18 = this.Y.l2();
                    c4522gl2 = c7504rvL18.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl9 = new C4522gl2(c7504rvL18.a);
                    c7504rvL18.r = c4522gl9;
                    AbstractC5030if3.f(c7504rvL18.d, null, 0, new C7237qv(c4522gl9, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService116 = this.Y;
                        C5911ly1[] c5911ly1Arr7 = {new C5911ly1("name", str4)};
                        mayaForegroundService116.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr7);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService117 = this.Y;
                    C5911ly1[] c5911ly1Arr8 = {new C5911ly1("who", strI2)};
                    mayaForegroundService117.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr8);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager4 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager4.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service7 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service8 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io4 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io4.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io4.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io4.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io4.t = "call";
                c0892Io4.k = 1;
                c0892Io4.d(2, true);
                c0892Io4.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service7);
                c0892Io4.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service8);
                notificationManager4.notify(23, c0892Io4.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService118 = this.Y;
                mayaForegroundService118.u0 = new EU(c3937eb1, z2, mayaForegroundService118);
                C7504rv c7504rvL19 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL19.t = str4;
                c7504rvL19.s.clear();
                c7504rvL19.u = EnumC0714Gw.Q;
                C7504rv c7504rvL110 = this.Y.l2();
                c4522gl2 = c7504rvL110.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl10 = new C4522gl2(c7504rvL110.a);
                c7504rvL110.r = c4522gl10;
                AbstractC5030if3.f(c7504rvL110.d, null, 0, new C7237qv(c4522gl10, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 4:
                i = this.V;
                c4205fb2 = (C4205fb1) this.S;
                Gg3.i(obj);
                objH = obj;
                C5911ly1 c5911ly5 = (C5911ly1) objH;
                str2 = (String) c5911ly5.O;
                str3 = (String) c5911ly5.P;
                if (str3 == null) {
                    MayaForegroundService mayaForegroundService119 = this.Y;
                    this.S = c4205fb2;
                    this.T = str2;
                    this.U = str3;
                    this.V = i;
                    this.X = 5;
                    objH2 = MayaForegroundService.h(mayaForegroundService119, this);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c4205fb3 = c4205fb2;
                    str5 = str3;
                    str6 = str2;
                    str7 = (String) objH2;
                    if (str7 != null) {
                        i3 = 0;
                        while (true) {
                            if (i3 < str7.length()) {
                                if (str6 == null) {
                                    strH = str7;
                                } else {
                                    strH = str6;
                                }
                                ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                                C4066f41 c4066f45 = new C4066f41(null, this.Y, str7);
                                this.S = c4205fb3;
                                this.T = strH;
                                this.U = null;
                                this.V = i;
                                this.X = 6;
                                objH3 = AbstractC5030if3.h(executorC8203uX9, c4066f45, this);
                                if (objH3 == xu) {
                                    return xu;
                                }
                                c4205fb4 = c4205fb3;
                                String str15 = (String) objH3;
                                c4205fb3 = c4205fb4;
                                i2 = i;
                                str4 = str15;
                            } else if (Character.isLetter(str7.charAt(i3))) {
                                i2 = i;
                                strH = str6;
                                str4 = str7;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        i2 = i;
                        str4 = str5;
                        strH = str6;
                    }
                } else {
                    i2 = i;
                    str4 = str3;
                    c4205fb3 = c4205fb2;
                    strH = str2;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi4 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia5 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService1110 = this.Y;
                    mayaForegroundService1110.u0 = new EU(c3937eb1, z2, mayaForegroundService1110);
                    C7504rv c7504rvL111 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL111.t = str4;
                    c7504rvL111.s.clear();
                    c7504rvL111.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL112 = this.Y.l2();
                    c4522gl2 = c7504rvL112.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl11 = new C4522gl2(c7504rvL112.a);
                    c7504rvL112.r = c4522gl11;
                    AbstractC5030if3.f(c7504rvL112.d, null, 0, new C7237qv(c4522gl11, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService1111 = this.Y;
                        C5911ly1[] c5911ly1Arr9 = {new C5911ly1("name", str4)};
                        mayaForegroundService1111.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr9);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService1112 = this.Y;
                    C5911ly1[] c5911ly1Arr10 = {new C5911ly1("who", strI2)};
                    mayaForegroundService1112.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr10);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager5 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager5.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service9 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service10 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io5 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io5.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io5.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io5.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io5.t = "call";
                c0892Io5.k = 1;
                c0892Io5.d(2, true);
                c0892Io5.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service9);
                c0892Io5.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service10);
                notificationManager5.notify(23, c0892Io5.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService1113 = this.Y;
                mayaForegroundService1113.u0 = new EU(c3937eb1, z2, mayaForegroundService1113);
                C7504rv c7504rvL113 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL113.t = str4;
                c7504rvL113.s.clear();
                c7504rvL113.u = EnumC0714Gw.Q;
                C7504rv c7504rvL114 = this.Y.l2();
                c4522gl2 = c7504rvL114.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl12 = new C4522gl2(c7504rvL114.a);
                c7504rvL114.r = c4522gl12;
                AbstractC5030if3.f(c7504rvL114.d, null, 0, new C7237qv(c4522gl12, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 5:
                i = this.V;
                str5 = (String) this.U;
                str6 = (String) this.T;
                c4205fb3 = (C4205fb1) this.S;
                Gg3.i(obj);
                objH2 = obj;
                str7 = (String) objH2;
                if (str7 != null) {
                    i3 = 0;
                    while (true) {
                        if (i3 < str7.length()) {
                            if (str6 == null) {
                                strH = str7;
                            } else {
                                strH = str6;
                            }
                            ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
                            C4066f41 c4066f46 = new C4066f41(null, this.Y, str7);
                            this.S = c4205fb3;
                            this.T = strH;
                            this.U = null;
                            this.V = i;
                            this.X = 6;
                            objH3 = AbstractC5030if3.h(executorC8203uX10, c4066f46, this);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c4205fb4 = c4205fb3;
                            String str16 = (String) objH3;
                            c4205fb3 = c4205fb4;
                            i2 = i;
                            str4 = str16;
                        } else if (Character.isLetter(str7.charAt(i3))) {
                            i2 = i;
                            strH = str6;
                            str4 = str7;
                        } else {
                            i3++;
                        }
                    }
                } else {
                    i2 = i;
                    str4 = str5;
                    strH = str6;
                }
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi5 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia6 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService1114 = this.Y;
                    mayaForegroundService1114.u0 = new EU(c3937eb1, z2, mayaForegroundService1114);
                    C7504rv c7504rvL115 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL115.t = str4;
                    c7504rvL115.s.clear();
                    c7504rvL115.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL116 = this.Y.l2();
                    c4522gl2 = c7504rvL116.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl13 = new C4522gl2(c7504rvL116.a);
                    c7504rvL116.r = c4522gl13;
                    AbstractC5030if3.f(c7504rvL116.d, null, 0, new C7237qv(c4522gl13, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService1115 = this.Y;
                        C5911ly1[] c5911ly1Arr11 = {new C5911ly1("name", str4)};
                        mayaForegroundService1115.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr11);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService1116 = this.Y;
                    C5911ly1[] c5911ly1Arr12 = {new C5911ly1("who", strI2)};
                    mayaForegroundService1116.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr12);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager6 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager6.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service11 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service12 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io6 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io6.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io6.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io6.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io6.t = "call";
                c0892Io6.k = 1;
                c0892Io6.d(2, true);
                c0892Io6.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service11);
                c0892Io6.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service12);
                notificationManager6.notify(23, c0892Io6.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService1117 = this.Y;
                mayaForegroundService1117.u0 = new EU(c3937eb1, z2, mayaForegroundService1117);
                C7504rv c7504rvL117 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL117.t = str4;
                c7504rvL117.s.clear();
                c7504rvL117.u = EnumC0714Gw.Q;
                C7504rv c7504rvL118 = this.Y.l2();
                c4522gl2 = c7504rvL118.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl14 = new C4522gl2(c7504rvL118.a);
                c7504rvL118.r = c4522gl14;
                AbstractC5030if3.f(c7504rvL118.d, null, 0, new C7237qv(c4522gl14, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 6:
                i = this.V;
                strH = (String) this.T;
                c4205fb4 = (C4205fb1) this.S;
                Gg3.i(obj);
                objH3 = obj;
                String str17 = (String) objH3;
                c4205fb3 = c4205fb4;
                i2 = i;
                str4 = str17;
                str8 = this.Z;
                if (str8 != null) {
                    AbstractC8011tn2.o(str8);
                }
                if (strH != null) {
                    AbstractC8011tn2.o(strH);
                }
                InterfaceC0139Bi0 interfaceC0139Bi6 = MayaNotificationListener.O;
                C7324rE0.z(this.Y.getApplicationContext());
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (i2 != 0) {
                    mayaForegroundService2 = this.Y;
                    str9 = c4205fb3.h;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 7;
                    if (MayaForegroundService.W(mayaForegroundService2, strH, str4, str9, this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                EnumC5004ia1 enumC5004ia7 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
                if (this.Y.e0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    mayaForegroundService = this.Y;
                    if (mayaForegroundService.P != null) {
                        this.S = strH;
                        this.T = str4;
                        this.U = null;
                        this.X = 8;
                        objI = MayaForegroundService.i(2500L, this, mayaForegroundService);
                        if (objI == xu) {
                            return xu;
                        }
                        zBooleanValue = ((Boolean) objI).booleanValue();
                    }
                    MayaForegroundService mayaForegroundService1118 = this.Y;
                    mayaForegroundService1118.u0 = new EU(c3937eb1, z2, mayaForegroundService1118);
                    C7504rv c7504rvL119 = this.Y.l2();
                    if (str4 == null) {
                        str4 = "";
                    }
                    c7504rvL119.t = str4;
                    c7504rvL119.s.clear();
                    c7504rvL119.u = EnumC0714Gw.Q;
                    C7504rv c7504rvL1110 = this.Y.l2();
                    c4522gl2 = c7504rvL1110.r;
                    if (c4522gl2 != null) {
                        c4522gl2.a();
                    }
                    C4522gl2 c4522gl15 = new C4522gl2(c7504rvL1110.a);
                    c7504rvL1110.r = c4522gl15;
                    AbstractC5030if3.f(c7504rvL1110.d, null, 0, new C7237qv(c4522gl15, null), 3);
                    this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService1119 = this.Y;
                        C5911ly1[] c5911ly1Arr13 = {new C5911ly1("name", str4)};
                        mayaForegroundService1119.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr13);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService11110 = this.Y;
                    C5911ly1[] c5911ly1Arr14 = {new C5911ly1("who", strI2)};
                    mayaForegroundService11110.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr14);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager7 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager7.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service13 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service14 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io7 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io7.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io7.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io7.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io7.t = "call";
                c0892Io7.k = 1;
                c0892Io7.d(2, true);
                c0892Io7.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service13);
                c0892Io7.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service14);
                notificationManager7.notify(23, c0892Io7.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService11111 = this.Y;
                mayaForegroundService11111.u0 = new EU(c3937eb1, z2, mayaForegroundService11111);
                C7504rv c7504rvL1111 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL1111.t = str4;
                c7504rvL1111.s.clear();
                c7504rvL1111.u = EnumC0714Gw.Q;
                C7504rv c7504rvL1112 = this.Y.l2();
                c4522gl2 = c7504rvL1112.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl16 = new C4522gl2(c7504rvL1112.a);
                c7504rvL1112.r = c4522gl16;
                AbstractC5030if3.f(c7504rvL1112.d, null, 0, new C7237qv(c4522gl16, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 7:
                Gg3.i(obj);
                return UG2.a;
            case 8:
                str4 = (String) this.T;
                strH = (String) this.S;
                Gg3.i(obj);
                objI = obj;
                zBooleanValue = ((Boolean) objI).booleanValue();
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                if (zBooleanValue) {
                    if (str4 != null) {
                        MayaForegroundService mayaForegroundService11112 = this.Y;
                        C5911ly1[] c5911ly1Arr15 = {new C5911ly1("name", str4)};
                        mayaForegroundService11112.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallNamed", c5911ly1Arr15);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    } else {
                        this.Y.getClass();
                        strI2 = MayaForegroundService.I2("serviceCallUnknown", new C5911ly1[0]);
                        if (strI2 == null) {
                            strI2 = "";
                        }
                    }
                    MayaForegroundService mayaForegroundService11113 = this.Y;
                    C5911ly1[] c5911ly1Arr16 = {new C5911ly1("who", strI2)};
                    mayaForegroundService11113.getClass();
                    strI3 = MayaForegroundService.I2("serviceIncomingCall", c5911ly1Arr16);
                    if (strI3 != null) {
                        mayaForegroundService5 = this.Y;
                        c3937eb2 = mayaForegroundService5.P;
                        if (c3937eb2 != null) {
                            C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                        }
                        synchronized (mayaForegroundService5.U3) {
                            mayaForegroundService5.T3 = C1441Nw.a(mayaForegroundService5.T3, true, false, false, 6);
                        }
                    }
                    return UG2.a;
                }
                if (!this.Y.Y3) {
                    return UG2.a;
                }
                this.Y.r0 = true;
                this.Y.t0 = true;
                mayaForegroundService3 = this.Y;
                if (mayaForegroundService3.P != null) {
                    c3937eb1 = null;
                } else {
                    c3937eb1 = null;
                }
                if (c3937eb1 != null) {
                    c3937eb1.B0(true);
                    c3937eb1.g0.K0();
                }
                mayaForegroundService4 = this.Y;
                NotificationManager notificationManager8 = (NotificationManager) mayaForegroundService4.getSystemService("notification");
                notificationManager8.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8765wc3.h(mayaForegroundService4, R.string.system_channel_calls, new Object[0]), 4));
                if (str4 == null) {
                    strH = str4;
                } else if (strH == null) {
                    strH = AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_unknown_number, new Object[0]);
                }
                PendingIntent service15 = PendingIntent.getService(mayaForegroundService4, 21, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                PendingIntent service16 = PendingIntent.getService(mayaForegroundService4, 22, new Intent(mayaForegroundService4, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                C0892Io1 c0892Io8 = new C0892Io1(mayaForegroundService4, "maya_calls");
                c0892Io8.B.icon = android.R.drawable.sym_call_incoming;
                c0892Io8.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_title, new Object[0]));
                c0892Io8.f = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_incoming_text, strH));
                c0892Io8.t = "call";
                c0892Io8.k = 1;
                c0892Io8.d(2, true);
                c0892Io8.a(android.R.drawable.sym_action_call, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_pick_up, new Object[0]), service15);
                c0892Io8.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_call_action_reject, new Object[0]), service16);
                notificationManager8.notify(23, c0892Io8.b());
                c5592kl2C = AbstractC6128ml2.c(str4);
                z2 = this.Y.e0;
                if (z2) {
                    c2020Tk2 = this.Y.i0;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c2020Tk3 = this.Y.l0;
                    if (c2020Tk3 != null) {
                        c2020Tk3.g(null);
                    }
                    dq2 = this.Y.g0;
                    if (dq2 != null) {
                        dq2.d();
                    }
                    this.Y.g0 = null;
                    this.S = str4;
                    this.T = c3937eb1;
                    this.U = c5592kl2C;
                    this.W = z2;
                    this.X = 9;
                    if (R03.b(200L, this) == xu) {
                        return xu;
                    }
                    str10 = str4;
                    z3 = z2;
                    c5592kl2 = c5592kl2C;
                    z2 = z3;
                    c5592kl2C = c5592kl2;
                    str4 = str10;
                }
                MayaForegroundService mayaForegroundService11114 = this.Y;
                mayaForegroundService11114.u0 = new EU(c3937eb1, z2, mayaForegroundService11114);
                C7504rv c7504rvL1113 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL1113.t = str4;
                c7504rvL1113.s.clear();
                c7504rvL1113.u = EnumC0714Gw.Q;
                C7504rv c7504rvL1114 = this.Y.l2();
                c4522gl2 = c7504rvL1114.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl17 = new C4522gl2(c7504rvL1114.a);
                c7504rvL1114.r = c4522gl17;
                AbstractC5030if3.f(c7504rvL1114.d, null, 0, new C7237qv(c4522gl17, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            case 9:
                z3 = this.W;
                c5592kl2 = (C5592kl2) this.U;
                c3937eb1 = (C3937eb1) this.T;
                str10 = (String) this.S;
                Gg3.i(obj);
                z2 = z3;
                c5592kl2C = c5592kl2;
                str4 = str10;
                MayaForegroundService mayaForegroundService11115 = this.Y;
                mayaForegroundService11115.u0 = new EU(c3937eb1, z2, mayaForegroundService11115);
                C7504rv c7504rvL1115 = this.Y.l2();
                if (str4 == null) {
                    str4 = "";
                }
                c7504rvL1115.t = str4;
                c7504rvL1115.s.clear();
                c7504rvL1115.u = EnumC0714Gw.Q;
                C7504rv c7504rvL1116 = this.Y.l2();
                c4522gl2 = c7504rvL1116.r;
                if (c4522gl2 != null) {
                    c4522gl2.a();
                }
                C4522gl2 c4522gl18 = new C4522gl2(c7504rvL1116.a);
                c7504rvL1116.r = c4522gl18;
                AbstractC5030if3.f(c7504rvL1116.d, null, 0, new C7237qv(c4522gl18, null), 3);
                this.Y.l2().c(c5592kl2C, new C2986b21(this.Y, 8));
                return UG2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
