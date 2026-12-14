package defpackage;

import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6122mk0 {
    public static volatile boolean r0;
    public static volatile boolean s0;
    public static volatile boolean t0;
    public static final AtomicInteger u0 = new AtomicInteger(0);
    public volatile long A;
    public volatile long B;
    public volatile int D;
    public volatile long E;
    public volatile long F;
    public volatile boolean G;
    public volatile long H;
    public volatile boolean I;
    public volatile boolean J;
    public volatile boolean K;
    public volatile boolean L;
    public volatile boolean M;
    public volatile boolean N;
    public volatile boolean O;
    public volatile long Q;
    public volatile String R;
    public volatile Boolean S;
    public volatile boolean T;
    public volatile boolean U;
    public volatile boolean V;
    public volatile boolean X;
    public volatile int Z;
    public final String a;
    public volatile int a0;
    public final XO0 b;
    public volatile String b0;
    public final boolean c;
    public volatile long c0;
    public final String d;
    public volatile int d0;
    public final InterfaceC0035Ai0 e;
    public volatile int e0;
    public final JSONArray f;
    public final C1563Pa1 g;
    public volatile long g0;
    public final String h;
    public volatile boolean h0;
    public final List i;
    public volatile int i0;
    public final String j;
    public final boolean k;
    public final String l;
    public volatile String l0;
    public volatile C7098qO1 n;
    public final boolean n0;
    public volatile boolean o;
    public final C4273fq1 o0;
    public volatile boolean p;
    public final String p0;
    public volatile long q;
    public final C5586kk0 q0;
    public volatile long r;
    public volatile long s;
    public C2020Tk2 t;
    public volatile long u;
    public volatile long x;
    public volatile boolean y;
    public volatile long z;
    public final C3639dU m = AbstractC8746wY2.d(AbstractC5651l00.b);
    public final AtomicInteger v = new AtomicInteger(0);
    public volatile YJ1 w = new YJ1(18);
    public final C7416rb C = new C7416rb(7);
    public final C1961Sw P = new C1961Sw(0, (byte) 0);
    public final ArrayList W = new ArrayList();
    public volatile String Y = "none";
    public final QZ1 f0 = new QZ1();
    public volatile UO0 j0 = new UO0(new TO0(4095, 0));
    public volatile C2754a92 k0 = new C2754a92(30000, null);
    public final int m0 = u0.incrementAndGet();

    public C6122mk0(String str, XO0 xo0, boolean z, String str2, C0836Ia1 c0836Ia1, JSONArray jSONArray, C1563Pa1 c1563Pa1, String str3, List list, String str4, boolean z2, String str5) {
        this.a = str;
        this.b = xo0;
        this.c = z;
        this.d = str2;
        this.e = c0836Ia1;
        this.f = jSONArray;
        this.g = c1563Pa1;
        this.h = str3;
        this.i = list;
        this.j = str4;
        this.k = z2;
        this.l = str5;
        boolean z3 = false;
        if (!z2 && !z) {
            z3 = true;
        }
        this.n0 = z3;
        this.o0 = z3 ? (C4273fq1) C4516gk0.c.getValue() : C4516gk0.b;
        this.p0 = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent";
        this.q0 = new C5586kk0(this, 0);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x03b4 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x03ba */
    /* JADX WARN: Code duplicated, block: B:108:0x01af A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01e4 A[Catch: all -> 0x01dc, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0202  */
    /* JADX WARN: Code duplicated, block: B:136:0x0204 A[Catch: all -> 0x01dc, TRY_LEAVE, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x020a A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:141:0x020c A[Catch: all -> 0x01dc, TRY_ENTER, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0232  */
    /* JADX WARN: Code duplicated, block: B:150:0x0235 A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0247  */
    /* JADX WARN: Code duplicated, block: B:161:0x024e A[Catch: all -> 0x01dc, TRY_ENTER, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0252 A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0258 A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x025c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0260 A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0270  */
    /* JADX WARN: Code duplicated, block: B:173:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x027b  */
    /* JADX WARN: Code duplicated, block: B:177:0x027e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0282 A[Catch: all -> 0x01dc, TryCatch #8 {all -> 0x01dc, blocks: (B:100:0x0192, B:222:0x03ac, B:106:0x01a9, B:108:0x01af, B:110:0x01b5, B:112:0x01bf, B:116:0x01c9, B:123:0x01e4, B:131:0x01f2, B:133:0x01f8, B:136:0x0204, B:141:0x020c, B:143:0x0216, B:145:0x0222, B:150:0x0235, B:152:0x023b, B:161:0x024e, B:163:0x0252, B:165:0x0258, B:168:0x0260, B:170:0x026a, B:179:0x0282, B:181:0x028d), top: B:258:0x010d }] */
    /* JADX WARN: Code duplicated, block: B:180:0x028b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v29, types: [qO1] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v1, types: [qO1] */
    /* JADX WARN: Type inference failed for: r1v16, types: [qO1] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [SO0] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [qO1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.C6122mk0 r32, defpackage.HS2 r33, long r34, defpackage.InterfaceC4174fU r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6122mk0.a(mk0, HS2, long, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0240  */
    /* JADX WARN: Code duplicated, block: B:105:0x024a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0259  */
    /* JADX WARN: Code duplicated, block: B:111:0x029d  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:135:0x0317  */
    /* JADX WARN: Code duplicated, block: B:139:0x031f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0323  */
    /* JADX WARN: Code duplicated, block: B:142:0x0330  */
    /* JADX WARN: Code duplicated, block: B:144:0x0335  */
    /* JADX WARN: Code duplicated, block: B:145:0x0341  */
    /* JADX WARN: Code duplicated, block: B:154:0x0362  */
    /* JADX WARN: Code duplicated, block: B:157:0x0377  */
    /* JADX WARN: Code duplicated, block: B:160:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[LOOP:0: B:103:0x0244->B:166:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:21:0x0059, B:23:0x005d, B:25:0x0064), top: B:160:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x019d  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    /* JADX WARN: Code duplicated, block: B:92:0x021b  */
    /* JADX WARN: Code duplicated, block: B:95:0x022f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0233  */
    /* JADX WARN: Code duplicated, block: B:99:0x0239  */
    public static final void b(C6122mk0 c6122mk0, int i, String str, String str2) {
        String str3;
        String str4;
        int i2;
        EnumC3887eP0 enumC3887eP0C;
        Object nu1;
        boolean z;
        Object obj;
        long j;
        String str5;
        YJ1 yj1;
        int size;
        String str6;
        C7098qO1 c7098qO1;
        long jG;
        long jElapsedRealtime;
        long j2;
        long j3;
        long j4;
        EnumC3887eP0 enumC3887eP0;
        boolean z2;
        boolean z3;
        boolean z4;
        String str7;
        EnumC3887eP0 enumC3887eP1;
        EnumC3887eP0 enumC3887eP2;
        C2020Tk2 c2020Tk2;
        String str8;
        String strP0;
        int iL;
        int iL2;
        List list;
        Iterator it;
        String strSubstring;
        String strSubstring2;
        long jCurrentTimeMillis = c6122mk0.u == 0 ? 0L : System.currentTimeMillis() - c6122mk0.u;
        boolean z5 = c6122mk0.U;
        int i3 = z5 ? 1000 : i;
        String str9 = c6122mk0.l0;
        if (!z5) {
            if (str9 == null || !str2.equals("FAILURE")) {
                str3 = str;
            }
            boolean z6 = c6122mk0.L;
            str4 = str3;
            i2 = i3;
            enumC3887eP0C = Rh3.c(i3, jCurrentTimeMillis, str3, z5, z6, c6122mk0.b.X);
            if (enumC3887eP0C != EnumC3887eP0.O) {
                try {
                    c7098qO1 = c6122mk0.n;
                    if (c7098qO1 != null) {
                        jG = c7098qO1.g();
                    } else {
                        jG = -1;
                    }
                    nu1 = Long.valueOf(jG);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                z = nu1 instanceof NU1;
                obj = nu1;
                if (z) {
                    obj = -1L;
                }
                long jLongValue = ((Number) obj).longValue();
                File file = AbstractC3806e6.a;
                String strJ = AbstractC3708dj.j(c6122mk0.l, "-key");
                String strP1 = AbstractC5868ln2.p0(200, AbstractC5993mG0.a(str4));
                String str10 = c6122mk0.Y;
                String strA = c6122mk0.j0.a(SystemClock.elapsedRealtime(), jLongValue);
                if (c6122mk0.n0) {
                    j = 30;
                } else {
                    j = 20;
                }
                int i4 = c6122mk0.m0;
                if (c6122mk0.O) {
                    str5 = " blocking=1";
                } else {
                    str5 = "";
                }
                yj1 = c6122mk0.w;
                synchronized (yj1) {
                    size = ((LinkedHashMap) yj1.P).size();
                }
                String strJ2 = size > 0 ? AbstractC6494o8.j(" owed=", size) : "";
                StringBuilder sb = new StringBuilder("LIVE ");
                sb.append(str2);
                sb.append(" action=");
                sb.append(enumC3887eP0C);
                sb.append(" code=");
                sb.append(i2);
                sb.append(" age_ms=");
                sb.append(jCurrentTimeMillis);
                AbstractC0707Gu0.p(sb, " auth=", strJ, " reason=", strP1);
                str6 = " ";
                AbstractC0707Gu0.p(sb, " sent=", str10, str6, strA);
                PU1.h(sb, " ping_s=", j, " client=");
                sb.append(i4);
                sb.append(str5);
                sb.append((Object) strJ2);
                AbstractC3806e6.c(sb.toString());
            } else {
                str6 = " ";
            }
            jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z7 = c6122mk0.L;
            boolean z8 = c6122mk0.M;
            int i5 = c6122mk0.Z;
            String str11 = c6122mk0.b0;
            j2 = jCurrentTimeMillis;
            if (c6122mk0.c0 == 0) {
                j3 = -1;
            } else {
                j3 = jElapsedRealtime - c6122mk0.c0;
            }
            H53.a0 = new C7622sL2(i2, str4, z7, z8, i5, str11, j3, jElapsedRealtime);
            if (c6122mk0.d0 > 0) {
                File file2 = AbstractC3806e6.a;
                int i6 = c6122mk0.d0;
                int i7 = c6122mk0.a0;
                int i8 = c6122mk0.Z;
                StringBuilder sb2 = new StringBuilder("LIVE video-fallback socket-end n=");
                sb2.append(i6);
                sb2.append(" action=");
                sb2.append(enumC3887eP0C);
                sb2.append(" code=");
                sb2.append(i2);
                sb2.append(" age_ms=");
                j4 = j2;
                sb2.append(j4);
                sb2.append(" turns=");
                sb2.append(i7);
                sb2.append(" frames=");
                sb2.append(i8);
                AbstractC3806e6.c(sb2.toString());
            } else {
                j4 = j2;
            }
            enumC3887eP0 = EnumC3887eP0.T;
            z2 = false;
            if (enumC3887eP0C == enumC3887eP0 || Rh3.i(str4) != 5) {
                z3 = false;
            } else {
                z3 = true;
            }
            boolean z9 = DO0.a;
            z4 = c6122mk0.O;
            boolean z10 = c6122mk0.L;
            if (z4 || z5 || Rh3.i(str4) != 4) {
                str7 = str4;
            } else {
                str7 = str4;
                String lowerCase = str7.toLowerCase(Locale.ROOT);
                List list2 = DO0.c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), false)) {
                            }
                        } else if (!z10) {
                            iL = AbstractC5868ln2.L(lowerCase, "unknown name \"", 0, false, 6);
                            if (iL >= 0) {
                                strSubstring2 = lowerCase.substring(iL + 14);
                                if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring2, '\"', strSubstring2)))) {
                                    iL2 = AbstractC5868ln2.L(lowerCase, " at '", 0, false, 6);
                                    if (iL2 >= 0) {
                                        strSubstring = lowerCase.substring(iL2 + 5);
                                        if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring, '\'', strSubstring)))) {
                                            if (i2 != 1000) {
                                                list = DO0.d;
                                                if ((list instanceof Collection) || !list.isEmpty()) {
                                                    it = list.iterator();
                                                    while (it.hasNext()) {
                                                        if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (i2 != 1000) {
                                        list = DO0.d;
                                        if (list instanceof Collection) {
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                }
                                            }
                                        } else {
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                iL2 = AbstractC5868ln2.L(lowerCase, " at '", 0, false, 6);
                                if (iL2 >= 0) {
                                    strSubstring = lowerCase.substring(iL2 + 5);
                                    if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring, '\'', strSubstring)))) {
                                        if (i2 != 1000) {
                                            list = DO0.d;
                                            if (list instanceof Collection) {
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                    }
                                                }
                                            } else {
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (i2 != 1000) {
                                    list = DO0.d;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z2 = true;
                        break;
                    }
                }
                if (!z10) {
                    iL = AbstractC5868ln2.L(lowerCase, "unknown name \"", 0, false, 6);
                    if (iL >= 0) {
                        strSubstring2 = lowerCase.substring(iL + 14);
                        if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring2, '\"', strSubstring2)))) {
                            iL2 = AbstractC5868ln2.L(lowerCase, " at '", 0, false, 6);
                            if (iL2 >= 0) {
                                strSubstring = lowerCase.substring(iL2 + 5);
                                if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring, '\'', strSubstring)))) {
                                    if (i2 != 1000) {
                                        list = DO0.d;
                                        if (list instanceof Collection) {
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                    z2 = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it = list.iterator();
                                            while (it.hasNext()) {
                                                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                    z2 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (i2 != 1000) {
                                list = DO0.d;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        iL2 = AbstractC5868ln2.L(lowerCase, " at '", 0, false, 6);
                        if (iL2 >= 0) {
                            strSubstring = lowerCase.substring(iL2 + 5);
                            if (!(!AbstractC8011tn2.o(AbstractC5868ln2.l0(strSubstring, '\'', strSubstring)))) {
                                if (i2 != 1000) {
                                    list = DO0.d;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i2 != 1000) {
                            list = DO0.d;
                            if (list instanceof Collection) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (z2) {
                boolean z11 = DO0.a;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                DO0.a = true;
                DO0.b.set(new CO0(jElapsedRealtime2, i2, str7));
                File file3 = AbstractC3806e6.a;
                String strP2 = AbstractC5868ln2.p0(120, AbstractC5993mG0.a(str7));
                boolean z12 = c6122mk0.L;
                String strName = c6122mk0.b.name();
                boolean z13 = c6122mk0.K;
                boolean z14 = c6122mk0.M;
                C4423gP0 c4423gP0 = AbstractC4691hP0.a;
                boolean zE = AbstractC4691hP0.e(c6122mk0.b);
                String str12 = c6122mk0.d;
                str8 = c6122mk0.h;
                String strP3 = AbstractC5868ln2.p0(24, str12);
                if (str8 == null) {
                    strP0 = "-";
                } else {
                    if (!(!AbstractC8011tn2.o(str8))) {
                        str8 = null;
                    }
                    if (str8 != null) {
                        strP0 = AbstractC5868ln2.p0(12, str8);
                    } else {
                        strP0 = "-";
                    }
                }
                StringBuilder sbK = AbstractC1329Mu.k(z13 ? 1 : 0, z14 ? 1 : 0, "turn_end=", " coverage=", " model_named=");
                AbstractC0094Ax.s(zE ? 1 : 0, " voice=", strP3, " lang=", sbK);
                sbK.append(strP0);
                String string = sbK.toString();
                StringBuilder sbK2 = AbstractC0094Ax.k("LIVE blocking refused code=", i2, " reason=", strP2, " after_setup=");
                sbK2.append(z12);
                sbK2.append(" profile=");
                sbK2.append(strName);
                sbK2.append(str6);
                AbstractC0094Ax.y(sbK2, string);
            }
            if ((!c6122mk0.K || c6122mk0.M || c6122mk0.N) && !c6122mk0.L && z5 == 0 && !z3 && z2 == 0) {
                enumC3887eP1 = enumC3887eP0;
                enumC3887eP2 = enumC3887eP0C;
                if (enumC3887eP2 != enumC3887eP1 || i2 == 1007 || i2 == 1011) {
                    if (c6122mk0.N) {
                        t0 = true;
                        File file4 = AbstractC3806e6.a;
                        AbstractC0094Ax.u("LIVE transcript hints refused on handshake (close ", i2, ") — his words are left to the server's own language detection");
                    } else if (c6122mk0.M) {
                        s0 = true;
                        File file5 = AbstractC3806e6.a;
                        AbstractC0094Ax.u("LIVE turn coverage refused on handshake (close ", i2, ") — screen frames outside speech are left to the server's default");
                    } else {
                        r0 = true;
                        File file6 = AbstractC3806e6.a;
                        AbstractC0094Ax.u("LIVE turn-end tuning refused on handshake (close ", i2, ") — falling back to the server's own VAD defaults");
                    }
                }
            } else {
                enumC3887eP1 = enumC3887eP0;
                enumC3887eP2 = enumC3887eP0C;
            }
            if (!c6122mk0.L && z5 == 0 && enumC3887eP2 == enumC3887eP1 && !z3 && !z2) {
                C4423gP0 c4423gP1 = AbstractC4691hP0.a;
                if (AbstractC4691hP0.e(c6122mk0.b)) {
                    AbstractC4691hP0.b.add(c6122mk0.b);
                    File file7 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE remote model refused on handshake (close ", i2, ") — using the built-in one");
                }
            }
            c2020Tk2 = c6122mk0.t;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            c6122mk0.t = null;
            c6122mk0.n = null;
            ((C0808Ht1) c6122mk0.g.P).a.p(i2, j4, str7, z6);
        }
        str9 = "client closing";
        str3 = str9;
        boolean z15 = c6122mk0.L;
        str4 = str3;
        i2 = i3;
        enumC3887eP0C = Rh3.c(i3, jCurrentTimeMillis, str3, z5, z15, c6122mk0.b.X);
        if (enumC3887eP0C != EnumC3887eP0.O) {
            c7098qO1 = c6122mk0.n;
            if (c7098qO1 != null) {
                jG = c7098qO1.g();
            } else {
                jG = -1;
            }
            nu1 = Long.valueOf(jG);
            z = nu1 instanceof NU1;
            obj = nu1;
            if (z) {
                obj = -1L;
            }
            long jLongValue2 = ((Number) obj).longValue();
            File file8 = AbstractC3806e6.a;
            String strJ3 = AbstractC3708dj.j(c6122mk0.l, "-key");
            String strP4 = AbstractC5868ln2.p0(200, AbstractC5993mG0.a(str4));
            String str13 = c6122mk0.Y;
            String strA2 = c6122mk0.j0.a(SystemClock.elapsedRealtime(), jLongValue2);
            if (c6122mk0.n0) {
                j = 30;
            } else {
                j = 20;
            }
            int i9 = c6122mk0.m0;
            if (c6122mk0.O) {
                str5 = " blocking=1";
            } else {
                str5 = "";
            }
            yj1 = c6122mk0.w;
            synchronized (yj1) {
                size = ((LinkedHashMap) yj1.P).size();
                if (size > 0) {
                }
                StringBuilder sb3 = new StringBuilder("LIVE ");
                sb3.append(str2);
                sb3.append(" action=");
                sb3.append(enumC3887eP0C);
                sb3.append(" code=");
                sb3.append(i2);
                sb3.append(" age_ms=");
                sb3.append(jCurrentTimeMillis);
                AbstractC0707Gu0.p(sb3, " auth=", strJ3, " reason=", strP4);
                str6 = " ";
                AbstractC0707Gu0.p(sb3, " sent=", str13, str6, strA2);
                PU1.h(sb3, " ping_s=", j, " client=");
                sb3.append(i9);
                sb3.append(str5);
                sb3.append((Object) strJ2);
                AbstractC3806e6.c(sb3.toString());
            }
        } else {
            str6 = " ";
        }
        jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z16 = c6122mk0.L;
        boolean z17 = c6122mk0.M;
        int i10 = c6122mk0.Z;
        String str14 = c6122mk0.b0;
        j2 = jCurrentTimeMillis;
        if (c6122mk0.c0 == 0) {
            j3 = -1;
        } else {
            j3 = jElapsedRealtime - c6122mk0.c0;
        }
        H53.a0 = new C7622sL2(i2, str4, z16, z17, i10, str14, j3, jElapsedRealtime);
        if (c6122mk0.d0 > 0) {
            File file9 = AbstractC3806e6.a;
            int i11 = c6122mk0.d0;
            int i12 = c6122mk0.a0;
            int i13 = c6122mk0.Z;
            StringBuilder sb4 = new StringBuilder("LIVE video-fallback socket-end n=");
            sb4.append(i11);
            sb4.append(" action=");
            sb4.append(enumC3887eP0C);
            sb4.append(" code=");
            sb4.append(i2);
            sb4.append(" age_ms=");
            j4 = j2;
            sb4.append(j4);
            sb4.append(" turns=");
            sb4.append(i12);
            sb4.append(" frames=");
            sb4.append(i13);
            AbstractC3806e6.c(sb4.toString());
        } else {
            j4 = j2;
        }
        enumC3887eP0 = EnumC3887eP0.T;
        z2 = false;
        if (enumC3887eP0C == enumC3887eP0) {
            z3 = false;
        } else {
            z3 = false;
        }
        boolean z18 = DO0.a;
        z4 = c6122mk0.O;
        boolean z19 = c6122mk0.L;
        if (z4) {
            str7 = str4;
        } else {
            str7 = str4;
        }
        if (z2) {
            boolean z110 = DO0.a;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            DO0.a = true;
            DO0.b.set(new CO0(jElapsedRealtime3, i2, str7));
            File file10 = AbstractC3806e6.a;
            String strP5 = AbstractC5868ln2.p0(120, AbstractC5993mG0.a(str7));
            boolean z111 = c6122mk0.L;
            String strName2 = c6122mk0.b.name();
            boolean z112 = c6122mk0.K;
            boolean z113 = c6122mk0.M;
            C4423gP0 c4423gP2 = AbstractC4691hP0.a;
            boolean zE2 = AbstractC4691hP0.e(c6122mk0.b);
            String str15 = c6122mk0.d;
            str8 = c6122mk0.h;
            String strP6 = AbstractC5868ln2.p0(24, str15);
            if (str8 == null) {
                strP0 = "-";
            } else {
                if (!(!AbstractC8011tn2.o(str8))) {
                    str8 = null;
                }
                if (str8 != null) {
                    strP0 = AbstractC5868ln2.p0(12, str8);
                } else {
                    strP0 = "-";
                }
            }
            StringBuilder sbK3 = AbstractC1329Mu.k(z112 ? 1 : 0, z113 ? 1 : 0, "turn_end=", " coverage=", " model_named=");
            AbstractC0094Ax.s(zE2 ? 1 : 0, " voice=", strP6, " lang=", sbK3);
            sbK3.append(strP0);
            String string2 = sbK3.toString();
            StringBuilder sbK4 = AbstractC0094Ax.k("LIVE blocking refused code=", i2, " reason=", strP5, " after_setup=");
            sbK4.append(z111);
            sbK4.append(" profile=");
            sbK4.append(strName2);
            sbK4.append(str6);
            AbstractC0094Ax.y(sbK4, string2);
        }
        if (c6122mk0.K) {
            enumC3887eP1 = enumC3887eP0;
            enumC3887eP2 = enumC3887eP0C;
            if (enumC3887eP2 != enumC3887eP1) {
                if (c6122mk0.N) {
                    t0 = true;
                    File file11 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE transcript hints refused on handshake (close ", i2, ") — his words are left to the server's own language detection");
                } else if (c6122mk0.M) {
                    s0 = true;
                    File file12 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE turn coverage refused on handshake (close ", i2, ") — screen frames outside speech are left to the server's default");
                } else {
                    r0 = true;
                    File file13 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE turn-end tuning refused on handshake (close ", i2, ") — falling back to the server's own VAD defaults");
                }
            } else if (c6122mk0.N) {
                t0 = true;
                File file14 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE transcript hints refused on handshake (close ", i2, ") — his words are left to the server's own language detection");
            } else if (c6122mk0.M) {
                s0 = true;
                File file15 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE turn coverage refused on handshake (close ", i2, ") — screen frames outside speech are left to the server's default");
            } else {
                r0 = true;
                File file16 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE turn-end tuning refused on handshake (close ", i2, ") — falling back to the server's own VAD defaults");
            }
        } else {
            enumC3887eP1 = enumC3887eP0;
            enumC3887eP2 = enumC3887eP0C;
            if (enumC3887eP2 != enumC3887eP1) {
                if (c6122mk0.N) {
                    t0 = true;
                    File file17 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE transcript hints refused on handshake (close ", i2, ") — his words are left to the server's own language detection");
                } else if (c6122mk0.M) {
                    s0 = true;
                    File file18 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE turn coverage refused on handshake (close ", i2, ") — screen frames outside speech are left to the server's default");
                } else {
                    r0 = true;
                    File file19 = AbstractC3806e6.a;
                    AbstractC0094Ax.u("LIVE turn-end tuning refused on handshake (close ", i2, ") — falling back to the server's own VAD defaults");
                }
            } else if (c6122mk0.N) {
                t0 = true;
                File file110 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE transcript hints refused on handshake (close ", i2, ") — his words are left to the server's own language detection");
            } else if (c6122mk0.M) {
                s0 = true;
                File file111 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE turn coverage refused on handshake (close ", i2, ") — screen frames outside speech are left to the server's default");
            } else {
                r0 = true;
                File file112 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE turn-end tuning refused on handshake (close ", i2, ") — falling back to the server's own VAD defaults");
            }
        }
        if (!c6122mk0.L) {
            C4423gP0 c4423gP3 = AbstractC4691hP0.a;
            if (AbstractC4691hP0.e(c6122mk0.b)) {
                AbstractC4691hP0.b.add(c6122mk0.b);
                File file20 = AbstractC3806e6.a;
                AbstractC0094Ax.u("LIVE remote model refused on handshake (close ", i2, ") — using the built-in one");
            }
        }
        c2020Tk2 = c6122mk0.t;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        c6122mk0.t = null;
        c6122mk0.n = null;
        ((C0808Ht1) c6122mk0.g.P).a.p(i2, j4, str7, z15);
    }

    public static final void c(C6122mk0 c6122mk0) {
        long jD;
        UO0 uo0 = c6122mk0.j0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (uo0) {
            jD = uo0.d(jElapsedRealtime);
        }
        if (jD >= 0) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("LIVE dead-shadow wrong kind=st15 frame_after_ms=" + jD + " client=" + c6122mk0.m0);
        }
    }

    public static long f() {
        return SystemClock.elapsedRealtime();
    }

    public static void h(HS2 hs2) {
        String strD;
        long jG = ((C7098qO1) hs2).g();
        DI2 di2 = DI2.g;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (di2) {
            try {
                if (jG > di2.e) {
                    di2.e = jG;
                }
                if (di2.d) {
                    if (jG > di2.b) {
                        di2.f = 0L;
                        return;
                    }
                    long j = di2.f;
                    if (j == 0) {
                        di2.f = jElapsedRealtime;
                        return;
                    } else {
                        if (jElapsedRealtime - j < di2.c) {
                            return;
                        }
                        di2.d = false;
                        di2.f = 0L;
                        di2.e = 0L;
                    }
                } else {
                    if (jG < di2.a) {
                        return;
                    }
                    di2.d = true;
                    di2.f = 0L;
                }
                String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jG / 42667.0d)}, 1));
                File file = AbstractC3806e6.a;
                if (di2.d) {
                    strD = "NET uplink SATURATED queued=" + jG + " backlog_s=" + str;
                } else {
                    strD = AbstractC6079mb1.d(jG, "NET uplink clear queued=");
                }
                AbstractC3806e6.c(strD);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        String strS;
        C7416rb c7416rb = this.C;
        try {
            strS = c7416rb.s();
        } catch (RuntimeException e) {
            int i = this.D;
            this.D = i + 1;
            if (i < 3) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("REASON fault ".concat(e.getClass().getSimpleName()));
            }
            ((StringBuilder) c7416rb.Q).setLength(0);
            c7416rb.P = false;
            strS = "";
        }
        if (strS.length() > 0) {
            ((C0808Ht1) this.g.P).a.j(strS);
        }
        C5911ly1 c5911ly1 = (C5911ly1) c7416rb.R;
        c7416rb.R = null;
        if (c5911ly1 != null) {
            EnumC7365rO1 enumC7365rO1 = (EnumC7365rO1) c5911ly1.O;
            int iIntValue = ((Number) c5911ly1.P).intValue();
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("REASON hidden marker=" + enumC7365rO1.O + " chars=" + iIntValue);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0399  */
    /* JADX WARN: Code duplicated, block: B:187:0x03f1  */
    public final void e(String str) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int size;
        int size2;
        String str2;
        JSONArray jSONArrayOptJSONArray3;
        String str3;
        JSONArray jSONArray;
        int i;
        String strT;
        String strOptString;
        String strOptString2;
        String str4 = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("setupComplete")) {
                    this.L = true;
                    this.j0.g(f());
                    if (this.i0 > 0) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("SCREEN frames held until setup-complete n=" + this.i0);
                        this.i0 = 0;
                    }
                    AbstractC5733lI0.c("t2.5", "setup-complete");
                    String strB = C3022b92.l.b(f());
                    if (strB != null) {
                        AbstractC3806e6.c(strB);
                    }
                    this.g.r();
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sessionResumptionUpdate");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("newHandle");
                    if (jSONObjectOptJSONObject.optBoolean("resumable") && strOptString3.length() > 0) {
                        this.g.s(strOptString3);
                    }
                }
                if (jSONObject.has("goAway")) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("goAway");
                    Objects.toString(jSONObjectOptJSONObject2);
                    long jG = AbstractC7951ta3.g(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("timeLeft") : null);
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("LIVE goaway time_left_ms=" + jG + " age_ms=" + (System.currentTimeMillis() - this.u) + " profile=" + this.b.name() + " after_own_rotate=" + this.J);
                    this.I = true;
                    ((C0808Ht1) this.g.P).a.h(jG);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("serverContent");
                try {
                    if (jSONObjectOptJSONObject3 != null) {
                        if (this.p) {
                            this.p = false;
                            this.s = 0L;
                            this.z = 0L;
                            AbstractC5733lI0.b();
                        }
                        if (jSONObjectOptJSONObject3.optBoolean("interrupted")) {
                            C7416rb c7416rb = this.C;
                            ((StringBuilder) c7416rb.Q).setLength(0);
                            c7416rb.P = false;
                            this.g.q();
                        }
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("outputTranscription");
                        String str5 = "text";
                        if (jSONObjectOptJSONObject4 != null && (strOptString2 = jSONObjectOptJSONObject4.optString("text")) != null) {
                            String strT2 = strOptString2.length() > 0 ? strOptString2 : null;
                            if (strT2 != null) {
                                this.B = System.currentTimeMillis();
                                C7416rb c7416rb2 = this.C;
                                try {
                                    strT2 = c7416rb2.t(strT2);
                                } catch (RuntimeException e) {
                                    int i2 = this.D;
                                    this.D = i2 + 1;
                                    if (i2 < 3) {
                                        File file3 = AbstractC3806e6.a;
                                        AbstractC3806e6.c("REASON fault ".concat(e.getClass().getSimpleName()));
                                    }
                                    ((StringBuilder) c7416rb2.Q).setLength(0);
                                    c7416rb2.P = false;
                                }
                                if (strT2.length() > 0) {
                                    ((C0808Ht1) this.g.P).a.j(strT2);
                                }
                            }
                        }
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("inputTranscription");
                        if (jSONObjectOptJSONObject5 != null && (strOptString = jSONObjectOptJSONObject5.optString("text")) != null) {
                            if (strOptString.length() <= 0) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                if (this.s == 0) {
                                    this.s = System.currentTimeMillis();
                                }
                                if (this.z == 0) {
                                    this.z = System.currentTimeMillis();
                                }
                                this.A = System.currentTimeMillis();
                                this.g.y(strOptString);
                            }
                        }
                        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject("modelTurn");
                        if (jSONObjectOptJSONObject6 != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject6.optJSONArray("parts")) != null) {
                            int i3 = 0;
                            for (int length = jSONArrayOptJSONArray3.length(); i3 < length; length = i) {
                                JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray3.optJSONObject(i3);
                                if (jSONObjectOptJSONObject7 == null) {
                                    jSONArray = jSONArrayOptJSONArray3;
                                    i = length;
                                } else {
                                    if (jSONObjectOptJSONObject7.optBoolean("thought")) {
                                        str3 = null;
                                    } else {
                                        String strOptString4 = jSONObjectOptJSONObject7.optString(str5);
                                        if (strOptString4.length() <= 0) {
                                            strOptString4 = null;
                                        }
                                        str3 = strOptString4;
                                    }
                                    if (str3 != null) {
                                        jSONArray = jSONArrayOptJSONArray3;
                                        i = length;
                                        this.B = System.currentTimeMillis();
                                        C7416rb c7416rb3 = this.C;
                                        try {
                                            strT = c7416rb3.t(str3);
                                        } catch (RuntimeException e2) {
                                            int i4 = this.D;
                                            String str6 = str3;
                                            this.D = i4 + 1;
                                            if (i4 < 3) {
                                                File file4 = AbstractC3806e6.a;
                                                AbstractC3806e6.c("REASON fault ".concat(e2.getClass().getSimpleName()));
                                            }
                                            ((StringBuilder) c7416rb3.Q).setLength(0);
                                            c7416rb3.P = false;
                                            strT = str6;
                                        }
                                        if (strT.length() > 0) {
                                            ((C0808Ht1) this.g.P).a.j(strT);
                                        }
                                    } else {
                                        jSONArray = jSONArrayOptJSONArray3;
                                        i = length;
                                    }
                                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject("inlineData");
                                    if (jSONObjectOptJSONObject8 != null) {
                                        String strOptString5 = jSONObjectOptJSONObject8.optString("data");
                                        if (strOptString5.length() > 0) {
                                            this.r = System.currentTimeMillis();
                                            this.B = this.r;
                                            byte[] bArrDecode = Base64.decode(strOptString5, 0);
                                            this.j0.c(bArrDecode.length, f());
                                            this.g.o(bArrDecode);
                                        }
                                    }
                                    i3++;
                                    str5 = str5;
                                    jSONArrayOptJSONArray3 = jSONArray;
                                }
                                i3++;
                                str5 = str5;
                                jSONArrayOptJSONArray3 = jSONArray;
                            }
                        }
                        if (jSONObjectOptJSONObject3.optBoolean("generationComplete")) {
                            this.Q = f();
                            this.P.c();
                        }
                        String strOptString6 = jSONObjectOptJSONObject3.optString("interactionStatus");
                        if (strOptString6.length() <= 0) {
                            strOptString6 = null;
                        }
                        if (strOptString6 != null) {
                            this.R = AbstractC5868ln2.p0(24, strOptString6);
                        }
                        if (jSONObjectOptJSONObject3.has("waitingForInput")) {
                            this.S = Boolean.valueOf(jSONObjectOptJSONObject3.optBoolean("waitingForInput"));
                        }
                        if ((strOptString6 != null || jSONObjectOptJSONObject3.has("waitingForInput")) && !jSONObjectOptJSONObject3.optBoolean("turnComplete") && !this.T) {
                            this.T = true;
                            File file5 = AbstractC3806e6.a;
                            String str7 = this.R;
                            Object obj = "-";
                            if (str7 == null) {
                                str7 = "-";
                            }
                            Boolean bool = this.S;
                            if (bool != null) {
                                obj = bool;
                            }
                            YJ1 yj1 = this.w;
                            synchronized (yj1) {
                                size = ((LinkedHashMap) yj1.P).size();
                            }
                            AbstractC3806e6.c("LIVE turn-status is=" + str7 + " wfi=" + obj + " owed=" + size + " profile=" + this.b.name());
                        }
                        if (jSONObjectOptJSONObject3.optBoolean("turnComplete")) {
                            this.s = 0L;
                            this.z = 0L;
                            this.y = false;
                            this.P.H();
                            long j = this.Q;
                            AtomicInteger atomicInteger = AbstractC5733lI0.a;
                            YJ1 yj2 = this.w;
                            synchronized (yj2) {
                                try {
                                    size2 = ((LinkedHashMap) yj2.P).size();
                                } catch (Throwable th) {
                                    th = th;
                                    while (true) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            String str8 = "";
                            String str9 = j > 0 ? " gc_ms=" + AbstractC9316yf3.c(f() - j, 0L) : "";
                            String str10 = this.R;
                            if (str10 != null) {
                                str2 = " is=" + str10;
                                if (str2 == null) {
                                    str2 = "";
                                }
                            } else {
                                str2 = "";
                            }
                            Boolean bool2 = this.S;
                            if (bool2 != null) {
                                String str11 = " wfi=" + bool2.booleanValue();
                                if (str11 != null) {
                                    str8 = str11;
                                }
                            }
                            AbstractC5733lI0.c("t8", "turn-complete owed=" + size2 + str9 + str2 + str8);
                            this.Q = 0L;
                            this.R = null;
                            this.S = null;
                            this.T = false;
                            d();
                            this.g.x();
                        }
                    }
                    JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("toolCall");
                    if (jSONObjectOptJSONObject9 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject9.optJSONArray("functionCalls")) != null) {
                        d();
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i5 = 0; i5 < length2; i5++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i5);
                            AtomicInteger atomicInteger2 = AbstractC5733lI0.a;
                            AbstractC5733lI0.c("t6", "tool-call-received name=" + jSONObject2.optString("name"));
                            this.v.incrementAndGet();
                            this.w.o(jSONObject2.optString("id"), jSONObject2.optString("name"));
                            this.P.g(f(), jSONObject2.optString("id"), jSONObject2.optString("name"));
                            this.x = System.currentTimeMillis();
                            this.B = this.x;
                            C1563Pa1 c1563Pa1 = this.g;
                            String strOptString7 = jSONObject2.optString("name");
                            JSONObject jSONObjectOptJSONObject10 = jSONObject2.optJSONObject("args");
                            if (jSONObjectOptJSONObject10 == null) {
                                jSONObjectOptJSONObject10 = new JSONObject();
                            }
                            c1563Pa1.u(strOptString7, jSONObject2.optString("id"), jSONObjectOptJSONObject10);
                        }
                    }
                    JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("toolCallCancellation");
                    if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject11.optJSONArray("ids")) == null) {
                        return;
                    }
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                    Iterator it = zb0O.iterator();
                    while (((YB0) it).hasNext()) {
                        arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it).a()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    C3570dC2 c3570dC2F = this.w.f(arrayList2);
                    this.P.a(arrayList2);
                    if (c3570dC2F.a.size() > 0) {
                        this.v.updateAndGet(new C4784hk0(c3570dC2F, 0));
                    }
                    File file6 = AbstractC3806e6.a;
                    AbstractC3806e6.c("LIVE tool-cancel n=" + arrayList2.size() + " owed=" + c3570dC2F.a.size() + " answered=" + c3570dC2F.a() + " names=" + AbstractC5868ln2.p0(80, AbstractC6552oM.Q(c3570dC2F.b(), ",", null, null, null, 62)));
                    if (!c3570dC2F.c.isEmpty()) {
                        this.g.w(c3570dC2F.c);
                    }
                } catch (Exception e3) {
                    e = e3;
                    File file7 = AbstractC3806e6.a;
                    String simpleName = e.getClass().getSimpleName();
                    String message = e.getMessage();
                    AbstractC0094Ax.y(AbstractC0094Ax.n("LIVE callback threw ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(160, message) : str4, " frame="), AbstractC8011tn2.s(AbstractC5868ln2.p0(80, str), '\n', ' '));
                }
            } catch (JSONException unused) {
            }
        } catch (Exception e4) {
            e = e4;
            str4 = null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void g(int i, String str) {
        this.Y = AbstractC6494o8.k(str, i, ":");
        switch (str.hashCode()) {
            case -379025353:
                if (!str.equals("silent-context")) {
                    return;
                }
                break;
            case -219866641:
                if (!str.equals("client-text")) {
                    return;
                }
                break;
            case 3556653:
                if (!str.equals("text")) {
                    return;
                }
                break;
            case 55146710:
                if (!str.equals("tool-response")) {
                    return;
                }
                break;
            default:
                return;
        }
        this.b0 = str;
        this.c0 = SystemClock.elapsedRealtime();
        if (str.equals("client-text")) {
            this.a0++;
        }
    }

    public final void i(C7098qO1 c7098qO1, byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("video", AbstractC0094Ax.q("data", strEncodeToString, "mimeType", "image/jpeg"));
        jSONObject.put("realtimeInput", jSONObject2);
        String string = jSONObject.toString();
        g(string.length(), "video");
        if (!c7098qO1.j(string)) {
            this.e0++;
            return;
        }
        this.j0.f(string.length());
        h(c7098qO1);
        this.Z++;
    }

    public final void j(long j) {
        PZ1 pz1;
        long jC;
        if (j - this.g0 < 30000) {
            return;
        }
        this.g0 = j;
        QZ1 qz1 = this.f0;
        synchronized (qz1) {
            int i = qz1.f;
            if (i == 0 && qz1.g == 0 && qz1.h == 0) {
                pz1 = null;
            } else {
                PZ1 pz2 = new PZ1(i, qz1.g, qz1.h, i > 0 ? qz1.i / ((long) i) : 0L, qz1.j);
                qz1.f = 0;
                qz1.g = 0;
                qz1.h = 0;
                qz1.i = 0L;
                qz1.j = 0L;
                pz1 = pz2;
            }
        }
        if (pz1 == null) {
            return;
        }
        File file = AbstractC3806e6.a;
        int i2 = pz1.a;
        int i3 = pz1.b;
        int i4 = pz1.c;
        long j2 = pz1.d / ((long) 1024);
        long j3 = pz1.e;
        QZ1 qz2 = this.f0;
        synchronized (qz2) {
            jC = qz2.c != null ? AbstractC9316yf3.c(j - qz2.d, 0L) : 0L;
        }
        StringBuilder sbK = AbstractC1329Mu.k(i2, i3, "SCREEN feed sent=", " replaced=", " queue_waits=");
        sbK.append(i4);
        sbK.append(" kb_avg=");
        sbK.append(j2);
        PU1.h(sbK, " age_ms_max=", j3, " behind_ms=");
        sbK.append(jC);
        AbstractC3806e6.c(sbK.toString());
    }

    public final void k(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("role", "user");
        jSONObjectJ.put("parts", new JSONArray().put(new JSONObject().put("text", str)));
        jSONObject2.put("turns", jSONArray.put(jSONObjectJ));
        jSONObject2.put("turnComplete", true);
        jSONObject.put("clientContent", jSONObject2);
        C1961Sw c1961Sw = this.P;
        synchronized (c1961Sw) {
            c1961Sw.d++;
        }
        l(jSONObject.toString(), "client-text");
    }

    public final void l(String str, String str2) {
        C7098qO1 c7098qO1 = this.n;
        if (c7098qO1 == null) {
            return;
        }
        if (!this.V) {
            synchronized (this.W) {
                if (!this.V) {
                    this.W.add(str);
                    return;
                }
            }
        }
        g(str.length(), str2);
        if (c7098qO1.j(str)) {
            this.j0.f(AbstractC2889af3.c(str));
        }
    }

    public final void m(byte[] bArr, boolean z) {
        if (!this.L) {
            if (this.V) {
                this.i0++;
                return;
            }
            return;
        }
        C7098qO1 c7098qO1 = this.n;
        if (c7098qO1 == null) {
            return;
        }
        if (z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.h0 = true;
            byte[] bArrA = this.f0.a(bArr, jElapsedRealtime, c7098qO1.g());
            if (bArrA != null) {
                i(c7098qO1, bArrA);
            }
            j(jElapsedRealtime);
            return;
        }
        if (z || !DI2.g.d) {
            i(c7098qO1, bArr);
            return;
        }
        this.e0++;
        if (this.e0 % 10 == 1) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("NET dropped ", this.e0, " screen frames — uplink saturated");
        }
    }
}
