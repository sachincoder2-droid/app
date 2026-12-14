package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class C11 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11(MayaForegroundService mayaForegroundService, int i) {
        super(1);
        this.P = i;
        this.Q = mayaForegroundService;
    }

    private final Object c(Object obj) {
        byte[] bArr = (byte[]) obj;
        this.Q.S = bArr;
        C3937eb1 c3937eb1 = this.Q.P;
        if (c3937eb1 != null && !c3937eb1.K0()) {
            c3937eb1.T0 = SystemClock.elapsedRealtime();
            GM2 gm2 = c3937eb1.X;
            if (gm2 == null) {
                gm2 = null;
            }
            gm2.f(bArr, true);
        }
        return UG2.a;
    }

    private final Object e(Object obj) {
        MayaForegroundService mayaForegroundService = this.Q;
        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C9170y71(mayaForegroundService, (List) obj, null), 3);
        return UG2.a;
    }

    private final Object f(Object obj) {
        InterfaceC4414gN interfaceC4414gN;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C2736a6 c2736a6 = this.Q.G1;
        if (c2736a6 != null && (interfaceC4414gN = c2736a6.j) != null) {
            ((C4682hN) interfaceC4414gN).j0(bool);
        }
        return UG2.a;
    }

    private final Object h(Object obj) {
        String str = (String) obj;
        C3937eb1 c3937eb1 = this.Q.P;
        if (c3937eb1 != null) {
            C3937eb1.z0(c3937eb1, "[SYSTEM — Boss ne nahi bheja] ".concat(str), false, false, 6);
        }
        return UG2.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa A[PHI: r16
  0x00fa: PHI (r16v9 bs0) = 
  (r16v2 bs0)
  (r16v3 bs0)
  (r16v4 bs0)
  (r16v5 bs0)
  (r16v6 bs0)
  (r16v7 bs0)
  (r16v8 bs0)
  (r16v2 bs0)
  (r16v2 bs0)
  (r16v2 bs0)
 binds: [B:40:0x00e1, B:59:0x010c, B:58:0x0109, B:57:0x0106, B:56:0x0103, B:55:0x0100, B:54:0x00fd, B:43:0x00ea, B:51:0x00f7, B:45:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0117 A[Catch: all -> 0x0132, TryCatch #0 {all -> 0x0132, blocks: (B:36:0x00c6, B:39:0x00d7, B:40:0x00e1, B:41:0x00e4, B:42:0x00e9, B:46:0x00ef, B:60:0x010f, B:62:0x0117, B:66:0x0125, B:69:0x0134, B:71:0x0138, B:54:0x00fd, B:55:0x0100, B:56:0x0103, B:57:0x0106, B:58:0x0109, B:59:0x010c), top: B:77:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x0138 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #0 {all -> 0x0132, blocks: (B:36:0x00c6, B:39:0x00d7, B:40:0x00e1, B:41:0x00e4, B:42:0x00e9, B:46:0x00ef, B:60:0x010f, B:62:0x0117, B:66:0x0125, B:69:0x0134, B:71:0x0138, B:54:0x00fd, B:55:0x0100, B:56:0x0103, B:57:0x0106, B:58:0x0109, B:59:0x010c), top: B:77:0x00c6 }] */
    private final Object l(Object obj) {
        String strConcat;
        EnumC3210bs0 enumC3210bs0;
        Integer num;
        C1172Lg1 c1172Lg1 = (C1172Lg1) obj;
        MayaForegroundService mayaForegroundService = this.Q;
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        Integer num2 = 0;
        boolean z = c3937eb1 != null && c3937eb1.g0();
        C2942as0 c2942as0 = mayaForegroundService.p5;
        Map map = AbstractC9361yq0.a;
        String str = c1172Lg1.d;
        String str2 = c1172Lg1.f;
        if (str2 == null || AbstractC8011tn2.o(str2)) {
            StringBuilder sb = new StringBuilder(str.length());
            String lowerCase = str.toLowerCase(Locale.ROOT);
            int length = lowerCase.length();
            boolean z2 = true;
            for (int i = 0; i < length; i++) {
                char cCharAt = lowerCase.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                    z2 = false;
                } else if (!z2) {
                    sb.append(' ');
                    z2 = true;
                }
            }
            List listD0 = AbstractC5868ln2.d0(AbstractC6494o8.l(sb), new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listD0) {
                if (((String) obj2).length() > 2) {
                    arrayList.add(obj2);
                }
            }
            strConcat = "task:".concat(AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 8), " ", null, null, null, 62));
        } else {
            strConcat = "skill:".concat(AbstractC5868ln2.s0(str2).toString().toLowerCase(Locale.ROOT));
        }
        Map map2 = AbstractC9361yq0.a;
        boolean z3 = c1172Lg1.e != 1;
        int i2 = c1172Lg1.c;
        WD0 wd0 = c1172Lg1.a;
        synchronized (c2942as0) {
            try {
                Set set = AbstractC3477cs0.a;
                boolean z4 = c2942as0.a;
                Integer num3 = (Integer) ((HashMap) c2942as0.b).get(strConcat);
                if (num3 == null) {
                    num3 = num2;
                }
                int iIntValue = num3.intValue();
                int iOrdinal = wd0.ordinal();
                EnumC3210bs0 enumC3210bs1 = EnumC3210bs0.O;
                switch (iOrdinal) {
                    case 0:
                    case 7:
                    case 8:
                    case 11:
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map3 = (HashMap) c2942as0.b;
                            num = (Integer) map3.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map3.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 1:
                        enumC3210bs1 = EnumC3210bs0.P;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map4 = (HashMap) c2942as0.b;
                            num = (Integer) map4.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map4.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 2:
                        enumC3210bs1 = EnumC3210bs0.V;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map5 = (HashMap) c2942as0.b;
                            num = (Integer) map5.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map5.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 3:
                        enumC3210bs1 = EnumC3210bs0.R;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map6 = (HashMap) c2942as0.b;
                            num = (Integer) map6.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map6.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 4:
                        enumC3210bs1 = EnumC3210bs0.S;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map7 = (HashMap) c2942as0.b;
                            num = (Integer) map7.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map7.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 5:
                        enumC3210bs1 = EnumC3210bs0.T;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map8 = (HashMap) c2942as0.b;
                            num = (Integer) map8.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map8.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 6:
                        enumC3210bs1 = EnumC3210bs0.U;
                        enumC3210bs0 = enumC3210bs1;
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map9 = (HashMap) c2942as0.b;
                            num = (Integer) map9.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map9.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    case 9:
                    case 10:
                        if (z || z4) {
                            enumC3210bs0 = enumC3210bs1;
                        } else {
                            enumC3210bs0 = EnumC3210bs0.Q;
                            if (!z3 && iIntValue < 1 && i2 < 6) {
                                enumC3210bs0 = enumC3210bs1;
                            }
                        }
                        if (AbstractC3477cs0.a.contains(wd0)) {
                            HashMap map10 = (HashMap) c2942as0.b;
                            num = (Integer) map10.get(strConcat);
                            if (num == null) {
                                num2 = num;
                            }
                            map10.put(strConcat, Integer.valueOf(num2.intValue() + 1));
                        }
                        if (enumC3210bs0 == EnumC3210bs0.Q) {
                            c2942as0.a = true;
                        }
                        break;
                    default:
                        throw new C6288nN();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        File file = AbstractC3806e6.a;
        String strName = c1172Lg1.a.name();
        String strP = AbstractC1258Mc0.p(c1172Lg1.e);
        int i3 = c1172Lg1.c;
        String strName2 = enumC3210bs0.name();
        StringBuilder sbN = AbstractC0094Ax.n("LIMIT job end=", strName, " kind=", strP, " tools=");
        AbstractC0094Ax.s(i3, " say=", strName2, " agentic=", sbN);
        AbstractC8442vP2.j(sbN, z);
        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C4875i51(mayaForegroundService, c1172Lg1, enumC3210bs0, null), 3);
        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C5141j51((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
        return UG2.a;
    }

    private final Object m(Object obj) {
        MayaForegroundService.y2(this.Q, "Research", (String) obj, 0, null, 12);
        return UG2.a;
    }

    private final Object n(Object obj) {
        String strConcat;
        String str;
        String str2 = (String) obj;
        MayaForegroundService mayaForegroundService = this.Q;
        C9136y02 c9136y02 = C8770wd3.d0;
        if (c9136y02 == null || (str = c9136y02.a) == null || (strConcat = "Script: ".concat(AbstractC5868ln2.p0(48, str))) == null) {
            strConcat = "Script";
        }
        MayaForegroundService.y2(mayaForegroundService, strConcat, str2, 0, null, 12);
        return UG2.a;
    }

    private final Object o(Object obj) {
        String str = (String) obj;
        C3937eb1 c3937eb1 = this.Q.P;
        if (c3937eb1 != null) {
            C3937eb1.z0(c3937eb1, "[SYSTEM — Boss ne nahi bheja] ".concat(str), false, false, 6);
        }
        return UG2.a;
    }

    private final Object p(Object obj) {
        MayaForegroundService.y2(this.Q, "Analysis", (String) obj, 0, null, 12);
        return UG2.a;
    }

    private final Object r(Object obj) {
        MayaForegroundService.y2(this.Q, "Marketing", (String) obj, 0, null, 12);
        return UG2.a;
    }

    private final Object s(Object obj) {
        String str;
        String strI2;
        String str2;
        IW0 iw0 = (IW0) obj;
        MayaForegroundService mayaForegroundService = this.Q;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        String strA = iw0.a.a();
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = (C3004b6) c2544Yl2.getValue();
        if (c3004b6 != null) {
            C3004b6 c3004b7 = AbstractC8011tn2.u(c3004b6.a, "Marketing", false) ? c3004b6 : null;
            if (c3004b7 != null) {
                boolean z = iw0.b;
                int i = z ? 4 : 5;
                if (iw0.c) {
                    str2 = "Adhoora bana — poora nahi hua";
                } else {
                    str2 = z ? "Ho gaya — approve karna baaki hai" : "Nahi ho paaya";
                }
                c2544Yl2.j(null, C3004b6.a(c3004b7, null, i, str2, null, null, 51));
            }
        }
        if ((!AbstractC8011tn2.o(iw0.e)) && mayaForegroundService.R1) {
            try {
                C7057qE0 c7057qE0 = mayaForegroundService.m4;
                String str3 = iw0.e;
                c7057qE0.getClass();
                C7057qE0.x(str3, false);
            } catch (Exception e) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("MARKETING board render failed: " + e);
            }
        }
        if (!iw0.g) {
            if (iw0.b && (!AbstractC8011tn2.o(iw0.e))) {
                AbstractC5030if3.f(mayaForegroundService.O, AbstractC5651l00.b, 0, new C4339g51(mayaForegroundService, strA, iw0, null), 2);
                boolean z2 = iw0.c;
                try {
                    NotificationManager notificationManager = (NotificationManager) mayaForegroundService.getSystemService("notification");
                    notificationManager.createNotificationChannel(new NotificationChannel("maya_marketing", AbstractC8765wc3.h(mayaForegroundService, R.string.system_channel_marketing, new Object[0]), 3));
                    PendingIntent activity = PendingIntent.getActivity(mayaForegroundService, 15, new Intent(mayaForegroundService, (Class<?>) MainActivity.class), 67108864);
                    C0892Io1 c0892Io1 = new C0892Io1(mayaForegroundService, "maya_marketing");
                    c0892Io1.B.icon = android.R.drawable.ic_menu_agenda;
                    c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService, z2 ? R.string.system_marketing_draft_partial : R.string.system_marketing_draft_ready, new Object[0]));
                    c0892Io1.f = C0892Io1.c(AbstractC5868ln2.p0(80, strA));
                    C0684Go1 c0684Go1 = new C0684Go1();
                    c0684Go1.P = C0892Io1.c(AbstractC8765wc3.h(mayaForegroundService, R.string.system_marketing_draft_body, strA));
                    c0892Io1.e(c0684Go1);
                    c0892Io1.g = activity;
                    c0892Io1.d(16, true);
                    AbstractC3672db3.e(mayaForegroundService, c0892Io1, "maya_marketing");
                    notificationManager.notify(15, c0892Io1.b());
                } catch (Exception e2) {
                    File file2 = AbstractC3806e6.a;
                    PU1.f("MARKETING notify failed: ", e2.getMessage());
                }
            }
            if (iw0.c) {
                str = "ADHOORA hua";
            } else {
                str = iw0.b ? "ho gaya" : "NAHI ho paaya";
            }
            C5911ly1 c5911ly1 = new C5911ly1("how", str);
            C5911ly1 c5911ly2 = new C5911ly1("title", strA);
            C5911ly1 c5911ly3 = new C5911ly1("message", iw0.d);
            C5911ly1 c5911ly4 = new C5911ly1("lang", mayaForegroundService.Q3());
            String str4 = "";
            if (iw0.c && (strI2 = MayaForegroundService.I2("serviceMarketingPartial", new C5911ly1[0])) != null) {
                str4 = strI2;
            }
            String strI3 = MayaForegroundService.I2("serviceMarketingReport", c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1("partial", str4));
            if (strI3 != null) {
                mayaForegroundService.U1(strI3);
            }
        }
        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C4607h51(mayaForegroundService, null), 3);
        return UG2.a;
    }

    private final Object t(Object obj) {
        int length;
        float[] fArrF;
        long j;
        final boolean z;
        final float[] fArr;
        byte[] bArr = (byte[]) obj;
        final C1496Oj2 c1496Oj2 = this.Q.W1;
        if (c1496Oj2 != null && c1496Oj2.d.get() && (length = bArr.length / 2) != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (c1496Oj2.e) {
                try {
                    long j2 = c1496Oj2.j;
                    if (j2 <= 0 || jCurrentTimeMillis - j2 <= 350) {
                        fArrF = null;
                        j = jCurrentTimeMillis;
                        z = false;
                    } else {
                        fArrF = c1496Oj2.f(4800);
                        if (fArrF != null) {
                            z = c1496Oj2.s;
                            c1496Oj2.s = false;
                            j = c1496Oj2.j;
                        } else {
                            j = jCurrentTimeMillis;
                            z = false;
                        }
                        c1496Oj2.i = 0;
                        c1496Oj2.h = 0;
                        c1496Oj2.g = 0;
                        c1496Oj2.s = true;
                    }
                    c1496Oj2.j = jCurrentTimeMillis;
                    for (int i = 0; i < length; i++) {
                        int i2 = i * 2;
                        float f = ((bArr[i2 + 1] << 8) | (bArr[i2] & 255)) / 32768.0f;
                        float[] fArr2 = c1496Oj2.f;
                        int i3 = c1496Oj2.g;
                        fArr2[i3] = f;
                        c1496Oj2.g = (i3 + 1) % 160000;
                        int i4 = c1496Oj2.h;
                        if (i4 < 160000) {
                            c1496Oj2.h = i4 + 1;
                        }
                    }
                    c1496Oj2.i += length;
                    if (fArrF == null) {
                        float[] fArrF2 = c1496Oj2.f(19200);
                        if (fArrF2 != null) {
                            boolean z2 = c1496Oj2.s;
                            c1496Oj2.s = false;
                            fArr = fArrF2;
                            z = z2;
                        } else {
                            fArr = fArrF2;
                        }
                    } else {
                        fArr = fArrF;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (fArr != null) {
                try {
                    final long j3 = j;
                    c1496Oj2.c.execute(new Runnable() { // from class: Mj2
                        @Override // java.lang.Runnable
                        public final void run() {
                            float[] fArr3 = fArr;
                            long j4 = j3;
                            boolean z3 = z;
                            C1496Oj2 c1496Oj3 = c1496Oj2;
                            AtomicBoolean atomicBoolean = c1496Oj3.k;
                            try {
                                c1496Oj3.a(fArr3, j4, false, z3);
                            } catch (Exception unused) {
                            } finally {
                                atomicBoolean.set(false);
                            }
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    c1496Oj2.k.set(false);
                }
            }
        }
        return UG2.a;
    }

    private final Object u(Object obj) {
        C3307cE c3307cE = new C3307cE(!((Boolean) obj).booleanValue() ? "[app] Voice Guardian armed hai, par awaaz-pehchan ka model is phone pe chal nahi raha — isliye har kaam 'Pehchan band hai' pe ruk raha hai. Settings → Voice Guardian me doosra model chuno, ya guard band karo." : "[app] Voice Guardian armed hai par abhi tak tumhari awaaz judge nahi hui — phone ke paas aa ke ek poora vaakya bolo. Phir bhi 'Pehchan band hai' aaye to Settings → Voice Guardian dekho.", true, false);
        GD0 gd0 = MayaForegroundService.T5;
        this.Q.X2(c3307cE);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0301  */
    /* JADX WARN: Code duplicated, block: B:316:0x0616 A[Catch: all -> 0x0571, TRY_LEAVE, TryCatch #0 {all -> 0x0571, blocks: (B:273:0x055e, B:275:0x0568, B:278:0x0574, B:279:0x0576, B:281:0x057d, B:283:0x0590, B:284:0x0594, B:288:0x059c, B:301:0x05cb, B:305:0x05db, B:307:0x05ee, B:308:0x05fc, B:310:0x0602, B:314:0x0612, B:316:0x0616, B:291:0x05a4, B:292:0x05a9, B:294:0x05af, B:296:0x05c2, B:299:0x05c6, B:300:0x05ca), top: B:472:0x055e }] */
    /* JADX WARN: Code duplicated, block: B:435:0x08da  */
    /* JADX WARN: Code duplicated, block: B:436:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:439:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:443:0x08f5  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v16 java.lang.Object, still in use, count: 2, list:
          (r8v16 java.lang.Object) from 0x0612: PHI (r8 I:??) = (r8v13 java.lang.Object), (r8v16 java.lang.Object) binds: [B:313:0x0611, B:312:0x0610] A[DONT_GENERATE, DONT_INLINE]
          (r8v16 java.lang.Object) from 0x0607: CHECK_CAST (java.lang.String) (r8v16 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.InterfaceC0139Bi0
    public final java.lang.Object k(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 2598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C11.k(java.lang.Object):java.lang.Object");
    }
}
