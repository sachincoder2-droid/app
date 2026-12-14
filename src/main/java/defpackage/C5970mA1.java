package defpackage;

import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5970mA1 {
    public final C2231Vl1 a;
    public final InterfaceC0139Bi0 b;

    public C5970mA1(C2231Vl1 c2231Vl1) {
        C2683Zu1 c2683Zu1 = C2683Zu1.s0;
        this.a = c2231Vl1;
        this.b = c2683Zu1;
    }

    public static EnumC0323Dc0 b(C4820ht0 c4820ht0) {
        Object nu1;
        int i = c4820ht0.a;
        if (i != 401) {
            if (i == 413) {
                return EnumC0323Dc0.V;
            }
            if (i == 507) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(c4820ht0.a()).optJSONObject("detail");
                    nu1 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("code") : null;
                    if (nu1 == null) {
                        nu1 = "";
                    }
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return ((String) (nu1 instanceof NU1 ? "" : nu1)).equals("account_full") ? EnumC0323Dc0.W : EnumC0323Dc0.X;
            }
            if (i != 403) {
                return i != 404 ? EnumC0323Dc0.Y : EnumC0323Dc0.T;
            }
        }
        return EnumC0323Dc0.R;
    }

    public final void a(String str) {
        Object nu1;
        try {
            int i = U73.b(this.a, "DELETE", "/files/".concat(str), null, null, null, 28).a;
            boolean z = false;
            if (200 <= i && i < 300) {
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    public final boolean c(String str) {
        Object nu1;
        boolean z;
        try {
            C4820ht0 c4820ht0 = (C4820ht0) d(new C5702lA1(this, str, 0));
            if (c4820ht0.a != 200) {
                z = false;
            } else {
                JSONObject jSONObjectB = c4820ht0.b();
                if (AbstractC2894ag3.b(jSONObjectB != null ? jSONObjectB.optString("status") : null, "fetched")) {
                    z = true;
                } else {
                    z = false;
                }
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

    public final Object d(InterfaceC0035Ai0 interfaceC0035Ai0) throws IOException {
        IOException e = null;
        for (int i = 0; i < 4; i++) {
            try {
                return interfaceC0035Ai0.a();
            } catch (C2927ao1 e2) {
                throw e2;
            } catch (IOException e3) {
                e = e3;
                if (i < 3) {
                    this.b.k(Long.valueOf(Math.min(20000L, 1000 << (i + 1))));
                }
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("retry");
    }

    public final C8666wE2 e(C5166jA1 c5166jA1, String str, C6107mh c6107mh, C1144Kz1 c1144Kz1, U7 u7) throws Exception {
        long jOptLong;
        boolean z;
        C4658hH c4658hH = new C4658hH(c5166jA1);
        while (!((Boolean) c1144Kz1.a()).booleanValue()) {
            try {
                C5911ly1 c5911ly1B = c6107mh.b();
                if (c5911ly1B == null) {
                    AbstractC3944ec3.f(c4658hH, null);
                    return null;
                }
                long jLongValue = ((Number) c5911ly1B.O).longValue();
                byte[] bArrC = c4658hH.c(((Number) c5911ly1B.P).intValue(), jLongValue);
                if (bArrC == null) {
                    C8666wE2 c8666wE2 = new C8666wE2(EnumC0323Dc0.c0, str, null, 4);
                    AbstractC3944ec3.f(c4658hH, null);
                    return c8666wE2;
                }
                try {
                    C4820ht0 c4820ht0 = (C4820ht0) d(new C7620sL0(this, str, jLongValue, bArrC, 2));
                    int i = c4820ht0.a;
                    EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.Y;
                    if (i == 200) {
                        JSONObject jSONObjectB = c4820ht0.b();
                        jOptLong = jSONObjectB != null ? jSONObjectB.optLong("received", jLongValue + ((long) bArrC.length)) : ((long) bArrC.length) + jLongValue;
                    } else {
                        if (i == 404) {
                            C8666wE2 c8666wE3 = new C8666wE2(EnumC0323Dc0.a0, str, null, 4);
                            AbstractC3944ec3.f(c4658hH, null);
                            return c8666wE3;
                        }
                        if (i == 409) {
                            Long lD = C6536oI.D(c4820ht0.a());
                            if (lD == null) {
                                C8666wE2 c8666wE4 = new C8666wE2(enumC0323Dc0, str, "409");
                                AbstractC3944ec3.f(c4658hH, null);
                                return c8666wE4;
                            }
                            jOptLong = lD.longValue();
                        } else {
                            if (i != 413) {
                                C8666wE2 c8666wE5 = new C8666wE2(enumC0323Dc0, str, "chunk " + i);
                                AbstractC3944ec3.f(c4658hH, null);
                                return c8666wE5;
                            }
                            int length = bArrC.length;
                            if (length <= 65536) {
                                z = false;
                            } else {
                                c6107mh.c = Math.max(65536, Math.min(c6107mh.c, length) / 2);
                                z = true;
                            }
                            if (!z) {
                                C8666wE2 c8666wE6 = new C8666wE2(enumC0323Dc0, str, "413");
                                AbstractC3944ec3.f(c4658hH, null);
                                return c8666wE6;
                            }
                            jOptLong = c6107mh.b;
                        }
                    }
                    if (!c6107mh.a(jOptLong)) {
                        C8666wE2 c8666wE7 = new C8666wE2(enumC0323Dc0, str, "received=" + jOptLong);
                        AbstractC3944ec3.f(c4658hH, null);
                        return c8666wE7;
                    }
                    u7.j(Long.valueOf(c6107mh.b), Long.valueOf(c5166jA1.a));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC3944ec3.f(c4658hH, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        C8666wE2 c8666wE8 = new C8666wE2(EnumC0323Dc0.g0, str, null, 4);
        AbstractC3944ec3.f(c4658hH, null);
        return c8666wE8;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0197  */
    /* JADX WARN: Code duplicated, block: B:102:0x0198  */
    /* JADX WARN: Code duplicated, block: B:106:0x019d  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:111:0x01af  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb A[Catch: all -> 0x04b9, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x04b9, blocks: (B:118:0x01c0, B:129:0x01eb), top: B:334:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0228 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0230 A[Catch: IOException -> 0x024b, ao1 -> 0x024f, TRY_ENTER, TryCatch #1 {ao1 -> 0x024f, blocks: (B:146:0x0230, B:151:0x0252, B:163:0x0277), top: B:309:0x022a }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0252 A[Catch: IOException -> 0x024b, ao1 -> 0x024f, TRY_LEAVE, TryCatch #1 {ao1 -> 0x024f, blocks: (B:146:0x0230, B:151:0x0252, B:163:0x0277), top: B:309:0x022a }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0264  */
    /* JADX WARN: Code duplicated, block: B:160:0x026f A[Catch: ao1 -> 0x02bc, IOException -> 0x02c0, TRY_LEAVE, TryCatch #16 {IOException -> 0x02c0, blocks: (B:135:0x020b, B:139:0x0213, B:158:0x0265, B:160:0x026f, B:165:0x0283, B:169:0x0290, B:172:0x02ae, B:177:0x02c2, B:179:0x02cf, B:181:0x02d8, B:186:0x02e2, B:188:0x02f6, B:195:0x032c), top: B:336:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0283 A[Catch: ao1 -> 0x02bc, IOException -> 0x02c0, TRY_ENTER, TryCatch #16 {IOException -> 0x02c0, blocks: (B:135:0x020b, B:139:0x0213, B:158:0x0265, B:160:0x026f, B:165:0x0283, B:169:0x0290, B:172:0x02ae, B:177:0x02c2, B:179:0x02cf, B:181:0x02d8, B:186:0x02e2, B:188:0x02f6, B:195:0x032c), top: B:336:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x028e  */
    /* JADX WARN: Code duplicated, block: B:168:0x028f  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ae A[Catch: ao1 -> 0x02bc, IOException -> 0x02c0, LOOP:1: B:137:0x0210->B:172:0x02ae, LOOP_END, TryCatch #16 {IOException -> 0x02c0, blocks: (B:135:0x020b, B:139:0x0213, B:158:0x0265, B:160:0x026f, B:165:0x0283, B:169:0x0290, B:172:0x02ae, B:177:0x02c2, B:179:0x02cf, B:181:0x02d8, B:186:0x02e2, B:188:0x02f6, B:195:0x032c), top: B:336:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0308  */
    /* JADX WARN: Code duplicated, block: B:200:0x033b A[Catch: all -> 0x04b3, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x04b3, blocks: (B:192:0x030a, B:200:0x033b, B:131:0x01f4), top: B:324:0x030a }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0369 A[Catch: all -> 0x03c1, TRY_ENTER, TRY_LEAVE, TryCatch #20 {all -> 0x03c1, blocks: (B:204:0x035c, B:208:0x0369, B:225:0x039d, B:216:0x0388), top: B:341:0x035c }] */
    /* JADX WARN: Code duplicated, block: B:210:0x036f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0384  */
    /* JADX WARN: Code duplicated, block: B:223:0x0399  */
    /* JADX WARN: Code duplicated, block: B:234:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:235:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:254:0x0416  */
    /* JADX WARN: Code duplicated, block: B:257:0x041e A[Catch: all -> 0x0410, TryCatch #26 {all -> 0x0410, blocks: (B:267:0x0444, B:237:0x03d8, B:239:0x03e2, B:247:0x0400, B:255:0x0418, B:257:0x041e, B:262:0x0433, B:260:0x0426, B:270:0x0463, B:278:0x047b, B:282:0x049a), top: B:349:0x0444 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0423  */
    /* JADX WARN: Code duplicated, block: B:260:0x0426 A[Catch: all -> 0x0410, TryCatch #26 {all -> 0x0410, blocks: (B:267:0x0444, B:237:0x03d8, B:239:0x03e2, B:247:0x0400, B:255:0x0418, B:257:0x041e, B:262:0x0433, B:260:0x0426, B:270:0x0463, B:278:0x047b, B:282:0x049a), top: B:349:0x0444 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0443  */
    /* JADX WARN: Code duplicated, block: B:270:0x0463 A[Catch: all -> 0x0410, TRY_LEAVE, TryCatch #26 {all -> 0x0410, blocks: (B:267:0x0444, B:237:0x03d8, B:239:0x03e2, B:247:0x0400, B:255:0x0418, B:257:0x041e, B:262:0x0433, B:260:0x0426, B:270:0x0463, B:278:0x047b, B:282:0x049a), top: B:349:0x0444 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0472  */
    /* JADX WARN: Code duplicated, block: B:275:0x0476  */
    /* JADX WARN: Code duplicated, block: B:309:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0320 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0433 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[Catch: IOException -> 0x00b9, ao1 -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b9, blocks: (B:10:0x002a, B:13:0x0045, B:16:0x004d, B:18:0x0053, B:27:0x0066, B:28:0x006b, B:31:0x0083, B:33:0x008d, B:35:0x0095, B:37:0x00a3, B:43:0x00c1, B:45:0x00ca, B:47:0x00dc, B:53:0x0110, B:55:0x0118, B:61:0x0126, B:63:0x012c, B:87:0x016b, B:92:0x0174, B:97:0x0187, B:99:0x018d, B:107:0x01a0, B:117:0x01bb, B:122:0x01d9), top: B:308:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0120 A[Catch: ao1 -> 0x00bd, IOException -> 0x016f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x016f, blocks: (B:50:0x00e2, B:59:0x0120, B:66:0x0132, B:85:0x0165), top: B:311:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0126 A[Catch: IOException -> 0x00b9, ao1 -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b9, blocks: (B:10:0x002a, B:13:0x0045, B:16:0x004d, B:18:0x0053, B:27:0x0066, B:28:0x006b, B:31:0x0083, B:33:0x008d, B:35:0x0095, B:37:0x00a3, B:43:0x00c1, B:45:0x00ca, B:47:0x00dc, B:53:0x0110, B:55:0x0118, B:61:0x0126, B:63:0x012c, B:87:0x016b, B:92:0x0174, B:97:0x0187, B:99:0x018d, B:107:0x01a0, B:117:0x01bb, B:122:0x01d9), top: B:308:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0132 A[Catch: ao1 -> 0x00bd, IOException -> 0x016f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x016f, blocks: (B:50:0x00e2, B:59:0x0120, B:66:0x0132, B:85:0x0165), top: B:311:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148 A[Catch: ao1 -> 0x00bd, IOException -> 0x019b, TRY_LEAVE, TryCatch #27 {ao1 -> 0x00bd, blocks: (B:13:0x0045, B:16:0x004d, B:18:0x0053, B:27:0x0066, B:28:0x006b, B:31:0x0083, B:33:0x008d, B:35:0x0095, B:37:0x00a3, B:43:0x00c1, B:45:0x00ca, B:47:0x00dc, B:50:0x00e2, B:53:0x0110, B:59:0x0120, B:61:0x0126, B:66:0x0132, B:67:0x0138, B:70:0x0142, B:72:0x0148, B:85:0x0165, B:92:0x0174, B:97:0x0187, B:99:0x018d, B:107:0x01a0, B:117:0x01bb), top: B:350:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0162 A[EDGE_INSN: B:83:0x0162->B:84:0x0163 BREAK  A[LOOP:2: B:70:0x0142->B:82:0x015f]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0165 A[Catch: ao1 -> 0x00bd, IOException -> 0x016f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x016f, blocks: (B:50:0x00e2, B:59:0x0120, B:66:0x0132, B:85:0x0165), top: B:311:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0173  */
    /* JADX WARN: Code duplicated, block: B:94:0x0183  */
    /* JADX WARN: Code duplicated, block: B:95:0x0184  */
    /* JADX WARN: Code duplicated, block: B:97:0x0187 A[Catch: IOException -> 0x00b9, ao1 -> 0x00bd, TryCatch #0 {IOException -> 0x00b9, blocks: (B:10:0x002a, B:13:0x0045, B:16:0x004d, B:18:0x0053, B:27:0x0066, B:28:0x006b, B:31:0x0083, B:33:0x008d, B:35:0x0095, B:37:0x00a3, B:43:0x00c1, B:45:0x00ca, B:47:0x00dc, B:53:0x0110, B:55:0x0118, B:61:0x0126, B:63:0x012c, B:87:0x016b, B:92:0x0174, B:97:0x0187, B:99:0x018d, B:107:0x01a0, B:117:0x01bb, B:122:0x01d9), top: B:308:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x0230, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final AbstractC9470zE2 f(C5166jA1 c5166jA1, String str, C0739Hc0 c0739Hc0, String str2, U7 u7, C1144Kz1 c1144Kz1, C5891lt1 c5891lt1) {
        ?? r4;
        long jOptLong;
        String strOptString;
        Object obj;
        EnumC0323Dc0 enumC0323Dc0;
        C4820ht0 c4820ht0;
        ?? r2;
        JSONObject jSONObjectB;
        String strOptString2;
        int iOptInt;
        Integer numValueOf;
        int iIntValue;
        String strOptString3;
        int i;
        char cCharAt;
        int i2;
        C4658hH c4658hH;
        C4658hH c4658hH2;
        Throwable th;
        C5911ly1 c5911ly1;
        EnumC0323Dc0 enumC0323Dc1;
        int i3;
        int i4;
        int i5;
        C4820ht0 c4820ht1;
        int i6;
        ?? r3;
        ?? r5;
        Long lD;
        long jLongValue;
        int i7;
        int i8;
        C5766lQ1 c5766lQ1;
        C8666wE2 c8666wE2E;
        C5766lQ1 c5766lQ2;
        long jLongValue2;
        byte[] bArrC;
        int iMax;
        String str3;
        C4658hH c4658hH3;
        C4820ht0 c4820ht2;
        String str4;
        int i9;
        int length;
        char c;
        ?? r6;
        JSONObject jSONObjectB2;
        long length2;
        ?? r7;
        C5970mA1 c5970mA1 = this;
        C5166jA1 c5166jA2 = c5166jA1;
        long j = c5166jA2.a;
        if (j <= 0) {
            return new C8666wE2(EnumC0323Dc0.d0, null, null, 6);
        }
        if (j > c0739Hc0.a) {
            return new C8666wE2(EnumC0323Dc0.V, null, null, 6);
        }
        try {
            try {
                C5766lQ1 c5766lQ3 = new C5766lQ1();
                int i10 = c0739Hc0.b;
                String str5 = "received";
                char c2 = '0';
                String str6 = (String) c5166jA2.b;
                try {
                    try {
                        if (str2 != null) {
                            try {
                                if (str2.length() == 32) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= str2.length()) {
                                            C4820ht0 c4820ht3 = (C4820ht0) c5970mA1.d(new C5702lA1(c5970mA1, str2, 2));
                                            JSONObject jSONObjectB3 = c4820ht3.b();
                                            if (c4820ht3.a != 200 || jSONObjectB3 == null || !AbstractC2894ag3.b(jSONObjectB3.optString("sha256"), str) || jSONObjectB3.optLong("size") != j) {
                                                break;
                                            }
                                            String strOptString4 = jSONObjectB3.optString("status");
                                            if (AbstractC2894ag3.b(strOptString4, "ready")) {
                                                return new C8934xE2(str2, jSONObjectB3.optString("name", str6), str, (String) c5166jA2.c, j);
                                            }
                                            if (AbstractC2894ag3.b(strOptString4, "uploading")) {
                                                c5766lQ3.O = str2;
                                                jOptLong = jSONObjectB3.optLong("received", 0L);
                                                strOptString = jSONObjectB3.optString("name", str6);
                                                break;
                                            }
                                        } else {
                                            char cCharAt2 = str2.charAt(i11);
                                            if ((c2 > cCharAt2 || cCharAt2 >= ':') && ('a' > cCharAt2 || cCharAt2 >= 'g')) {
                                            }
                                            i11++;
                                            c2 = '0';
                                        }
                                    }
                                }
                                obj = c5766lQ3.O;
                                enumC0323Dc0 = EnumC0323Dc0.Y;
                                if (obj == null) {
                                    try {
                                        c4820ht0 = (C4820ht0) c5970mA1.d(new C5806la1(17, c5970mA1, new JSONObject().put("name", str6).put("size", j).put("sha256", str).put("mime", (String) c5166jA2.c)));
                                        r2 = c4820ht0.a;
                                        if (r2 != 200) {
                                            try {
                                                return new C8666wE2(b(c4820ht0), null, null, 6);
                                            } catch (C2927ao1 unused) {
                                                r4 = 0;
                                            }
                                        } else {
                                            jSONObjectB = c4820ht0.b();
                                            try {
                                                if (jSONObjectB == null) {
                                                    return new C8666wE2(enumC0323Dc0, null, "no body", 2);
                                                }
                                                strOptString2 = jSONObjectB.optString("file_id");
                                                try {
                                                    if (strOptString2.length() == 32) {
                                                        strOptString2 = null;
                                                        break;
                                                    }
                                                    for (i = 0; i < strOptString2.length(); i++) {
                                                        cCharAt = strOptString2.charAt(i);
                                                        if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                                                            strOptString2 = null;
                                                            break;
                                                        }
                                                    }
                                                    if (strOptString2 == null) {
                                                        return new C8666wE2(enumC0323Dc0, null, "no file_id", 2);
                                                    }
                                                    c5766lQ3.O = strOptString2;
                                                    iOptInt = jSONObjectB.optInt("chunk_bytes", i10);
                                                    numValueOf = Integer.valueOf(iOptInt);
                                                    if (iOptInt > 0) {
                                                        numValueOf = null;
                                                    }
                                                    if (numValueOf != null) {
                                                        iIntValue = numValueOf.intValue();
                                                    } else {
                                                        iIntValue = i10;
                                                    }
                                                    strOptString3 = jSONObjectB.optString("name", str6);
                                                    if (AbstractC8011tn2.o(strOptString3)) {
                                                        str6 = strOptString3;
                                                    }
                                                    i10 = iIntValue;
                                                } catch (IOException e) {
                                                    e = e;
                                                }
                                            } catch (C2927ao1 unused2) {
                                                r4 = r2;
                                            }
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                    }
                                    return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                                }
                                str6 = strOptString;
                                c5891lt1.k(c5766lQ3.O);
                                if (i10 < 65536) {
                                    i2 = 65536;
                                } else {
                                    i2 = i10;
                                }
                                if (jOptLong >= 0 || jOptLong > j) {
                                    jOptLong = 0;
                                }
                                c4658hH = new C4658hH(c5166jA2);
                                while (!((Boolean) c1144Kz1.a()).booleanValue()) {
                                    try {
                                        try {
                                            if (jOptLong >= j) {
                                                c5911ly1 = null;
                                            } else {
                                                c5911ly1 = new C5911ly1(Long.valueOf(jOptLong), Integer.valueOf((int) Math.min(i2, j - jOptLong)));
                                            }
                                            enumC0323Dc1 = EnumC0323Dc0.a0;
                                            i3 = 409;
                                            i4 = 404;
                                            try {
                                                if (c5911ly1 == null) {
                                                    try {
                                                        AbstractC3944ec3.f(c4658hH, null);
                                                        i5 = 0;
                                                        while (i5 < 3) {
                                                            try {
                                                                c4820ht1 = (C4820ht0) d(new C5806la1(16, this, c5766lQ3));
                                                                i6 = c4820ht1.a;
                                                                if (i6 != 200) {
                                                                    return new C8934xE2((String) c5766lQ3.O, str6, str, (String) c5166jA2.c, j);
                                                                }
                                                                if (i6 != i4) {
                                                                    r3 = 0;
                                                                    try {
                                                                        return new C8666wE2(enumC0323Dc1, (String) c5766lQ3.O, null, 4);
                                                                    } catch (C2927ao1 unused3) {
                                                                        r4 = r3;
                                                                        return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (i6 == i3) {
                                                                            lD = C6536oI.D(c4820ht1.a());
                                                                            if (lD != null) {
                                                                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "409");
                                                                            }
                                                                            jLongValue = lD.longValue();
                                                                            if (jLongValue >= j) {
                                                                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "incomplete");
                                                                            }
                                                                            C6107mh c6107mh = new C6107mh();
                                                                            c6107mh.a = j;
                                                                            i7 = 65536;
                                                                            if (i10 < 65536) {
                                                                                i7 = i10;
                                                                            }
                                                                            c6107mh.c = i7;
                                                                            c6107mh.a(jLongValue);
                                                                            i8 = i5;
                                                                            c5766lQ1 = c5766lQ3;
                                                                            c8666wE2E = e(c5166jA1, (String) c5766lQ3.O, c6107mh, c1144Kz1, u7);
                                                                            if (c8666wE2E != null) {
                                                                                return c8666wE2E;
                                                                            }
                                                                            i5 = i8 + 1;
                                                                            c5766lQ3 = c5766lQ1;
                                                                            i4 = 404;
                                                                            i3 = 409;
                                                                        } else {
                                                                            if (i6 == 422) {
                                                                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "complete " + i6);
                                                                            }
                                                                            r5 = 0;
                                                                            try {
                                                                                return new C8666wE2(EnumC0323Dc0.Z, (String) c5766lQ3.O, null, 4);
                                                                            } catch (C2927ao1 unused4) {
                                                                            }
                                                                        }
                                                                    } catch (IOException e3) {
                                                                        e = e3;
                                                                    }
                                                                } catch (C2927ao1 unused5) {
                                                                    r4 = 0;
                                                                    return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                                                                }
                                                            } catch (C2927ao1 unused6) {
                                                            }
                                                        }
                                                        return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "complete never settled");
                                                    } catch (C2927ao1 unused7) {
                                                        r4 = 0;
                                                    }
                                                } else {
                                                    c5766lQ2 = c5766lQ3;
                                                    try {
                                                        jLongValue2 = ((Number) c5911ly1.O).longValue();
                                                        bArrC = c4658hH.c(((Number) c5911ly1.P).intValue(), jLongValue2);
                                                        if (bArrC == null) {
                                                            try {
                                                                r5 = 0;
                                                                C8666wE2 c8666wE2 = new C8666wE2(EnumC0323Dc0.c0, (String) c5766lQ2.O, null, 4);
                                                                try {
                                                                    AbstractC3944ec3.f(c4658hH, null);
                                                                    return c8666wE2;
                                                                } catch (C2927ao1 unused8) {
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                c4658hH2 = c4658hH;
                                                            }
                                                        } else {
                                                            iMax = i2;
                                                            str3 = str5;
                                                            c4658hH3 = c4658hH;
                                                            int i12 = i10;
                                                            try {
                                                                try {
                                                                    c4820ht2 = (C4820ht0) d(new C7620sL0(this, c5766lQ2, jLongValue2, bArrC, 3));
                                                                    try {
                                                                        r3 = c4820ht2.a;
                                                                        r5 = 1;
                                                                        r7 = 1;
                                                                        ?? r8 = 1;
                                                                        r6 = 1;
                                                                        try {
                                                                            if (r3 == 200) {
                                                                                jSONObjectB2 = c4820ht2.b();
                                                                                if (jSONObjectB2 != null) {
                                                                                    try {
                                                                                        str4 = str3;
                                                                                        length2 = jSONObjectB2.optLong(str4, jLongValue2 + ((long) bArrC.length));
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        c4658hH2 = c4658hH3;
                                                                                    }
                                                                                } else {
                                                                                    str4 = str3;
                                                                                    length2 = jLongValue2 + ((long) bArrC.length);
                                                                                }
                                                                                if (length2 >= 0 || length2 > j) {
                                                                                    r7 = 0;
                                                                                } else {
                                                                                    jOptLong = length2;
                                                                                }
                                                                                if (r7 == 0) {
                                                                                    C8666wE2 c8666wE3 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "received=" + length2);
                                                                                    AbstractC3944ec3.f(c4658hH3, null);
                                                                                    return c8666wE3;
                                                                                }
                                                                                c4658hH2 = c4658hH3;
                                                                                i2 = iMax;
                                                                                c = 0;
                                                                            } else {
                                                                                str4 = str3;
                                                                                c4658hH2 = c4658hH3;
                                                                                if (r3 == 409 || C6536oI.D(c4820ht2.a()) == null) {
                                                                                    i9 = c4820ht2.a;
                                                                                    if (i9 == 413) {
                                                                                        length = bArrC.length;
                                                                                        c = 0;
                                                                                        if (length <= 65536) {
                                                                                            r6 = 0;
                                                                                        } else {
                                                                                            iMax = Math.max(65536, Math.min(iMax, length) / 2);
                                                                                        }
                                                                                        if (r6 == 0) {
                                                                                            C8666wE2 c8666wE4 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "413");
                                                                                            AbstractC3944ec3.f(c4658hH2, null);
                                                                                            return c8666wE4;
                                                                                        }
                                                                                        i2 = iMax;
                                                                                    } else {
                                                                                        try {
                                                                                            if (i9 == 404) {
                                                                                                C8666wE2 c8666wE5 = new C8666wE2(enumC0323Dc1, (String) c5766lQ2.O, null, 4);
                                                                                                AbstractC3944ec3.f(c4658hH2, null);
                                                                                                return c8666wE5;
                                                                                            }
                                                                                            if (i9 == 401 && i9 != 403) {
                                                                                                C8666wE2 c8666wE6 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "chunk " + i9);
                                                                                                AbstractC3944ec3.f(c4658hH2, null);
                                                                                                return c8666wE6;
                                                                                            }
                                                                                            r4 = 0;
                                                                                            C8666wE2 c8666wE7 = new C8666wE2(EnumC0323Dc0.R, (String) c5766lQ2.O, null, 4);
                                                                                            try {
                                                                                                AbstractC3944ec3.f(c4658hH2, null);
                                                                                                return c8666wE7;
                                                                                            } catch (C2927ao1 unused9) {
                                                                                            }
                                                                                        } catch (C2927ao1 unused10) {
                                                                                            r4 = r5;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    long jLongValue3 = C6536oI.D(c4820ht2.a()).longValue();
                                                                                    if (jLongValue3 < 0 || jLongValue3 > j) {
                                                                                        r8 = 0;
                                                                                    } else {
                                                                                        jOptLong = jLongValue3;
                                                                                    }
                                                                                    if (r8 == 0) {
                                                                                        C8666wE2 c8666wE8 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "offset");
                                                                                        AbstractC3944ec3.f(c4658hH2, null);
                                                                                        return c8666wE8;
                                                                                    }
                                                                                    i2 = iMax;
                                                                                    c = 0;
                                                                                }
                                                                            }
                                                                            try {
                                                                                u7.j(Long.valueOf(jOptLong), Long.valueOf(j));
                                                                                c5166jA2 = c5166jA1;
                                                                                i10 = i12;
                                                                                c5970mA1 = this;
                                                                                c4658hH = c4658hH2;
                                                                                str5 = str4;
                                                                                c5766lQ3 = c5766lQ2;
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                            }
                                                                        } catch (C2927ao1 unused11) {
                                                                            r4 = r3;
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        c4658hH2 = c4658hH3;
                                                                    }
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        c4658hH2 = c4658hH;
                                                    }
                                                    r4 = r5;
                                                }
                                            } catch (IOException e4) {
                                                e = e4;
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        c4658hH2 = c4658hH;
                                    }
                                    return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                                }
                                r4 = 0;
                                C8666wE2 c8666wE9 = new C8666wE2(EnumC0323Dc0.g0, (String) c5766lQ3.O, null, 4);
                                AbstractC3944ec3.f(c4658hH, null);
                                return c8666wE9;
                            } catch (C2927ao1 unused12) {
                                r4 = 0;
                                return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                            }
                        }
                        AbstractC3944ec3.f(c4658hH, null);
                        return c8666wE9;
                    } catch (C2927ao1 unused13) {
                    }
                    r4 = 0;
                    C8666wE2 c8666wE10 = new C8666wE2(EnumC0323Dc0.g0, (String) c5766lQ3.O, null, 4);
                } catch (Throwable th10) {
                    th = th10;
                    c4658hH2 = c4658hH;
                }
                strOptString = str6;
                jOptLong = 0;
                obj = c5766lQ3.O;
                enumC0323Dc0 = EnumC0323Dc0.Y;
                if (obj == null) {
                    c4820ht0 = (C4820ht0) c5970mA1.d(new C5806la1(17, c5970mA1, new JSONObject().put("name", str6).put("size", j).put("sha256", str).put("mime", (String) c5166jA2.c)));
                    r2 = c4820ht0.a;
                    if (r2 != 200) {
                        return new C8666wE2(b(c4820ht0), null, null, 6);
                    }
                    jSONObjectB = c4820ht0.b();
                    if (jSONObjectB == null) {
                        return new C8666wE2(enumC0323Dc0, null, "no body", 2);
                    }
                    strOptString2 = jSONObjectB.optString("file_id");
                    if (strOptString2.length() == 32) {
                        strOptString2 = null;
                        break;
                    }
                    while (i < strOptString2.length()) {
                        cCharAt = strOptString2.charAt(i);
                        if ('0' > cCharAt) {
                            strOptString2 = null;
                            break;
                        }
                        strOptString2 = null;
                        break;
                    }
                    if (strOptString2 == null) {
                        return new C8666wE2(enumC0323Dc0, null, "no file_id", 2);
                    }
                    c5766lQ3.O = strOptString2;
                    iOptInt = jSONObjectB.optInt("chunk_bytes", i10);
                    numValueOf = Integer.valueOf(iOptInt);
                    if (iOptInt > 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = i10;
                    }
                    strOptString3 = jSONObjectB.optString("name", str6);
                    if (AbstractC8011tn2.o(strOptString3)) {
                        str6 = strOptString3;
                    }
                    i10 = iIntValue;
                    return new C8666wE2(EnumC0323Dc0.S, null, e.getClass().getSimpleName(), 2);
                    return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                }
                str6 = strOptString;
                c5891lt1.k(c5766lQ3.O);
                if (i10 < 65536) {
                    i2 = 65536;
                } else {
                    i2 = i10;
                }
                if (jOptLong >= 0) {
                    jOptLong = 0;
                } else {
                    jOptLong = 0;
                }
                c4658hH = new C4658hH(c5166jA2);
                while (!((Boolean) c1144Kz1.a()).booleanValue()) {
                    if (jOptLong >= j) {
                        c5911ly1 = null;
                    } else {
                        c5911ly1 = new C5911ly1(Long.valueOf(jOptLong), Integer.valueOf((int) Math.min(i2, j - jOptLong)));
                    }
                    enumC0323Dc1 = EnumC0323Dc0.a0;
                    i3 = 409;
                    i4 = 404;
                    if (c5911ly1 == null) {
                        AbstractC3944ec3.f(c4658hH, null);
                        i5 = 0;
                        while (i5 < 3) {
                            c4820ht1 = (C4820ht0) d(new C5806la1(16, this, c5766lQ3));
                            i6 = c4820ht1.a;
                            if (i6 != 200) {
                                return new C8934xE2((String) c5766lQ3.O, str6, str, (String) c5166jA2.c, j);
                            }
                            if (i6 != i4) {
                                r3 = 0;
                                return new C8666wE2(enumC0323Dc1, (String) c5766lQ3.O, null, 4);
                            }
                            if (i6 == i3) {
                                if (i6 == 422) {
                                    r5 = 0;
                                    return new C8666wE2(EnumC0323Dc0.Z, (String) c5766lQ3.O, null, 4);
                                }
                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "complete " + i6);
                            }
                            lD = C6536oI.D(c4820ht1.a());
                            if (lD != null) {
                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "409");
                            }
                            jLongValue = lD.longValue();
                            if (jLongValue >= j) {
                                return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "incomplete");
                            }
                            C6107mh c6107mh2 = new C6107mh();
                            c6107mh2.a = j;
                            i7 = 65536;
                            if (i10 < 65536) {
                                i7 = i10;
                            }
                            c6107mh2.c = i7;
                            c6107mh2.a(jLongValue);
                            i8 = i5;
                            c5766lQ1 = c5766lQ3;
                            c8666wE2E = e(c5166jA1, (String) c5766lQ3.O, c6107mh2, c1144Kz1, u7);
                            if (c8666wE2E != null) {
                                return c8666wE2E;
                            }
                            i5 = i8 + 1;
                            c5766lQ3 = c5766lQ1;
                            i4 = 404;
                            i3 = 409;
                        }
                        return new C8666wE2(enumC0323Dc0, (String) c5766lQ3.O, "complete never settled");
                    }
                    c5766lQ2 = c5766lQ3;
                    jLongValue2 = ((Number) c5911ly1.O).longValue();
                    bArrC = c4658hH.c(((Number) c5911ly1.P).intValue(), jLongValue2);
                    if (bArrC == null) {
                        r5 = 0;
                        C8666wE2 c8666wE11 = new C8666wE2(EnumC0323Dc0.c0, (String) c5766lQ2.O, null, 4);
                        AbstractC3944ec3.f(c4658hH, null);
                        return c8666wE11;
                    }
                    iMax = i2;
                    str3 = str5;
                    c4658hH3 = c4658hH;
                    int i13 = i10;
                    c4820ht2 = (C4820ht0) d(new C7620sL0(this, c5766lQ2, jLongValue2, bArrC, 3));
                    r3 = c4820ht2.a;
                    r5 = 1;
                    r7 = 1;
                    ?? r9 = 1;
                    r6 = 1;
                    if (r3 == 200) {
                        jSONObjectB2 = c4820ht2.b();
                        if (jSONObjectB2 != null) {
                            str4 = str3;
                            length2 = jSONObjectB2.optLong(str4, jLongValue2 + ((long) bArrC.length));
                        } else {
                            str4 = str3;
                            length2 = jLongValue2 + ((long) bArrC.length);
                        }
                        if (length2 >= 0) {
                            r7 = 0;
                        } else {
                            r7 = 0;
                        }
                        if (r7 == 0) {
                            C8666wE2 c8666wE12 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "received=" + length2);
                            AbstractC3944ec3.f(c4658hH3, null);
                            return c8666wE12;
                        }
                        c4658hH2 = c4658hH3;
                        i2 = iMax;
                        c = 0;
                        c4658hH2 = c4658hH3;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th11) {
                            try {
                                AbstractC3944ec3.f(c4658hH2, th);
                                throw th11;
                            } catch (C2927ao1 unused14) {
                                r4 = 0;
                                return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                            }
                        }
                    }
                    str4 = str3;
                    c4658hH2 = c4658hH3;
                    if (r3 == 409) {
                        i9 = c4820ht2.a;
                        if (i9 == 413) {
                            if (i9 == 404) {
                                C8666wE2 c8666wE13 = new C8666wE2(enumC0323Dc1, (String) c5766lQ2.O, null, 4);
                                AbstractC3944ec3.f(c4658hH2, null);
                                return c8666wE13;
                            }
                            if (i9 == 401) {
                            }
                            r4 = 0;
                            C8666wE2 c8666wE14 = new C8666wE2(EnumC0323Dc0.R, (String) c5766lQ2.O, null, 4);
                            AbstractC3944ec3.f(c4658hH2, null);
                            return c8666wE14;
                        }
                        length = bArrC.length;
                        c = 0;
                        if (length <= 65536) {
                            r6 = 0;
                        } else {
                            iMax = Math.max(65536, Math.min(iMax, length) / 2);
                        }
                        if (r6 == 0) {
                            C8666wE2 c8666wE15 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "413");
                            AbstractC3944ec3.f(c4658hH2, null);
                            return c8666wE15;
                        }
                        i2 = iMax;
                    } else {
                        i9 = c4820ht2.a;
                        if (i9 == 413) {
                            if (i9 == 404) {
                                C8666wE2 c8666wE16 = new C8666wE2(enumC0323Dc1, (String) c5766lQ2.O, null, 4);
                                AbstractC3944ec3.f(c4658hH2, null);
                                return c8666wE16;
                            }
                            if (i9 == 401) {
                            }
                            r4 = 0;
                            C8666wE2 c8666wE17 = new C8666wE2(EnumC0323Dc0.R, (String) c5766lQ2.O, null, 4);
                            AbstractC3944ec3.f(c4658hH2, null);
                            return c8666wE17;
                        }
                        length = bArrC.length;
                        c = 0;
                        if (length <= 65536) {
                            r6 = 0;
                        } else {
                            iMax = Math.max(65536, Math.min(iMax, length) / 2);
                        }
                        if (r6 == 0) {
                            C8666wE2 c8666wE18 = new C8666wE2(enumC0323Dc0, (String) c5766lQ2.O, "413");
                            AbstractC3944ec3.f(c4658hH2, null);
                            return c8666wE18;
                        }
                        i2 = iMax;
                    }
                    u7.j(Long.valueOf(jOptLong), Long.valueOf(j));
                    c5166jA2 = c5166jA1;
                    i10 = i13;
                    c5970mA1 = this;
                    c4658hH = c4658hH2;
                    str5 = str4;
                    c5766lQ3 = c5766lQ2;
                    r4 = r5;
                    return new C8666wE2(EnumC0323Dc0.Q, r4, r4, 6);
                }
            } catch (C2927ao1 unused15) {
                r4 = 0;
            }
        } catch (IOException e6) {
            e = e6;
        }
    }
}
