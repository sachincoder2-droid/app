package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.tapsend.TapTransferService;

/* JADX INFO: renamed from: vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8488vb implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public C8488vb(C3454cm1 c3454cm1, WU wu) {
        this.O = 4;
        this.P = c3454cm1;
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        Object objB;
        String str;
        Object nu1;
        CW0 cw0;
        CW0 cw1;
        UG2 ug2;
        Object objC;
        Object obj2 = null;
        switch (this.O) {
            case 0:
                RA0 ra0 = (RA0) this.P;
                if (Build.VERSION.SDK_INT >= 34) {
                    C7164qe.a.a(ra0.n(), (View) ra0.P);
                } else {
                    ra0.getClass();
                }
                return UG2.a;
            case 1:
                Object objK = ((C9497zL1) ((AL1) this.P)).R.k(interfaceC4174fU, obj);
                return objK == XU.O ? objK : UG2.a;
            case 2:
                PW pw = (PW) this.P;
                boolean z = pw.U.i() instanceof C9303yd0;
                UG2 ug3 = UG2.a;
                return (z || (objB = PW.b(pw, true, interfaceC4174fU)) != XU.O) ? ug3 : objB;
            case 3:
                ((C5766lQ1) this.P).O = obj;
                throw new C6989q(this);
            case 4:
                C3454cm1 c3454cm1 = (C3454cm1) this.P;
                AbstractC2439Xl1 abstractC2439Xl1F = c3454cm1.f();
                UG2 ug4 = UG2.a;
                if (abstractC2439Xl1F != null && (str = abstractC2439Xl1F.V) != null && !str.equals("play_room")) {
                    try {
                        c3454cm1.i(C3640dU0.q0, "play_room");
                        nu1 = ug4;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    OU1.a(nu1);
                }
                return ug4;
            case 5:
                XM0 xm0 = (XM0) obj;
                MayaApplication mayaApplication = (MayaApplication) this.P;
                UF0 uf0 = CW0.P;
                String string = mayaApplication.getApplicationContext().getSharedPreferences("maya_marketing", 0).getString("entitlement", null);
                uf0.getClass();
                for (Object obj3 : CW0.U) {
                    if (AbstractC2894ag3.b(((CW0) obj3).O, string)) {
                        obj2 = obj3;
                        cw0 = (CW0) obj2;
                        if (cw0 == null) {
                            cw0 = CW0.UNKNOWN;
                        }
                        int[] iArr = C4103fC0.a;
                        if (C4103fC0.c) {
                            cw1 = CW0.UNLICENSED;
                        } else if (xm0 == XM0.Q) {
                            cw1 = CW0.LICENSED;
                        } else if (xm0 != XM0.O || xm0 == XM0.S) {
                            cw1 = cw0;
                        } else {
                            cw1 = CW0.UNLICENSED;
                        }
                        ug2 = UG2.a;
                        if (cw1 != cw0) {
                            return ug2;
                        }
                        ((MayaApplication) this.P).getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putString("entitlement", cw1.O).apply();
                        C3639dU c3639dU = MW0.a;
                        objC = MW0.c((MayaApplication) this.P, interfaceC4174fU);
                        if (objC == XU.O) {
                            return objC;
                        }
                        return ug2;
                    }
                }
                cw0 = (CW0) obj2;
                if (cw0 == null) {
                    cw0 = CW0.UNKNOWN;
                }
                int[] iArr2 = C4103fC0.a;
                if (C4103fC0.c) {
                    cw1 = CW0.UNLICENSED;
                } else if (xm0 == XM0.Q) {
                    cw1 = CW0.LICENSED;
                } else if (xm0 != XM0.O) {
                    cw1 = cw0;
                } else {
                    cw1 = cw0;
                }
                ug2 = UG2.a;
                if (cw1 != cw0) {
                    return ug2;
                }
                ((MayaApplication) this.P).getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putString("entitlement", cw1.O).apply();
                C3639dU c3639dU2 = MW0.a;
                objC = MW0.c((MayaApplication) this.P, interfaceC4174fU);
                if (objC == XU.O) {
                    return objC;
                }
                return ug2;
            case 6:
                Object objD = C5434kA1.d((C5434kA1) this.P, ((Boolean) obj).booleanValue(), interfaceC4174fU);
                return objD == XU.O ? objD : UG2.a;
            case 7:
                ((Boolean) obj).getClass();
                C5730lH1 c5730lH1 = (C5730lH1) this.P;
                AbstractC5030if3.f(c5730lH1.v, null, 0, new C4928iH1(c5730lH1, null), 3);
                return UG2.a;
            case 8:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) c5911ly1.O;
                AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) c5911ly1.P;
                boolean zA = abstractC6168mv2.a();
                TapTransferService tapTransferService = (TapTransferService) this.P;
                if (zA || abstractC8575vu2.a()) {
                    String strG = NK.g(abstractC6168mv2.getClass().getSimpleName(), "/", abstractC8575vu2.getClass().getSimpleName());
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!AbstractC2894ag3.b(strG, tapTransferService.R) || jElapsedRealtime - tapTransferService.Q >= 1000) {
                        tapTransferService.R = strG;
                        tapTransferService.Q = jElapsedRealtime;
                        Notification notificationF = I73.f(tapTransferService, abstractC6168mv2, abstractC8575vu2);
                        try {
                            NotificationManager notificationManagerD = I73.d(tapTransferService);
                            if (notificationManagerD != null) {
                                notificationManagerD.notify(62100002, notificationF);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    int i = TapTransferService.T;
                    tapTransferService.getClass();
                    try {
                        AbstractC4608h52.a(tapTransferService, 1);
                        break;
                    } catch (Throwable unused2) {
                    }
                    tapTransferService.stopSelf(tapTransferService.S);
                }
                return UG2.a;
            default:
                ((C7989ti1) this.P).O.i(((Number) obj).floatValue());
                return UG2.a;
        }
    }

    public /* synthetic */ C8488vb(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }
}
