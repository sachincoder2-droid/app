package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: jF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5185jF0 {
    public static volatile long d;
    public static final C5185jF0 a = new C5185jF0();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final AtomicBoolean f = new AtomicBoolean(false);

    /* JADX WARN: Code duplicated, block: B:104:0x032a  */
    /* JADX WARN: Code duplicated, block: B:105:0x032c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0342 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0346  */
    /* JADX WARN: Code duplicated, block: B:111:0x034a A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x034e  */
    /* JADX WARN: Code duplicated, block: B:114:0x034f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0353 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0356  */
    /* JADX WARN: Code duplicated, block: B:121:0x035c A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x039f  */
    /* JADX WARN: Code duplicated, block: B:126:0x03d6 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x03df A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:133:0x03fd A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0408 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:16:0x0063, B:106:0x0339, B:108:0x0342, B:111:0x034a, B:116:0x0353, B:121:0x035c, B:124:0x03a3, B:126:0x03d6, B:128:0x03df, B:130:0x03e5, B:131:0x03e8, B:133:0x03fd, B:134:0x0402, B:136:0x0408, B:137:0x0416, B:23:0x00a3, B:102:0x02d5, B:26:0x00e3, B:59:0x0243, B:61:0x024c, B:64:0x0253, B:69:0x025b, B:72:0x0261, B:76:0x026b, B:88:0x028c, B:98:0x02b1, B:139:0x0422, B:143:0x042a, B:89:0x0293, B:80:0x0275, B:82:0x027f, B:35:0x0129, B:40:0x015c, B:42:0x016c, B:47:0x0181, B:49:0x018f, B:52:0x019e, B:55:0x01ce), top: B:151:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x025e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x035c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(Context context, C8428vM0 c8428vM0, InterfaceC4174fU interfaceC4174fU) {
        C4383gF0 c4383gF0;
        String str;
        String str2;
        C4383gF0 c4383gF1;
        String str3;
        String str4;
        long j;
        String str5;
        C5185jF0 c5185jF0;
        SharedPreferences sharedPreferences;
        String str6;
        String str7;
        String str8;
        AtomicBoolean atomicBoolean;
        boolean z;
        JSONObject jSONObject;
        String str9;
        byte[] bArr;
        String str10;
        String strD;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        long j2;
        String str16;
        C3847eF0 c3847eF0;
        int i;
        JSONObject jSONObjectB;
        String strOptString;
        C1781Rd c1781Rd;
        Object objD;
        C3847eF0 c3847eF1;
        String str17;
        JSONObject jSONObject2;
        String str18;
        int i2;
        SharedPreferences sharedPreferences2;
        C5185jF0 c5185jF1;
        AbstractC2093Ud abstractC2093Ud;
        C1781Rd c1781Rd2;
        JSONObject jSONObject3;
        StringBuilder sb;
        List list;
        int size;
        C5185jF0 c5185jF2 = a;
        String str19 = "ATTEST sent result=";
        String str20 = "ATTEST not_delivered step=answer kind=";
        if (interfaceC4174fU instanceof C4383gF0) {
            c4383gF0 = (C4383gF0) interfaceC4174fU;
            int i3 = c4383gF0.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4383gF0.b0 = i3 - Integer.MIN_VALUE;
            } else {
                c4383gF0 = new C4383gF0(interfaceC4174fU);
            }
        } else {
            c4383gF0 = new C4383gF0(interfaceC4174fU);
        }
        Object objD2 = c4383gF0.a0;
        XU xu = XU.O;
        int i4 = c4383gF0.b0;
        UG2 ug2 = UG2.a;
        String str21 = "delivered_version_code";
        try {
            if (i4 == 0) {
                Gg3.i(objD2);
                if (c.get()) {
                    f("keystore_busy");
                } else {
                    AtomicBoolean atomicBoolean2 = b;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        SharedPreferences sharedPreferences3 = context.getSharedPreferences("key_attest", 0);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C4383gF0 c4383gF2 = c4383gF0;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Long l = new Long(d);
                        if (l.longValue() <= 0) {
                            l = null;
                        }
                        Long l2 = l != null ? new Long(jElapsedRealtime - l.longValue()) : null;
                        long j3 = sharedPreferences3.getLong("last_attempt_ms", 0L);
                        long j4 = sharedPreferences3.getLong("last_delivered_ms", 0L);
                        String string = sharedPreferences3.getString("last_result", "");
                        Qb3 qb3A = Sb3.a(jCurrentTimeMillis, j3, j4, string == null ? "" : string, sharedPreferences3.getInt("delivered_version_code", 0), l2);
                        if (qb3A instanceof C5581kj) {
                            f(qb3A.d());
                            atomicBoolean = atomicBoolean2;
                            z = false;
                        } else {
                            String strD2 = qb3A.d();
                            d = AbstractC9316yf3.c(jElapsedRealtime, 1L);
                            sharedPreferences3.edit().putLong("last_attempt_ms", jCurrentTimeMillis).putString("last_result", "started").apply();
                            String strK = c8428vM0.Q.k();
                            int[] iArr = C4103fC0.a;
                            String strD3 = C4103fC0.d(context);
                            if (strD3 == null) {
                                strD3 = "";
                            }
                            C4273fq1 c4273fq1 = C9558za2.a;
                            JSONObject jSONObjectPut = new JSONObject().put("step", "challenge").put("device_id", strK).put("app_version", "5.2.73").put("signature_hash", strD3);
                            c4383gF2.R = c5185jF2;
                            c4383gF2.S = sharedPreferences3;
                            c4383gF2.T = strD2;
                            c4383gF2.U = strK;
                            c4383gF2.V = strD3;
                            c4383gF2.W = "5.2.73";
                            c4383gF2.Y = jCurrentTimeMillis;
                            c4383gF2.b0 = 1;
                            str = " why=";
                            str2 = "last_delivered_ms";
                            c4383gF1 = c4383gF2;
                            str3 = "";
                            String str22 = strD3;
                            str4 = "ok";
                            objD2 = C9558za2.d("/api/android/attest", jSONObjectPut, strK, 30000L, c4383gF2, 120);
                            if (objD2 == xu) {
                                return xu;
                            }
                            j = jCurrentTimeMillis;
                            str5 = "5.2.73";
                            c5185jF0 = c5185jF2;
                            sharedPreferences = sharedPreferences3;
                            str6 = str22;
                            str7 = strD2;
                            str8 = strK;
                        }
                        atomicBoolean.set(z);
                    } else {
                        f("in_flight");
                    }
                }
                return ug2;
            }
            if (i4 == 1) {
                long j5 = c4383gF0.Y;
                String str23 = c4383gF0.W;
                String str24 = (String) c4383gF0.V;
                String str25 = (String) c4383gF0.U;
                String str26 = c4383gF0.T;
                SharedPreferences sharedPreferences4 = c4383gF0.S;
                C5185jF0 c5185jF3 = c4383gF0.R;
                Gg3.i(objD2);
                str = " why=";
                str2 = "last_delivered_ms";
                str3 = "";
                str8 = str25;
                sharedPreferences = sharedPreferences4;
                str7 = str26;
                str6 = str24;
                str4 = "ok";
                c5185jF0 = c5185jF3;
                c4383gF1 = c4383gF0;
                str5 = str23;
                j = j5;
            } else if (i4 == 2) {
                long j6 = c4383gF0.Y;
                String str27 = c4383gF0.X;
                String str28 = c4383gF0.W;
                String str29 = (String) c4383gF0.V;
                String str30 = (String) c4383gF0.U;
                String str31 = c4383gF0.T;
                SharedPreferences sharedPreferences5 = c4383gF0.S;
                C5185jF0 c5185jF4 = c4383gF0.R;
                Gg3.i(objD2);
                str19 = "ATTEST sent result=";
                str20 = "ATTEST not_delivered step=answer kind=";
                str11 = str27;
                str = " why=";
                str2 = "last_delivered_ms";
                str13 = str28;
                str21 = "delivered_version_code";
                str16 = "not_delivered";
                str14 = str29;
                str9 = "last_result";
                str12 = str31;
                sharedPreferences = sharedPreferences5;
                str15 = str30;
                c5185jF0 = c5185jF4;
                c4383gF1 = c4383gF0;
                str4 = "ok";
                j2 = j6;
                c3847eF0 = (C3847eF0) objD2;
                i = Build.VERSION.SDK_INT;
                jSONObjectB = Ub3.b(str15, str13, str14, str11, c3847eF0.a, (ArrayList) c3847eF0.b, c3847eF0.c, c3847eF0.d, i);
                strOptString = jSONObjectB.optString("result");
                C4273fq1 c4273fq2 = C9558za2.a;
                c4383gF1.R = c5185jF0;
                c4383gF1.S = sharedPreferences;
                c4383gF1.T = str12;
                c4383gF1.U = c3847eF0;
                c4383gF1.V = jSONObjectB;
                c4383gF1.W = strOptString;
                c4383gF1.X = null;
                c4383gF1.Y = j2;
                c4383gF1.Z = i;
                c4383gF1.b0 = 3;
                c1781Rd = null;
                objD = C9558za2.d("/api/android/attest", jSONObjectB, str15, 30000L, c4383gF1, 120);
                if (objD == xu) {
                    return xu;
                }
                c3847eF1 = c3847eF0;
                objD2 = objD;
                str17 = str12;
                jSONObject2 = jSONObjectB;
                str18 = strOptString;
                C5185jF0 c5185jF5 = c5185jF0;
                i2 = i;
                sharedPreferences2 = sharedPreferences;
                c5185jF1 = c5185jF5;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = c4383gF0.Z;
                long j7 = c4383gF0.Y;
                str18 = c4383gF0.W;
                jSONObject2 = (JSONObject) c4383gF0.V;
                c3847eF1 = (C3847eF0) c4383gF0.U;
                str17 = c4383gF0.T;
                sharedPreferences2 = c4383gF0.S;
                C5185jF0 c5185jF6 = c4383gF0.R;
                Gg3.i(objD2);
                str19 = "ATTEST sent result=";
                str20 = "ATTEST not_delivered step=answer kind=";
                c5185jF1 = c5185jF6;
                str = " why=";
                str2 = "last_delivered_ms";
                str21 = "delivered_version_code";
                str16 = "not_delivered";
                c1781Rd = null;
                j2 = j7;
                i2 = i5;
                str4 = "ok";
                str9 = "last_result";
            }
            abstractC2093Ud = (AbstractC2093Ud) objD2;
            c5185jF1.getClass();
            if (abstractC2093Ud instanceof C1781Rd) {
                c1781Rd2 = (C1781Rd) abstractC2093Ud;
            } else {
                c1781Rd2 = c1781Rd;
            }
            if (c1781Rd2 == null) {
                jSONObject3 = c1781Rd;
            } else {
                if (c1781Rd2.b != null) {
                    c1781Rd2 = c1781Rd;
                }
                if (c1781Rd2 != null) {
                    jSONObject3 = c1781Rd2.a;
                } else {
                    jSONObject3 = c1781Rd;
                }
            }
            if (jSONObject3 == 0) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c(str20 + d(abstractC2093Ud) + " result=" + str18 + " ms=" + c3847eF1.d + str + str17);
                sharedPreferences2.edit().putString(str9, str16).apply();
                atomicBoolean = b;
                z = false;
            } else {
                String str32 = str;
                sharedPreferences2.edit().putLong(str2, j2).putString(str9, str18).putInt(str21, 262).apply();
                File file2 = AbstractC3806e6.a;
                sb = new StringBuilder(str19);
                sb.append(str18);
                sb.append(" ms=");
                sb.append(c3847eF1.d);
                if (AbstractC2894ag3.b(str18, str4)) {
                    sb.append(" chain=");
                    list = c3847eF1.b;
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    sb.append(size);
                }
                sb.append(" sdk=");
                sb.append(i2);
                sb.append(str32);
                sb.append(str17);
                if (!jSONObject3.optBoolean(str4, false)) {
                    sb.append(" server_ok=false");
                }
                if (!AbstractC2894ag3.b(str18, str4)) {
                    sb.append(" detail=");
                    sb.append(jSONObject2.optString("detail"));
                }
                AbstractC3806e6.c(sb.toString());
                atomicBoolean = b;
                z = false;
            }
            atomicBoolean.set(z);
            return ug2;
            AbstractC2093Ud abstractC2093Ud2 = (AbstractC2093Ud) objD2;
            c5185jF0.getClass();
            C1781Rd c1781Rd3 = abstractC2093Ud2 instanceof C1781Rd ? (C1781Rd) abstractC2093Ud2 : null;
            if (c1781Rd3 == null) {
                jSONObject = null;
            } else {
                if (c1781Rd3.b == null) {
                    c1781Rd3 = null;
                }
                if (c1781Rd3 != null) {
                    jSONObject = c1781Rd3.a;
                } else {
                    jSONObject = null;
                }
            }
            String strOptString2 = jSONObject != null ? jSONObject.optString("challenge") : null;
            if (strOptString2 == null) {
                strOptString2 = str3;
            }
            if (strOptString2.length() == 0) {
                str9 = "last_result";
            } else {
                try {
                    byte[] bArrDecode = Base64.getUrlDecoder().decode(strOptString2);
                    str9 = "last_result";
                    bArr = bArrDecode.length == 32 ? bArrDecode : null;
                } catch (IllegalArgumentException unused) {
                    str9 = "last_result";
                }
            }
            if (jSONObject == null) {
                strD = d(abstractC2093Ud2);
                str10 = "bad_challenge";
            } else {
                str10 = "bad_challenge";
                if (jSONObject.optBoolean(str4, false)) {
                    strD = bArr == null ? str10 : null;
                } else {
                    strD = "not_ok";
                }
            }
            if (strD == null && bArr != null) {
                c4383gF1.R = c5185jF0;
                c4383gF1.S = sharedPreferences;
                c4383gF1.T = str7;
                c4383gF1.U = str8;
                c4383gF1.V = str6;
                c4383gF1.W = str5;
                c4383gF1.X = strOptString2;
                c4383gF1.Y = j;
                c4383gF1.b0 = 2;
                objD2 = c5185jF0.b(bArr, c4383gF1);
                if (objD2 == xu) {
                    return xu;
                }
                str11 = strOptString2;
                str12 = str7;
                str13 = str5;
                str14 = str6;
                str15 = str8;
                j2 = j;
                c3847eF0 = (C3847eF0) objD2;
                i = Build.VERSION.SDK_INT;
                jSONObjectB = Ub3.b(str15, str13, str14, str11, c3847eF0.a, (ArrayList) c3847eF0.b, c3847eF0.c, c3847eF0.d, i);
                strOptString = jSONObjectB.optString("result");
                C4273fq1 c4273fq3 = C9558za2.a;
                c4383gF1.R = c5185jF0;
                c4383gF1.S = sharedPreferences;
                c4383gF1.T = str12;
                c4383gF1.U = c3847eF0;
                c4383gF1.V = jSONObjectB;
                c4383gF1.W = strOptString;
                c4383gF1.X = null;
                c4383gF1.Y = j2;
                c4383gF1.Z = i;
                c4383gF1.b0 = 3;
                c1781Rd = null;
                objD = C9558za2.d("/api/android/attest", jSONObjectB, str15, 30000L, c4383gF1, 120);
                if (objD == xu) {
                    return xu;
                }
                c3847eF1 = c3847eF0;
                objD2 = objD;
                str17 = str12;
                jSONObject2 = jSONObjectB;
                str18 = strOptString;
                C5185jF0 c5185jF7 = c5185jF0;
                i2 = i;
                sharedPreferences2 = sharedPreferences;
                c5185jF1 = c5185jF7;
                abstractC2093Ud = (AbstractC2093Ud) objD2;
                c5185jF1.getClass();
                if (abstractC2093Ud instanceof C1781Rd) {
                    c1781Rd2 = (C1781Rd) abstractC2093Ud;
                } else {
                    c1781Rd2 = c1781Rd;
                }
                if (c1781Rd2 == null) {
                    jSONObject3 = c1781Rd;
                } else {
                    if (c1781Rd2.b != null) {
                        c1781Rd2 = c1781Rd;
                    }
                    if (c1781Rd2 != null) {
                        jSONObject3 = c1781Rd2.a;
                    } else {
                        jSONObject3 = c1781Rd;
                    }
                }
                if (jSONObject3 == 0) {
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c(str20 + d(abstractC2093Ud) + " result=" + str18 + " ms=" + c3847eF1.d + str + str17);
                    sharedPreferences2.edit().putString(str9, str16).apply();
                } else {
                    String str33 = str;
                    sharedPreferences2.edit().putLong(str2, j2).putString(str9, str18).putInt(str21, 262).apply();
                    File file4 = AbstractC3806e6.a;
                    sb = new StringBuilder(str19);
                    sb.append(str18);
                    sb.append(" ms=");
                    sb.append(c3847eF1.d);
                    if (AbstractC2894ag3.b(str18, str4)) {
                        sb.append(" chain=");
                        list = c3847eF1.b;
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        sb.append(size);
                    }
                    sb.append(" sdk=");
                    sb.append(i2);
                    sb.append(str33);
                    sb.append(str17);
                    if (!jSONObject3.optBoolean(str4, false)) {
                        sb.append(" server_ok=false");
                    }
                    if (!AbstractC2894ag3.b(str18, str4)) {
                        sb.append(" detail=");
                        sb.append(jSONObject2.optString("detail"));
                    }
                    AbstractC3806e6.c(sb.toString());
                    atomicBoolean = b;
                    z = false;
                }
                atomicBoolean.set(z);
                return ug2;
            }
            String str34 = str9;
            String str35 = str;
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("ATTEST not_delivered step=challenge kind=" + (strD == null ? str10 : strD) + str35 + str7);
            sharedPreferences.edit().putString(str34, "not_delivered").apply();
            atomicBoolean = b;
            z = false;
            atomicBoolean.set(z);
            return ug2;
        } catch (Throwable th) {
            b.set(false);
            throw th;
        }
    }

    public static C3847eF0 c(byte[] bArr, long j) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            try {
                keyStore.load(null);
                if (keyStore.containsAlias("maya_key_attest")) {
                    keyStore.deleteEntry("maya_key_attest");
                }
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("maya_key_attest", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr).build());
                keyPairGenerator.generateKeyPair();
                try {
                    Certificate[] certificateChain = keyStore.getCertificateChain("maya_key_attest");
                    if (certificateChain == null) {
                        return new C3847eF0("no_chain", null, "chain null", e(j));
                    }
                    if (certificateChain.length == 0) {
                        return new C3847eF0("no_chain", null, "chain empty", e(j));
                    }
                    try {
                        ArrayList arrayList = new ArrayList(certificateChain.length);
                        for (Certificate certificate : certificateChain) {
                            arrayList.add(certificate.getEncoded());
                        }
                        return new C3847eF0("ok", arrayList, null, e(j));
                    } catch (Throwable th) {
                        return new C3847eF0("no_chain", null, Ub3.f(th), e(j));
                    }
                } catch (Throwable th2) {
                    return new C3847eF0("no_chain", null, Ub3.f(th2), e(j));
                }
            } catch (Throwable th3) {
                return new C3847eF0("keygen_failed", null, Ub3.f(th3), e(j));
            }
        } catch (Throwable th4) {
            return new C3847eF0("no_keystore", null, Ub3.f(th4), e(j));
        }
    }

    public static String d(AbstractC2093Ud abstractC2093Ud) {
        String str;
        if (!(abstractC2093Ud instanceof C1885Sd)) {
            if (!(abstractC2093Ud instanceof C1989Td)) {
                if (abstractC2093Ud instanceof C1781Rd) {
                    return "unsigned";
                }
                throw new C6288nN();
            }
            int iC = AbstractC0094Ax.C(((C1989Td) abstractC2093Ud).a);
            if (iC == 0) {
                return "unverified";
            }
            if (iC == 1) {
                return "clock_skew";
            }
            throw new C6288nN();
        }
        C1885Sd c1885Sd = (C1885Sd) abstractC2093Ud;
        String str2 = c1885Sd.b;
        if (str2.length() != 0) {
            return str2;
        }
        int iC2 = AbstractC0094Ax.C(c1885Sd.a);
        if (iC2 == 0) {
            str = "offline";
        } else if (iC2 == 1) {
            str = "busy";
        } else if (iC2 == 2) {
            str = "server";
        } else {
            if (iC2 != 3) {
                throw new C6288nN();
            }
            str = "refused";
        }
        return str;
    }

    public static long e(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void f(String str) {
        if (e.compareAndSet(false, true)) {
            File file = AbstractC3806e6.a;
            PU1.f("ATTEST skip why=", str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(byte[] bArr, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4651hF0 c4651hF0;
        long j;
        C5185jF0 c5185jF0;
        C4682hN c4682hN;
        if (interfaceC4174fU instanceof C4651hF0) {
            c4651hF0 = (C4651hF0) interfaceC4174fU;
            int i = c4651hF0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4651hF0.W = i - Integer.MIN_VALUE;
            } else {
                c4651hF0 = new C4651hF0(this, interfaceC4174fU);
            }
        } else {
            c4651hF0 = new C4651hF0(this, interfaceC4174fU);
        }
        Object objA = c4651hF0.U;
        XU xu = XU.O;
        int i2 = c4651hF0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                j = c4651hF0.T;
                c4682hN = c4651hF0.S;
                c5185jF0 = c4651hF0.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        long jNanoTime = System.nanoTime();
        AtomicBoolean atomicBoolean = c;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return new C3847eF0("timeout", null, "previous keystore call still running", 0L);
        }
        C4682hN c4682hNA = Th3.a();
        try {
            Thread thread = new Thread(new UX(bArr, jNanoTime, c4682hNA, 2), "maya-key-attest");
            thread.setDaemon(true);
            thread.start();
            C4919iF0 c4919iF0 = new C4919iF0(c4682hNA, null);
            c4651hF0.R = this;
            c4651hF0.S = c4682hNA;
            c4651hF0.T = jNanoTime;
            c4651hF0.W = 1;
            Object objQ = AbstractC6885pb3.q(20000L, c4919iF0, c4651hF0);
            if (objQ == xu) {
                return xu;
            }
            j = jNanoTime;
            c5185jF0 = this;
            c4682hN = c4682hNA;
            objA = objQ;
        } catch (Throwable th) {
            atomicBoolean.set(false);
            return new C3847eF0("keygen_failed", null, Ub3.f(th), e(jNanoTime));
        }
        C3847eF0 c3847eF0 = (C3847eF0) objA;
        if (c3847eF0 != null) {
            return c3847eF0;
        }
        c5185jF0.getClass();
        C3847eF0 c3847eF1 = new C3847eF0("timeout", null, "deadline 20000 ms", e(j));
        if (c4682hN.j0(c3847eF1)) {
            return c3847eF1;
        }
        c4651hF0.R = null;
        c4651hF0.S = null;
        c4651hF0.W = 2;
        objA = c4682hN.A(c4651hF0);
        return objA == xu ? xu : objA;
    }
}
