package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: oI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6536oI implements EN, InterfaceC0820Hw1, InterfaceC2467Xs1, InterfaceC6944po2, InterfaceC7451ri, InterfaceC5909ly, E92, InterfaceC6312nT, KM1 {
    public static volatile List Q;
    public static volatile long R;
    public static volatile boolean S;
    public static volatile byte[] X;
    public static volatile long Y;
    public static volatile RandomAccessFile c0;
    public static File d0;
    public static long e0;
    public static long f0;
    public static long g0;
    public final /* synthetic */ int O;
    public static final C6536oI P = new C6536oI(1);
    public static final C6536oI T = new C6536oI(2);
    public static final C6536oI U = new C6536oI(3);
    public static final C6536oI V = new C6536oI(4);
    public static final C6536oI W = new C6536oI(6);
    public static final C6536oI Z = new C6536oI(9);
    public static final C6536oI a0 = new C6536oI(10);
    public static final C6536oI b0 = new C6536oI(12);
    public static final S22 h0 = new S22(0);
    public static final S22 i0 = new S22(1);
    public static final S22 j0 = new S22(2);
    public static final S22 k0 = new S22(3);
    public static final C6536oI l0 = new C6536oI(14);
    public static final C6536oI m0 = new C6536oI(15);
    public static final /* synthetic */ C6536oI n0 = new C6536oI(17);
    public static final /* synthetic */ C6536oI o0 = new C6536oI(18);

    public /* synthetic */ C6536oI(int i) {
        this.O = i;
    }

    public static EnumC4043f A(Context context) {
        Object nu1;
        try {
            nu1 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_a11y", 0).getLong("connected_at", 0L));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 0L;
        }
        C9174y80 c9174y80G = K73.g(E(context), ((Number) nu1).longValue());
        return c9174y80G != null ? K73.b(c9174y80G) : EnumC4043f.T;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (defpackage.AbstractC5868ln2.x(r3, "abuse detection", false) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int B(java.lang.String r3, int r4, java.lang.String r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            if (r4 != r0) goto L6
            r3 = 2
            goto L54
        L6:
            r0 = 429(0x1ad, float:6.01E-43)
            r1 = 4
            if (r4 != r0) goto Ld
        Lb:
            r3 = r1
            goto L54
        Ld:
            r0 = 403(0x193, float:5.65E-43)
            if (r4 != r0) goto L31
            java.lang.String r2 = "0"
            boolean r5 = defpackage.AbstractC2894ag3.b(r5, r2)
            if (r5 != 0) goto Lb
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r5)
            java.lang.String r5 = "rate limit"
            r2 = 0
            boolean r5 = defpackage.AbstractC5868ln2.x(r3, r5, r2)
            if (r5 != 0) goto Lb
            java.lang.String r5 = "abuse detection"
            boolean r3 = defpackage.AbstractC5868ln2.x(r3, r5, r2)
            if (r3 == 0) goto L31
            goto Lb
        L31:
            if (r4 != r0) goto L35
            r3 = 3
            goto L54
        L35:
            r3 = 404(0x194, float:5.66E-43)
            if (r4 != r3) goto L3b
            r3 = 5
            goto L54
        L3b:
            r3 = 409(0x199, float:5.73E-43)
            if (r4 != r3) goto L41
            r3 = 6
            goto L54
        L41:
            r3 = 422(0x1a6, float:5.91E-43)
            if (r4 != r3) goto L47
            r3 = 7
            goto L54
        L47:
            r3 = 500(0x1f4, float:7.0E-43)
            if (r3 > r4) goto L52
            r3 = 600(0x258, float:8.41E-43)
            if (r4 >= r3) goto L52
            r3 = 8
            goto L54
        L52:
            r3 = 9
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6536oI.B(java.lang.String, int, java.lang.String):int");
    }

    public static float C(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            int length = fArr.length;
            double d = 0.0d;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i = 0; i < length; i++) {
                float f = fArr[i];
                float f2 = fArr2[i];
                d2 += (double) (f * f2);
                d += (double) (f * f);
                d3 += (double) (f2 * f2);
            }
            if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                return (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static Long D(String str) {
        Object nu1;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("detail");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("received")) {
                long jOptLong = jSONObjectOptJSONObject.optLong("received", -1L);
                nu1 = Long.valueOf(jOptLong);
                if (jOptLong < 0) {
                    nu1 = null;
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Long) (nu1 instanceof NU1 ? null : nu1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
    public static List E(Context context) {
        ?? nu1;
        List list = Q;
        if (list != null) {
            return list;
        }
        int i = Build.VERSION.SDK_INT;
        Q50 q50 = Q50.O;
        List list2 = q50;
        if (i >= 30) {
            try {
                List historicalProcessExitReasons = ((ActivityManager) context.getSystemService(ActivityManager.class)).getHistoricalProcessExitReasons(context.getPackageName(), 0, 16);
                ArrayList arrayList = new ArrayList();
                for (Object obj : historicalProcessExitReasons) {
                    if (AbstractC2894ag3.b(AbstractC4311g.d(obj).getProcessName(), context.getPackageName())) {
                        arrayList.add(obj);
                    }
                }
                nu1 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(it.next());
                    nu1.add(new C9174y80(applicationExitInfoD.getTimestamp(), applicationExitInfoD.getReason(), applicationExitInfoD.getDescription()));
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            ?? r1 = q50;
            if (!(nu1 instanceof NU1)) {
                r1 = nu1;
            }
            list2 = (List) r1;
        }
        Q = list2;
        return list2;
    }

    public static void F(C0717Gw2 c0717Gw2, long j) {
        String string;
        if (c0717Gw2.q) {
            return;
        }
        C6029mP0 c6029mP0 = c0717Gw2.l;
        if (c6029mP0.d != null) {
            string = "";
        } else {
            byte[] bArr = c6029mP0.g;
            boolean z = !(bArr.length == 0);
            StringBuilder sb = c6029mP0.h;
            if (z) {
                sb.append(new String(bArr, SD.a));
                c6029mP0.g = new byte[0];
            }
            string = sb.toString();
            sb.setLength(0);
        }
        if (string.length() > 0) {
            c0717Gw2.k.d(j, string);
        }
        C7511rw2 c7511rw2 = c0717Gw2.k;
        c7511rw2.q = j;
        c7511rw2.p = -4611686018427387904L;
        ArrayList arrayList = c7511rw2.i;
        if (arrayList.size() > 1 && ((C6440nw2) AbstractC6552oM.R(arrayList)).b.length() == 0) {
            NK.k(arrayList, 1);
            int i = c7511rw2.j;
            int size = arrayList.size() - 1;
            if (i > size) {
                i = size;
            }
            c7511rw2.j = i;
        }
        if (arrayList.size() == 1 && ((C6440nw2) arrayList.get(0)).b.length() == 0) {
            arrayList.clear();
        }
        c0717Gw2.q = true;
    }

    public static String G(String str, S00 s00) {
        if (!((Boolean) s00.k(str)).booleanValue()) {
            return str;
        }
        int iP = AbstractC5868ln2.P(str, '.', 0, 6);
        String strSubstring = iP > 0 ? str.substring(0, iP) : str;
        String strSubstring2 = iP > 0 ? str.substring(iP) : "";
        for (int i = 2; i < 1000; i++) {
            String strI = AbstractC1258Mc0.i(strSubstring, i, " (", ")", strSubstring2);
            if (!((Boolean) s00.k(strI)).booleanValue()) {
                return strI;
            }
        }
        return strSubstring + " (" + System.nanoTime() + ")" + strSubstring2;
    }

    public static ZA2 L() {
        return b0(15.0f, 20.0f, C1794Rg0.U, 0.1f);
    }

    public static ZA2 N() {
        return b0(18.0f, 24.0f, C1794Rg0.U, -0.1f);
    }

    public static ZA2 O() {
        return b0(32.0f, 40.0f, C1794Rg0.V, -0.5f);
    }

    public static ZA2 P() {
        return b0(12.0f, 16.0f, C1794Rg0.U, 0.9f);
    }

    public static ZA2 Q() {
        return b0(28.0f, 34.0f, C1794Rg0.V, -0.6f);
    }

    public static ZA2 R() {
        return b0(11.0f, 14.0f, C1794Rg0.T, 0.2f);
    }

    public static ZA2 S() {
        return b0(20.0f, 28.0f, C1794Rg0.U, -0.2f);
    }

    public static byte[] T(long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = SD.a;
        byteBufferOrder.put("RIFF".getBytes(charset));
        byteBufferOrder.putInt((int) (((long) 36) + j));
        byteBufferOrder.put("WAVE".getBytes(charset));
        byteBufferOrder.put("fmt ".getBytes(charset));
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putInt(16000);
        byteBufferOrder.putInt(32000);
        byteBufferOrder.putShort((short) 2);
        byteBufferOrder.putShort((short) 16);
        byteBufferOrder.put("data".getBytes(charset));
        byteBufferOrder.putInt((int) j);
        return byteBufferOrder.array();
    }

    public static boolean U(int i, String str) {
        if (str.length() != i) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList W(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        while (arrayList2.size() > 10 && arrayList2.size() > 1) {
            int size = arrayList2.size();
            float f = -2.0f;
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int size2 = arrayList2.size();
                float fMax = -2.0f;
                for (int i3 = 0; i3 < size2; i3++) {
                    if (i2 != i3) {
                        fMax = Math.max(fMax, C((float[]) arrayList2.get(i2), (float[]) arrayList2.get(i3)));
                    }
                }
                if (fMax > f) {
                    i = i2;
                    f = fMax;
                }
            }
            arrayList2.remove(i);
        }
        return arrayList2;
    }

    public static String Y(String str) {
        String strReplace = str.replace('\\', '/');
        String strJ0 = AbstractC5868ln2.j0(strReplace, '/', strReplace);
        StringBuilder sb = new StringBuilder(strJ0.length());
        int length = strJ0.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strJ0.charAt(i);
            if (cCharAt < ' ' || cCharAt == 127 || AbstractC5868ln2.y("\"*/:<>?|", cCharAt)) {
                cCharAt = '_';
            }
            sb.append(cCharAt);
        }
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC6494o8.l(sb), '.')).toString();
        if (string.length() == 0) {
            return "file";
        }
        if (string.length() <= 120) {
            return string;
        }
        int iP = AbstractC5868ln2.P(string, '.', 0, 6);
        String strSubstring = (iP <= 0 || string.length() - iP > 12) ? "" : string.substring(iP);
        return AbstractC3708dj.j(AbstractC5868ln2.u0(string.substring(0, 120 - strSubstring.length())).toString(), strSubstring);
    }

    public static void Z(byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        X = bArr;
        Y = jCurrentTimeMillis;
    }

    public static void a0() {
        RandomAccessFile randomAccessFile = c0;
        if (randomAccessFile == null) {
            return;
        }
        c0 = null;
        try {
            long filePointer = randomAccessFile.getFilePointer();
            randomAccessFile.seek(0L);
            randomAccessFile.write(T(e0));
            randomAccessFile.seek(filePointer);
        } catch (Throwable unused) {
        }
        try {
            randomAccessFile.close();
        } catch (Throwable unused2) {
        }
    }

    public static ZA2 b0(float f, float f2, C1794Rg0 c1794Rg0, float f3) {
        C1794Rg0 c1794Rg1;
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        AbstractC7442rg0 abstractC7442rg0A = ((EnumC4319g11) C4506gi.c.getValue()).a();
        c4506gi.a();
        long jP = Xa3.p(C4506gi.e().Q * f, 4294967296L);
        c4506gi.a();
        long jP2 = Xa3.p(C4506gi.e().Q * f2, 4294967296L);
        if (AbstractC6647oh3.g()) {
            int i = c1794Rg0.O;
            if (i >= 700) {
                c1794Rg1 = C1794Rg0.X;
            } else {
                c1794Rg1 = i >= 600 ? C1794Rg0.W : C1794Rg0.V;
            }
        } else {
            c1794Rg1 = c1794Rg0;
        }
        return new ZA2(0L, jP, c1794Rg1, abstractC7442rg0A, Xa3.p(f3, 4294967296L), null, 0, jP2, null, 16645977);
    }

    public static void c0(Context context) {
        Object nu1;
        if (S) {
            return;
        }
        S = true;
        try {
            nu1 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_a11y", 0).getLong("connected_at", 0L));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 0L;
        }
        C9174y80 c9174y80G = K73.g(E(context), ((Number) nu1).longValue());
        File file = AbstractC3806e6.a;
        EnumC4043f enumC4043fB = c9174y80G != null ? K73.b(c9174y80G) : EnumC4043f.T;
        Object objValueOf = c9174y80G != null ? Integer.valueOf(c9174y80G.b) : "-";
        String str = c9174y80G != null ? c9174y80G.c : null;
        if (str == null) {
            str = "";
        }
        AbstractC3806e6.c("A11Y stopped cause=" + enumC4043fB + " exit=" + objValueOf + " '" + AbstractC5868ln2.p0(60, str) + "' can_write=" + (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0));
    }

    public static final C5911ly1 s(Context context) {
        C3775e c3775e = C3775e.a;
        ComponentName componentNameC = C3775e.c(context);
        return new C5911ly1(componentNameC.flattenToString(), componentNameC.flattenToShortString());
    }

    public static final void u(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_setup", AbstractC8765wc3.h(context, R.string.system_channel_setup, new Object[0]), 3));
        String strH = AbstractC8765wc3.h(context, R.string.system_enrol_notice_title, new Object[0]);
        String strH2 = AbstractC8765wc3.h(context, R.string.system_enrol_notice_text, new Object[0]);
        PendingIntent activity = PendingIntent.getActivity(context, 7364, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "settings_guardian").addFlags(335544320), 201326592);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_setup");
        c0892Io1.B.icon = android.R.drawable.ic_lock_lock;
        c0892Io1.e = C0892Io1.c(strH);
        c0892Io1.f = C0892Io1.c(strH2);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(strH2);
        c0892Io1.e(c0684Go1);
        c0892Io1.d(8, true);
        c0892Io1.d(16, true);
        c0892Io1.g = activity;
        notificationManager.notify(7364, c0892Io1.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object v(long j, InterfaceC4174fU interfaceC4174fU) {
        C6453o c6453o;
        long jCurrentTimeMillis;
        long j2;
        if (interfaceC4174fU instanceof C6453o) {
            c6453o = (C6453o) interfaceC4174fU;
            int i = c6453o.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6453o.U = i - Integer.MIN_VALUE;
            } else {
                c6453o = new C6453o(interfaceC4174fU);
            }
        } else {
            c6453o = new C6453o(interfaceC4174fU);
        }
        Object obj = c6453o.T;
        XU xu = XU.O;
        int i2 = c6453o.U;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            j2 = j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = c6453o.S;
            j2 = c6453o.R;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() - jCurrentTimeMillis < j2) {
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            if (MayaAccessibilityService.V != null) {
                return Boolean.TRUE;
            }
            c6453o.R = j2;
            c6453o.S = jCurrentTimeMillis;
            c6453o.U = 1;
            if (R03.b(100L, c6453o) == xu) {
                return xu;
            }
        }
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        return Boolean.valueOf(MayaAccessibilityService.V != null);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01da  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    public static String w(String str, int i, int i2, String str2, Long l, Long l2, int i3) {
        boolean z;
        String strQ;
        int iL;
        boolean z2;
        int i4;
        ?? r2;
        long jLongValue;
        String str3;
        boolean z3 = false;
        int i5 = (i3 & 4) != 0 ? 0 : i2;
        String str4 = (i3 & 8) != 0 ? "" : str2;
        Long l3 = (i3 & 16) != 0 ? null : l;
        Long l4 = (i3 & 32) == 0 ? l2 : null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (AbstractC8011tn2.o(str4)) {
            z = false;
            strQ = "";
        } else {
            ArrayList arrayList = new ArrayList(3);
            int i6 = 0;
            for (int i7 = 3; arrayList.size() < i7 && (iL = AbstractC5868ln2.L(str4, "\"message\"", i6, z3, 4)) >= 0; i7 = 3) {
                i6 = iL + 9;
                int i8 = i6;
                while (i8 < str4.length() && str4.charAt(i8) != ':') {
                    i8++;
                }
                do {
                    i8++;
                    if (i8 >= str4.length()) {
                        break;
                    }
                } while (Qg3.j(str4.charAt(i8)));
                if (i8 >= str4.length() || str4.charAt(i8) != '\"') {
                    z2 = z3;
                } else {
                    int i9 = i8 + 1;
                    StringBuilder sb = new StringBuilder();
                    while (i9 < str4.length()) {
                        char cCharAt = str4.charAt(i9);
                        if (cCharAt == '\\' && (i4 = i9 + 1) < str4.length()) {
                            char cCharAt2 = str4.charAt(i4);
                            if (cCharAt2 == 'n' || cCharAt2 == 't' || cCharAt2 == 'r' || cCharAt2 == 'u') {
                                sb.append(' ');
                            } else {
                                sb.append(cCharAt2);
                            }
                            i9 += cCharAt2 == 'u' ? 6 : 2;
                        } else {
                            if (cCharAt == '\"') {
                                break;
                            }
                            sb.append(cCharAt);
                            i9++;
                        }
                    }
                    z2 = false;
                    String string = AbstractC5868ln2.s0(AbstractC8011tn2.r(sb.toString(), "  ", " ", false)).toString();
                    if (string.length() > 0) {
                        if (arrayList.isEmpty()) {
                            arrayList.add(string);
                            break;
                        }
                        Iterator it = arrayList.iterator();
                        do {
                            if (!it.hasNext()) {
                                arrayList.add(string);
                                break;
                            }
                        } while (!AbstractC8011tn2.n((String) it.next(), string));
                    }
                    i6 = i9 + 1;
                }
                z3 = z2;
            }
            z = z3;
            strQ = AbstractC6552oM.Q(arrayList, " — ", null, null, null, 62);
            if (strQ.length() > 220) {
                strQ = AbstractC5868ln2.p0(219, strQ).concat("…");
            }
        }
        String strE = AbstractC8011tn2.o(strQ) ? "" : AbstractC6079mb1.e(" GitHub bola: ", strQ, ".");
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return "GitHub tak pahunch hi nahi payi — internet check kar lo, token bilkul theek hai.";
            case 1:
                return "GitHub token ab kaam nahi kar raha — lagta hai revoke ya expire ho gaya. Settings → Connectors me GitHub ko dobara link karo.";
            case 2:
                return AbstractC6079mb1.e("Token ke paas iski permission nahi hai.", strE, " Fine-grained token me is repo ko Contents ka (aur issue ke liye Issues ka) write access dena padega.");
            case 3:
                if (l4 != null) {
                    long jLongValue2 = l4.longValue();
                    if (jLongValue2 > 0) {
                        r2 = (int) ((jLongValue2 + ((long) 59)) / ((long) 60));
                    } else if (l3 != null) {
                        jLongValue = l3.longValue() - (jCurrentTimeMillis / ((long) 1000));
                        if (jLongValue <= 0) {
                            r2 = z;
                        } else {
                            r2 = (int) ((jLongValue + ((long) 59)) / ((long) 60));
                        }
                    } else {
                        r2 = z;
                    }
                } else if (l3 != null) {
                    jLongValue = l3.longValue() - (jCurrentTimeMillis / ((long) 1000));
                    if (jLongValue <= 0) {
                        r2 = z;
                    } else {
                        r2 = (int) ((jLongValue + ((long) 59)) / ((long) 60));
                    }
                } else {
                    r2 = z;
                }
                return AbstractC1329Mu.h("GitHub ne abhi rate limit laga di hai", r2 > 0 ? AbstractC1329Mu.g(" — ", r2, " minute baad phir try karti hoon.") : " — thodi der me phir try karna.");
            case 4:
                str3 = "' nahi mila. Ya to naam galat hai, ya token ko is repo ka access hi nahi diya gaya — private repo pe GitHub 404 hi bhejta hai, isliye dono cheezein bilkul ek jaisi dikhti hain.";
                break;
            case 5:
                str3 = "' beech me kisi aur ne badal di — mera version purana ho gaya. Dobara padh ke likhna padega.";
                break;
            case 6:
                return AbstractC5868ln2.s0("GitHub ne ye request hi mana kar di." + strE).toString();
            case 7:
                return AbstractC1329Mu.g("GitHub ki apni taraf se dikkat hai (error ", i5, ") — thodi der me theek ho jayega.");
            case 8:
                if (i5 == -2) {
                    return AbstractC6079mb1.e("Ye request main bhej hi nahi sakti — '", str, "' me aisa hissa hai ('..' ya '#' jaisa) jo request ko chupke se kisi doosre GitHub endpoint pe bhej deta hai. Sahi file path / repo naam do. PR merge karna ho to `github_merge_pr` hi use karo.");
                }
                if (i5 == 451) {
                    return "Ye repo legal reason se block hai (451), GitHub isse serve hi nahi karta.";
                }
                return AbstractC5868ln2.s0("GitHub se error " + i5 + " aaya." + strE).toString();
            default:
                throw new C6288nN();
        }
        return AbstractC6079mb1.e("'", str, str3);
    }

    public static boolean y(float[] fArr, List list, float f) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((float[]) it.next()).length == fArr.length) {
                return z(fArr, list) >= f;
            }
        }
        return true;
    }

    public static float z(float[] fArr, List list) {
        Iterator it = list.iterator();
        float fMax = -1.0f;
        while (it.hasNext()) {
            float[] fArr2 = (float[]) it.next();
            if (fArr2.length == fArr.length) {
                fMax = Math.max(fMax, C(fArr, fArr2));
            }
        }
        return fMax;
    }

    public C6102mg H(Context context) {
        C6102mg c6102mg = C6102mg.n;
        if (c6102mg == null) {
            synchronized (this) {
                c6102mg = C6102mg.n;
                if (c6102mg == null) {
                    c6102mg = new C6102mg(context.getApplicationContext());
                    C6102mg.n = c6102mg;
                }
            }
        }
        return c6102mg;
    }

    public T40 I(Context context) {
        T40 t40 = T40.c;
        if (t40 == null) {
            synchronized (this) {
                t40 = T40.c;
                if (t40 == null) {
                    t40 = new T40(context.getApplicationContext());
                    T40.c = t40;
                }
            }
        }
        return t40;
    }

    public ZA2 J() {
        return b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
    }

    public ZA2 K() {
        return b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
    }

    public ZA2 M() {
        return b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public Object V(Context context, List list, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9655zw2 c9655zw2;
        C6536oI c6536oI;
        Context context2;
        Object obj;
        List<C0717Gw2> list2;
        C0717Gw2 c0717Gw2;
        long j;
        boolean z;
        LinkedHashMap linkedHashMap;
        Object nu1;
        String strJ;
        if (interfaceC4174fU instanceof C9655zw2) {
            c9655zw2 = (C9655zw2) interfaceC4174fU;
            int i = c9655zw2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9655zw2.W = i - Integer.MIN_VALUE;
            } else {
                c9655zw2 = new C9655zw2(this, interfaceC4174fU);
            }
        } else {
            c9655zw2 = new C9655zw2(this, interfaceC4174fU);
        }
        Object obj2 = c9655zw2.U;
        XU xu = XU.O;
        int i2 = c9655zw2.W;
        if (i2 == 0) {
            Gg3.i(obj2);
            int size = list.size();
            int iMax = size > 0 ? Math.max(6144, 61440 / size) : 61440;
            ArrayList<C3620dP0> arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0717Gw2 c0717Gw3 = (C0717Gw2) it.next();
                synchronized (c0717Gw3) {
                    try {
                        long jLongValue = c0717Gw3.l.c;
                        Long l = c0717Gw3.r;
                        if (l != null && l.longValue() - jLongValue > 1048576) {
                            jLongValue = l.longValue() - 196608;
                        }
                        C6029mP0 c6029mP0 = c0717Gw3.l;
                        if (jLongValue > c6029mP0.c) {
                            c6029mP0.b(jLongValue);
                        }
                        c0717Gw2 = c0717Gw3;
                        try {
                            C3620dP0 c3620dP0 = new C3620dP0(iMax, c0717Gw3.l.c, c0717Gw3.b, c0717Gw3.e);
                            arrayList.add(c3620dP0);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c0717Gw2 = c0717Gw3;
                    }
                }
            }
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            StringBuilder sb = new StringBuilder();
            for (C3620dP0 c3620dP1 : arrayList) {
                sb.append("f=");
                List list3 = AbstractC7252qy2.a;
                sb.append(AbstractC7252qy2.b(c3620dP1.b));
                sb.append("; if [ -f \"$f\" ]; then s=$(wc -c < \"$f\" 2>/dev/null); s=$((s+0)); echo \"MAYA_LIVE_READ ");
                String str = c3620dP1.a;
                sb.append(str);
                sb.append(" size=$s from=");
                long j2 = c3620dP1.c;
                sb.append(j2);
                sb.append("\"; tail -c +");
                sb.append(j2 + 1);
                sb.append(" \"$f\" 2>/dev/null | head -c ");
                AbstractC0094Ax.s(c3620dP1.d, " | base64 -w 0 2>/dev/null; echo; else echo \"MAYA_LIVE_READ ", str, " none\"; fi\n", sb);
            }
            C7787sy2 c7787sy2J = C1556Oy2.j(context, sb.toString());
            if (c7787sy2J == null) {
                return new C9387yw2(false, true, false, "not_sent", 5);
            }
            C1556Oy2 c1556Oy3 = C1556Oy2.a;
            c9655zw2.R = this;
            c9655zw2.S = context;
            c9655zw2.T = list;
            c9655zw2.W = 1;
            Object objB = c1556Oy3.b(c7787sy2J, 5000L, c9655zw2);
            if (objB == xu) {
                return xu;
            }
            c6536oI = this;
            context2 = context;
            obj = objB;
            list2 = list;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list4 = c9655zw2.T;
            context2 = c9655zw2.S;
            c6536oI = c9655zw2.R;
            Gg3.i(obj2);
            list2 = list4;
            obj = obj2;
        }
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) obj;
        if (abstractC0517Ey2 == null) {
            return new C9387yw2(false, true, false, "timeout", 5);
        }
        boolean z2 = abstractC0517Ey2 instanceof C9395yy2;
        Long l2 = null;
        C9395yy2 c9395yy2 = z2 ? (C9395yy2) abstractC0517Ey2 : null;
        if (c9395yy2 == null) {
            c6536oI.getClass();
            if (z2) {
                strJ = "ran";
            } else if (abstractC0517Ey2.equals(C8859wy2.a)) {
                strJ = "not_installed";
            } else if (abstractC0517Ey2.equals(C8591vy2.a)) {
                strJ = "no_permission";
            } else if (abstractC0517Ey2.equals(C8055ty2.a)) {
                strJ = "external_apps_blocked";
            } else if (abstractC0517Ey2.equals(C9127xy2.a)) {
                strJ = "not_running";
            } else if (abstractC0517Ey2 instanceof C0101Ay2) {
                strJ = "start_failed";
            } else if (abstractC0517Ey2 instanceof C9663zy2) {
                strJ = AbstractC6494o8.j("refused_", ((C9663zy2) abstractC0517Ey2).a);
            } else if (abstractC0517Ey2 instanceof C0205By2) {
                strJ = "still_running";
            } else if (abstractC0517Ey2 instanceof C0413Dy2) {
                strJ = "vanished";
            } else if (abstractC0517Ey2 instanceof C0309Cy2) {
                strJ = "timed_out";
            } else {
                if (!abstractC0517Ey2.equals(C8323uy2.a)) {
                    throw new C6288nN();
                }
                strJ = "launched";
            }
            return new C9387yw2(false, true, false, strJ, 5);
        }
        boolean z3 = false;
        int i3 = 6;
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(c9395yy2.a, "\r", "", false), new char[]{'\n'}, 0, 6);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i4 = 0;
        while (true) {
            j = 0;
            if (i4 >= listD0.size()) {
                break;
            }
            String str2 = (String) listD0.get(i4);
            if (AbstractC8011tn2.u(str2, "MAYA_LIVE_READ ", z3)) {
                String string = AbstractC5868ln2.s0(str2.substring(15)).toString();
                char[] cArr = new char[1];
                cArr[z3 ? 1 : 0] = ' ';
                List listD1 = AbstractC5868ln2.d0(string, cArr, z3 ? 1 : 0, i3);
                String str3 = (String) AbstractC6552oM.L(z3 ? 1 : 0, listD1);
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.length() != 0) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= str3.length()) {
                            if (!AbstractC2894ag3.b(AbstractC6552oM.L(1, listD1), "none")) {
                                List<String> listD = AbstractC6552oM.D(listD1, 1);
                                ArrayList arrayList2 = new ArrayList();
                                for (String str4 : listD) {
                                    int iK = AbstractC5868ln2.K(str4, '=', 0, false, 6);
                                    C5911ly1 c5911ly1 = iK > 0 ? new C5911ly1(str4.substring(0, iK), str4.substring(iK + 1)) : null;
                                    if (c5911ly1 != null) {
                                        arrayList2.add(c5911ly1);
                                    }
                                }
                                Map mapK = PU0.k(arrayList2);
                                String str5 = (String) mapK.get("size");
                                Long lK = str5 != null ? AbstractC7743sn2.k(str5) : null;
                                String str6 = (String) mapK.get("from");
                                Long lK2 = str6 != null ? AbstractC7743sn2.k(str6) : null;
                                int i6 = i4 + 1;
                                String str7 = (String) AbstractC6552oM.L(i6, listD0);
                                if (lK == null || lK2 == null || str7 == null || AbstractC8011tn2.u(str7, "MAYA_LIVE_READ ", false)) {
                                    i4 = i6;
                                } else {
                                    try {
                                        nu1 = Base64.getDecoder().decode(AbstractC5868ln2.s0(str7).toString());
                                    } catch (Throwable th3) {
                                        nu1 = new NU1(th3);
                                    }
                                    if (nu1 instanceof NU1) {
                                        nu1 = null;
                                    }
                                    byte[] bArr = (byte[]) nu1;
                                    if (bArr != null) {
                                        linkedHashMap2.put(str3, new C3352cP0(lK, lK2.longValue(), bArr));
                                    }
                                    i4 += 2;
                                }
                                l2 = null;
                                break;
                            }
                            linkedHashMap2.put(str3, new C3352cP0(l2, 0L, new byte[0]));
                        } else if (Character.isLetterOrDigit(str3.charAt(i5))) {
                            i5++;
                        }
                        i4++;
                        break;
                    }
                }
                i4++;
                break;
                i3 = 6;
                z3 = false;
            } else {
                i4++;
            }
        }
        if (linkedHashMap2.isEmpty()) {
            return new C9387yw2(false, true, false, AbstractC6494o8.j("unreadable_exit_", c9395yy2.c), 5);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = false;
        for (C0717Gw2 c0717Gw4 : list2) {
            C3352cP0 c3352cP0 = (C3352cP0) linkedHashMap2.get(c0717Gw4.b);
            if (c3352cP0 != null) {
                synchronized (c0717Gw4) {
                    try {
                        c0717Gw4.u++;
                        long j3 = jElapsedRealtime - c0717Gw4.j;
                        if (c3352cP0.a == null) {
                            c0717Gw4.s++;
                            if (c0717Gw4.a() && c0717Gw4.f && j3 > 10000) {
                                c0717Gw4.t = true;
                            }
                            if (c0717Gw4.a() || c0717Gw4.s < 2) {
                                linkedHashMap = linkedHashMap2;
                            } else {
                                linkedHashMap = linkedHashMap2;
                                c0717Gw4.t = c0717Gw4.l.c == j;
                                F(c0717Gw4, j3);
                            }
                        } else {
                            linkedHashMap = linkedHashMap2;
                            c0717Gw4.s = 0;
                            c0717Gw4.t = false;
                            c0717Gw4.r = c3352cP0.a;
                            c0717Gw4.v += (long) c3352cP0.c.length;
                            String strA = c0717Gw4.l.a(c3352cP0.c, c3352cP0.b);
                            if (strA.length() > 0) {
                                c0717Gw4.k.d(j3, strA);
                                z4 = true;
                            }
                            boolean z5 = (c0717Gw4.l.d != null) || (c3352cP0.c.length == 0 && c3352cP0.b >= c3352cP0.a.longValue());
                            if (!c0717Gw4.a() && z5) {
                                F(c0717Gw4, j3);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                linkedHashMap2 = linkedHashMap;
                j = 0;
            }
        }
        for (C0717Gw2 c0717Gw5 : list2) {
            if (c0717Gw5.q && !c0717Gw5.w) {
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                synchronized (c0717Gw5) {
                    if (c0717Gw5.w || !c0717Gw5.q) {
                        z = false;
                    } else {
                        c0717Gw5.w = true;
                        z = true;
                    }
                }
                if (z) {
                    AbstractC5030if3.f(C2276Vw2.b, null, 0, new C1756Qw2(context2, c0717Gw5, null), 3);
                }
            }
        }
        return new C9387yw2(z4, false, true, null, 10);
    }

    public void X(short[] sArr, int i) {
        if (c0 == null) {
            return;
        }
        synchronized (this) {
            RandomAccessFile randomAccessFile = c0;
            if (randomAccessFile == null) {
                return;
            }
            int i2 = i * 2;
            try {
                byte[] bArr = new byte[i2];
                for (int i3 = 0; i3 < i; i3++) {
                    short s = sArr[i3];
                    int i4 = i3 * 2;
                    bArr[i4] = (byte) (s & 255);
                    bArr[i4 + 1] = (byte) ((s >> 8) & 255);
                }
                randomAccessFile.write(bArr);
                long j = e0 + ((long) i2);
                e0 = j;
                if (j - f0 >= 320000) {
                    long filePointer = randomAccessFile.getFilePointer();
                    randomAccessFile.seek(0L);
                    randomAccessFile.write(T(e0));
                    randomAccessFile.seek(filePointer);
                    f0 = e0;
                }
                if (e0 >= g0) {
                    File file = d0;
                    if (file != null) {
                        file.getName();
                    }
                    a0();
                }
            } catch (Throwable unused) {
                a0();
            }
        }
    }

    @Override // defpackage.InterfaceC5909ly
    public C2464Xr2 c() {
        return C2464Xr2.b;
    }

    @Override // defpackage.InterfaceC5909ly
    public long d() {
        return -1L;
    }

    @Override // defpackage.InterfaceC6312nT
    public long e(long j, long j2) {
        if (C2088Ub2.d(j) <= C2088Ub2.d(j2) && C2088Ub2.b(j) <= C2088Ub2.b(j2)) {
            return AbstractC4773hh3.a(1.0f, 1.0f);
        }
        float fMin = Math.min(C2088Ub2.d(j2) / C2088Ub2.d(j), C2088Ub2.b(j2) / C2088Ub2.b(j));
        return AbstractC4773hh3.a(fMin, fMin);
    }

    @Override // defpackage.InterfaceC0820Hw1
    public Object f(long j, C8605w12 c8605w12, InterfaceC4174fU interfaceC4174fU) {
        C8605w12 c8605w13 = new C8605w12(c8605w12.V, interfaceC4174fU);
        c8605w13.U = j;
        UG2 ug2 = UG2.a;
        Object objU = c8605w13.u(ug2);
        return objU == XU.O ? objU : ug2;
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5105iy g() {
        return EnumC5105iy.O;
    }

    @Override // defpackage.KM1
    public Object get() {
        return Integer.valueOf(IZ1.R);
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC1313Mq.class, Executor.class)));
    }

    @Override // defpackage.InterfaceC0820Hw1
    public boolean i() {
        return false;
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5641ky j() {
        return EnumC5641ky.O;
    }

    @Override // defpackage.InterfaceC0820Hw1
    public long k(long j, int i, C8006tm1 c8006tm1) {
        c8006tm1.getClass();
        C9141y12 c9141y12 = (C9141y12) c8006tm1.Q;
        return new C1935Sp1(C9141y12.a(c9141y12, c9141y12.h, j, c9141y12.g)).a;
    }

    @Override // defpackage.InterfaceC5909ly
    public int l() {
        return 1;
    }

    @Override // defpackage.InterfaceC0820Hw1
    public InterfaceC3170bi1 m() {
        return C2527Yh1.b;
    }

    @Override // defpackage.E92
    public AbstractC2959aw1 n(long j, EnumC8144uI0 enumC8144uI0, GY gy) {
        float fV = gy.V(AbstractC6000mI.a);
        return new C2583Yv1(new C6298nP1(-fV, 0.0f, C2088Ub2.d(j) + fV, C2088Ub2.b(j)));
    }

    @Override // defpackage.InterfaceC7451ri
    public void o(GY gy, int i, int[] iArr, int[] iArr2) {
        AbstractC8255ui.b(iArr, iArr2, false);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x0117  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00de, please report this as an issue */
    public Object p(InterfaceC4174fU interfaceC4174fU, Context context, String str) throws JSONException {
        QC qc;
        C3834eC c3834eC;
        boolean zBooleanValue;
        String strI;
        String str2;
        String str3;
        String strE;
        int i;
        if (interfaceC4174fU instanceof QC) {
            qc = (QC) interfaceC4174fU;
            int i2 = qc.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qc.V = i2 - Integer.MIN_VALUE;
            } else {
                qc = new QC(this, interfaceC4174fU);
            }
        } else {
            qc = new QC(this, interfaceC4174fU);
        }
        Object objQ = qc.T;
        XU xu = XU.O;
        int i3 = qc.V;
        if (i3 != 0) {
            if (i3 == 1) {
                str = (String) qc.S;
                context = (Context) qc.R;
                Gg3.i(objQ);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3834eC = (C3834eC) qc.S;
                str = (String) qc.R;
                Gg3.i(objQ);
            }
            zBooleanValue = ((Boolean) objQ).booleanValue();
            if (c3834eC == null && (i = c3834eC.q) != 0) {
                boolean z = i == 10;
                String string = AbstractC5868ln2.s0(str).toString();
                String str4 = "dost";
                if (string.length() != 0) {
                    if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                        string = "dost";
                    }
                    str4 = string;
                }
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC7055qD2.k(str4, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo."), " Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            if (c3834eC != null) {
                if (c3834eC.b() == 0) {
                    str3 = "safed";
                } else {
                    str3 = "kaali";
                }
                String str5 = 1 - c3834eC.b() == 0 ? "safed" : "kaali";
                if (c3834eC.h) {
                    strE = "Break Boss ka.";
                } else {
                    strE = AbstractC6079mb1.e("Break ", str, " ka.");
                }
                strI = AbstractC1329Mu.i(str5, " se. ", strE, AbstractC0094Ax.n("Boss ", str3, " goti se hain, ", str, " "));
                if (strI == null) {
                    strI = "Board aate hi dikhega kaun safed hai.";
                }
            } else {
                strI = "Board aate hi dikhega kaun safed hai.";
            }
            if (zBooleanValue) {
                str2 = "Board screen pe hai. ";
            } else {
                str2 = "";
            }
            StringBuilder sbC = AbstractC2868ab2.c(str, " ke saath carrom shuru. ", strI, " ", str2);
            sbC.append("Boss shot ungli se maarte hain; 'tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati.");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        Gg3.i(objQ);
        HB.a.f(context);
        SC sc = new SC(2, null);
        qc.R = context;
        qc.S = str;
        qc.V = 1;
        objQ = AbstractC6885pb3.q(4000L, sc, qc);
        if (objQ == xu) {
            return xu;
        }
        C3834eC c3834eC2 = (C3834eC) objQ;
        C8289uq0 c8289uq0 = C8289uq0.l0;
        qc.R = str;
        qc.S = c3834eC2;
        qc.V = 2;
        Object objB = c8289uq0.B(context, qc);
        if (objB == xu) {
            return xu;
        }
        c3834eC = c3834eC2;
        objQ = objB;
        zBooleanValue = ((Boolean) objQ).booleanValue();
        if (c3834eC == null) {
        }
        if (c3834eC != null) {
            if (c3834eC.b() == 0) {
                str3 = "safed";
            } else {
                str3 = "kaali";
            }
            if (1 - c3834eC.b() == 0) {
            }
            if (c3834eC.h) {
                strE = "Break Boss ka.";
            } else {
                strE = AbstractC6079mb1.e("Break ", str, " ka.");
            }
            strI = AbstractC1329Mu.i(str5, " se. ", strE, AbstractC0094Ax.n("Boss ", str3, " goti se hain, ", str, " "));
            if (strI == null) {
                strI = "Board aate hi dikhega kaun safed hai.";
            }
        } else {
            strI = "Board aate hi dikhega kaun safed hai.";
        }
        if (zBooleanValue) {
            str2 = "Board screen pe hai. ";
        } else {
            str2 = "";
        }
        StringBuilder sbC2 = AbstractC2868ab2.c(str, " ke saath carrom shuru. ", strI, " ", str2);
        sbC2.append("Boss shot ungli se maarte hain; 'tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati.");
        return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5373jy r() {
        return EnumC5373jy.O;
    }

    @Override // defpackage.InterfaceC6944po2
    public C8795wi3 t(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = C3920eX1.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? W83.k(bundle) : W83.k(null);
    }

    public String toString() {
        switch (this.O) {
            case 20:
                return "Arrangement#Top";
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return "Empty";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
        RA0 ra0 = AbstractC5573kh1.S;
        if (Log.isLoggable((String) ra0.P, 6)) {
            ra0.v("Error preloading model resource");
        }
    }
}
