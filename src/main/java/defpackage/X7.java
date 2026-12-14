package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class X7 {
    public static final List q = AbstractC6820pM.i("successive user", "consecutive user", "interleave the user", "alternate between user", "roles must alternate", "after role 'user'");
    public static final C0432Ed1 r;
    public static final ConcurrentHashMap s;
    public static final ConcurrentHashMap t;
    public static final C3208br2 u;
    public static final C3208br2 v;
    public static final C3208br2 w;
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final InterfaceC7593sE1 e;
    public final Map f;
    public final long g;
    public final InterfaceC0139Bi0 h;
    public final String i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final O7 o;
    public final int p;

    static {
        Pattern pattern = C0432Ed1.d;
        r = AbstractC2983b13.b("application/json");
        s = new ConcurrentHashMap();
        t = new ConcurrentHashMap();
        u = new C3208br2(C7792t.Y);
        v = new C3208br2(C7792t.Z);
        w = new C3208br2(C7792t.a0);
    }

    public X7(String str, String str2, String str3, boolean z, int i, boolean z2, InterfaceC7593sE1 interfaceC7593sE1, Map map, long j, InterfaceC0139Bi0 interfaceC0139Bi0, int i2) {
        C5354jt0 c5354jt0A;
        boolean z3 = (i2 & 8) != 0 ? false : z;
        int i3 = (i2 & 16) != 0 ? 2 : i;
        boolean z4 = (i2 & 32) != 0 ? false : z2;
        InterfaceC7593sE1 interfaceC7593sE2 = (i2 & 64) != 0 ? null : interfaceC7593sE1;
        Map map2 = (i2 & 128) != 0 ? R50.O : map;
        long j2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j;
        InterfaceC0139Bi0 interfaceC0139Bi1 = (i2 & 512) != 0 ? G1.e0 : interfaceC0139Bi0;
        this.a = str2;
        this.b = str3;
        this.c = z3;
        this.p = i3;
        this.d = z4;
        this.e = interfaceC7593sE2;
        this.f = map2;
        this.g = j2;
        this.h = interfaceC0139Bi1;
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/');
        this.i = strV0;
        String strConcat = AbstractC8011tn2.l(strV0, "/chat/completions", false) ? strV0 : strV0.concat("/chat/completions");
        this.j = strConcat;
        this.k = AbstractC5868ln2.x(strV0, "openrouter.ai", true);
        this.l = AbstractC5868ln2.x(strV0, "generativelanguage.googleapis.com", true);
        this.m = AbstractC5868ln2.x(strV0, "api.deepseek.com", true);
        try {
            C5086it0 c5086it0 = new C5086it0();
            c5086it0.c(null, strConcat);
            c5354jt0A = c5086it0.a();
        } catch (IllegalArgumentException unused) {
            c5354jt0A = null;
        }
        String str4 = c5354jt0A != null ? c5354jt0A.d : null;
        this.n = str4 == null ? "" : str4;
        ConcurrentHashMap concurrentHashMap = s;
        String strG = NK.g(strV0, "|", str3);
        Object obj = concurrentHashMap.get(strG);
        Object obj2 = obj;
        if (obj == null) {
            O7 o7 = new O7();
            o7.b = "max_tokens";
            o7.d = 1;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strG, o7);
            obj2 = o7;
            if (objPutIfAbsent != null) {
                obj2 = objPutIfAbsent;
            }
        }
        this.o = (O7) obj2;
    }

    public static String c(EnumC6297nP0 enumC6297nP0) {
        switch (enumC6297nP0.ordinal()) {
            case 0:
                return "The provider refused this API key.";
            case 1:
                return "This account has no credit left.";
            case 2:
                return "This provider does not serve that model id.";
            case 3:
                return "This model cannot call tools, so it cannot be used for this mode.";
            case 4:
                return "Rate limited right now — try again in a minute.";
            case 5:
                return "This account's free requests for today are used up.";
            case 6:
                return "This key's requests for today are used up on this model. Try another model, or tomorrow.";
            case 7:
                return "No free model is answering right now.";
            case 8:
                return "The server did not answer.";
            case 9:
                return "The model took too long to start answering.";
            case 10:
                return "The model returned nothing.";
            case 11:
                return "The server rejected the request.";
            case 12:
                return "The Agentic plan's limit is used up for now.";
            case TYPE_UINT32_VALUE:
                return "This task used up its own share of the Agentic plan.";
            case TYPE_ENUM_VALUE:
                return "No active Agentic plan on this licence.";
            case TYPE_SFIXED32_VALUE:
                return "The Agentic plan is not available on this phone right now.";
            case 16:
                return "The Agentic plan's server is busy - try again in a minute.";
            default:
                throw new C6288nN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    public static String d(String str) {
        Object nu1;
        Object obj;
        String strOptString;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
            if (jSONObjectOptJSONObject != null) {
                String strOptString2 = jSONObjectOptJSONObject.optString("message");
                strOptString = strOptString2;
                if (strOptString2 == null) {
                    strOptString = jSONObject.optString("message");
                }
                obj = str;
                if (!(nu1 instanceof NU1)) {
                    obj = nu1;
                }
                return ((String) obj).replace('\n', ' ');
            }
            strOptString = jSONObject.optString("message");
            boolean zO = AbstractC8011tn2.o(strOptString);
            nu1 = strOptString;
            if (zO) {
                nu1 = str;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        obj = str;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        return ((String) obj).replace('\n', ' ');
    }

    public static String i(Bb3 bb3) {
        long j;
        if (bb3 instanceof DE1) {
            j = ((DE1) bb3).b;
        } else {
            if (!(bb3 instanceof EE1)) {
                return bb3 instanceof CE1 ? AbstractC6079mb1.d(((CE1) bb3).b, " until=") : "";
            }
            j = ((EE1) bb3).b;
        }
        return AbstractC6079mb1.d(j, " resets_at=");
    }

    /* JADX WARN: Code duplicated, block: B:235:0x046f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0488  */
    /* JADX WARN: Code duplicated, block: B:242:0x048e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0491  */
    /* JADX WARN: Code duplicated, block: B:252:0x04a7 A[Catch: all -> 0x04b6, TRY_LEAVE, TryCatch #10 {all -> 0x04b6, blocks: (B:250:0x049f, B:252:0x04a7), top: B:406:0x049f }] */
    /* JADX WARN: Code duplicated, block: B:258:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:268:0x052c  */
    /* JADX WARN: Code duplicated, block: B:273:0x053a  */
    /* JADX WARN: Code duplicated, block: B:275:0x0542  */
    /* JADX WARN: Code duplicated, block: B:306:0x05ab A[PHI: r0 r1 r33
  0x05ab: PHI (r0v22 S7) = (r0v30 S7), (r0v33 S7), (r0v34 S7), (r0v79 S7) binds: [B:355:0x0650, B:341:0x0611, B:328:0x05e9, B:305:0x05a9] A[DONT_GENERATE, DONT_INLINE]
  0x05ab: PHI (r1v25 Q7) = (r1v33 Q7), (r1v33 Q7), (r1v33 Q7), (r1v45 Q7) binds: [B:355:0x0650, B:341:0x0611, B:328:0x05e9, B:305:0x05a9] A[DONT_GENERATE, DONT_INLINE]
  0x05ab: PHI (r33v3 boolean) = (r33v6 boolean), (r33v6 boolean), (r33v6 boolean), (r33v36 boolean) binds: [B:355:0x0650, B:341:0x0611, B:328:0x05e9, B:305:0x05a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:325:0x05da A[Catch: all -> 0x05b3, TRY_LEAVE, TryCatch #9 {all -> 0x05b3, blocks: (B:323:0x05d6, B:325:0x05da, B:330:0x05ec, B:333:0x05f4, B:336:0x05ff, B:338:0x0605, B:344:0x0616, B:352:0x0639, B:348:0x0624, B:350:0x062a, B:351:0x0632, B:319:0x05c8, B:320:0x05cb, B:302:0x05a0), top: B:404:0x05d6 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:330:0x05ec A[Catch: all -> 0x05b3, TRY_ENTER, TryCatch #9 {all -> 0x05b3, blocks: (B:323:0x05d6, B:325:0x05da, B:330:0x05ec, B:333:0x05f4, B:336:0x05ff, B:338:0x0605, B:344:0x0616, B:352:0x0639, B:348:0x0624, B:350:0x062a, B:351:0x0632, B:319:0x05c8, B:320:0x05cb, B:302:0x05a0), top: B:404:0x05d6 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x05f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:343:0x0614 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:344:0x0616 A[Catch: all -> 0x05b3, TRY_ENTER, TryCatch #9 {all -> 0x05b3, blocks: (B:323:0x05d6, B:325:0x05da, B:330:0x05ec, B:333:0x05f4, B:336:0x05ff, B:338:0x0605, B:344:0x0616, B:352:0x0639, B:348:0x0624, B:350:0x062a, B:351:0x0632, B:319:0x05c8, B:320:0x05cb, B:302:0x05a0), top: B:404:0x05d6 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x0624 A[Catch: all -> 0x05b3, TryCatch #9 {all -> 0x05b3, blocks: (B:323:0x05d6, B:325:0x05da, B:330:0x05ec, B:333:0x05f4, B:336:0x05ff, B:338:0x0605, B:344:0x0616, B:352:0x0639, B:348:0x0624, B:350:0x062a, B:351:0x0632, B:319:0x05c8, B:320:0x05cb, B:302:0x05a0), top: B:404:0x05d6 }] */
    /* JADX WARN: Code duplicated, block: B:350:0x062a A[Catch: all -> 0x05b3, TryCatch #9 {all -> 0x05b3, blocks: (B:323:0x05d6, B:325:0x05da, B:330:0x05ec, B:333:0x05f4, B:336:0x05ff, B:338:0x0605, B:344:0x0616, B:352:0x0639, B:348:0x0624, B:350:0x062a, B:351:0x0632, B:319:0x05c8, B:320:0x05cb, B:302:0x05a0), top: B:404:0x05d6 }] */
    /* JADX WARN: Code duplicated, block: B:354:0x064c  */
    /* JADX WARN: Code duplicated, block: B:374:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:376:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:390:0x051b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x049b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:252:0x04a7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    public static S7 j(X7 x7, JSONArray jSONArray, JSONArray jSONArray2, InterfaceC4950iN interfaceC4950iN, int i, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, int i2) throws Throwable {
        String str;
        int iIntValue;
        C4696hQ1 c4696hQ1;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        JSONArray jSONArray3;
        ?? r6;
        InterfaceC8062u00 interfaceC8062u00U;
        InterfaceC0139Bi0 interfaceC0139Bi3;
        A1 a1;
        StringBuilder sb;
        boolean z2;
        C4696hQ1 c4696hQ2;
        Q7 q7;
        S7 q8;
        String message;
        String strConcat;
        Throwable th;
        String strValueOf;
        String strValueOf2;
        int i3;
        String str2;
        String str3;
        InterfaceC0139Bi0 interfaceC0139Bi4;
        int i4;
        boolean z3 = true;
        int i5 = (i2 & 8) != 0 ? 0 : i;
        boolean z4 = (i2 & 16) != 0 ? false : z;
        InterfaceC0139Bi0 interfaceC0139Bi5 = (i2 & 32) != 0 ? null : interfaceC0139Bi0;
        if (x7.e == null) {
            C3809e62 c3809e62 = S72.g;
            String str4 = x7.a;
            c3809e62.getClass();
            if (!C3809e62.f(str4)) {
                return new Q7(EnumC6297nP0.P, "the key is empty or has whitespace in it", null, 0, null, null, 60);
            }
        }
        C4696hQ1 c4696hQ3 = new C4696hQ1();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C4696hQ1 c4696hQ4 = new C4696hQ1();
        int i6 = 0;
        while (i6 < 12) {
            InterfaceC7593sE1 interfaceC7593sE1 = x7.e;
            AbstractC9564zb3 abstractC9564zb3E = interfaceC7593sE1 != null ? ((C8933xE1) interfaceC7593sE1).e() : null;
            if (abstractC9564zb3E == null) {
                str = x7.a;
            } else {
                if (!(abstractC9564zb3E instanceof C8129uE1)) {
                    if (abstractC9564zb3E instanceof C7861tE1) {
                        return x7.e(((C7861tE1) abstractC9564zb3E).a);
                    }
                    throw new C6288nN();
                }
                str = ((C8129uE1) abstractC9564zb3E).a;
            }
            if (x7.e != null) {
                S72.g.getClass();
                if (!C3809e62.f(str)) {
                    return x7.e(new GE1("bad_token"));
                }
            }
            List list = XW1.a;
            JSONObject jSONObjectB = XW1.b(x7.p, x7.o.d, x7.k, x7.d);
            if (c4696hQ4.O) {
                iIntValue = 2048;
            } else {
                int i7 = x7.o.e;
                Integer numValueOf = Integer.valueOf(i7);
                if (i7 <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    int[] iArr = AbstractC8046tw1.a;
                    if (x7.d) {
                        iIntValue = 2048;
                    } else {
                        iIntValue = 131072;
                    }
                }
            }
            int[] iArr2 = AbstractC8046tw1.a;
            if (i5 > 0) {
                iIntValue = Math.min(i5, iIntValue);
            }
            int i8 = iIntValue;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", x7.b);
            jSONObject.put("stream", z3);
            if (!x7.o.g) {
                jSONObject.put("stream_options", new JSONObject().put("include_usage", z3));
            }
            jSONObject.put(x7.o.b, i8);
            if (x7.o.h) {
                jSONArray3 = new JSONArray();
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                for (int length = jSONArray.length(); i9 < length; length = i4) {
                    C4696hQ1 c4696hQ5 = c4696hQ4;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    if (jSONObjectOptJSONObject == null) {
                        interfaceC0139Bi4 = interfaceC0139Bi5;
                        i4 = length;
                    } else {
                        interfaceC0139Bi4 = interfaceC0139Bi5;
                        i4 = length;
                        if (AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("role"), "user")) {
                            arrayList.add(jSONObjectOptJSONObject);
                        } else {
                            AbstractC3558d93.b(arrayList, jSONArray3);
                            jSONArray3.put(jSONObjectOptJSONObject);
                        }
                    }
                    i9++;
                    c4696hQ4 = c4696hQ5;
                    interfaceC0139Bi5 = interfaceC0139Bi4;
                }
                c4696hQ1 = c4696hQ4;
                interfaceC0139Bi2 = interfaceC0139Bi5;
                z3 = true;
                AbstractC3558d93.b(arrayList, jSONArray3);
            } else {
                c4696hQ1 = c4696hQ4;
                interfaceC0139Bi2 = interfaceC0139Bi5;
                jSONArray3 = jSONArray;
            }
            jSONObject.put("messages", jSONArray3);
            if (jSONArray2 != 0 && jSONArray2.length() > 0) {
                jSONObject.put("tools", jSONArray2);
            }
            if (!x7.o.c) {
                jSONObject.put("temperature", 0.6d);
            }
            JSONObject jSONObjectF = x7.f();
            if (jSONObjectF != null) {
                jSONObject.put("reasoning", jSONObjectF);
            }
            String str5 = (!x7.l || x7.c || x7.o.a) ? null : "low";
            if (str5 != null) {
                jSONObject.put("reasoning_effort", str5);
            }
            JSONObject jSONObjectG = x7.g();
            if (jSONObjectG != null) {
                jSONObject.put("thinking", jSONObjectG);
            }
            if (jSONObjectB != null) {
                jSONObject.put("provider", jSONObjectB);
            }
            boolean z5 = (jSONObject.has("reasoning") || jSONObject.has("reasoning_effort") || jSONObject.has("thinking")) ? z3 : false;
            boolean zHas = jSONObject.has("temperature");
            boolean zHas2 = jSONObject.has("stream_options");
            String strC = AbstractC6079mb1.c(i8, "cap=", " asked=", i5 > 0 ? "own" : "auto");
            int i10 = i6;
            C4696hQ1 c4696hQ6 = c4696hQ1;
            boolean z6 = z4;
            int i11 = i5;
            W7 w7 = new W7(x7, c4696hQ3, str, z4, c5230jQ1, interfaceC4950iN, zHas, zHas2, z5, i8, jSONObjectB, c4696hQ6);
            byte[] bytes = jSONObject.toString().getBytes(SD.a);
            C4420gO1 c4420gO1B = AbstractC6235n93.c().b(x7.h(bytes, true, str, z6));
            if (interfaceC4950iN != 0) {
                r6 = 0;
                interfaceC8062u00U = ((C5181jE0) interfaceC4950iN).U(new V7(c4420gO1B, 0));
            } else {
                r6 = 0;
                interfaceC8062u00U = null;
            }
            C4696hQ1 c4696hQ7 = new C4696hQ1();
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicBoolean atomicBoolean = new AtomicBoolean(r6);
            long j = x7.g;
            ScheduledFuture<?> scheduledFutureSchedule = j > 0 ? ((ScheduledExecutorService) u.getValue()).schedule(new M7(r6, atomicBoolean, c4420gO1B), j, TimeUnit.MILLISECONDS) : null;
            C8864x c8864x = new C8864x(x7, 3);
            C5498kQ1 c5498kQ1 = new C5498kQ1();
            if (interfaceC0139Bi2 != null) {
                interfaceC0139Bi3 = interfaceC0139Bi2;
                a1 = new A1((Object) c4696hQ7, (Object) interfaceC4950iN, interfaceC0139Bi3, 1);
            } else {
                interfaceC0139Bi3 = interfaceC0139Bi2;
                a1 = null;
            }
            InterfaceC0139Bi0 interfaceC0139Bi6 = interfaceC0139Bi3;
            C4696hQ1 c4696hQ8 = c4696hQ7;
            C6252nE c6252nE = new C6252nE(a1, new Q2(c5498kQ1, c4696hQ7, interfaceC4950iN, interfaceC0139Bi1, c4420gO1B, 1));
            StringBuilder sb2 = c6252nE.d;
            x7.k();
            try {
                try {
                    GU1 gu1F = c4420gO1B.f();
                    try {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        boolean zC = gu1F.c();
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (zC) {
                            InterfaceC7593sE1 interfaceC7593sE2 = x7.e;
                            if (interfaceC7593sE2 != null) {
                                String strD = gu1F.T.d("X-Maya-Plan-Daily-Pct");
                                if (strD == null) {
                                    strD = null;
                                }
                                Double dK = Ub3.k(strD);
                                String strD2 = gu1F.T.d("X-Maya-Plan-Weekly-Pct");
                                if (strD2 == null) {
                                    strD2 = null;
                                }
                                ((C8933xE1) interfaceC7593sE2).d(dK, Ub3.k(strD2));
                            }
                            if (c6026mO1 != null) {
                                try {
                                    InterfaceC2469Xt interfaceC2469XtW = c6026mO1.w();
                                    if (interfaceC2469XtW != null) {
                                        AP0 ap0 = AP0.a;
                                        try {
                                            boolean zF = AP0.f(interfaceC2469XtW, interfaceC4950iN, interfaceC7593sE2 == null ? null : new I(x7, 4), new U7(scheduledFutureSchedule, c4696hQ8, c6252nE, 0));
                                            if (atomicBoolean.get()) {
                                                try {
                                                    if (sb2.length() == 0) {
                                                        q8 = (S7) c8864x.a();
                                                        try {
                                                            AbstractC8254uh3.a(gu1F, null);
                                                            if (scheduledFutureSchedule != null) {
                                                                scheduledFutureSchedule.cancel(false);
                                                            }
                                                            if (interfaceC8062u00U != null) {
                                                                interfaceC8062u00U.a();
                                                            }
                                                            x7.k();
                                                            q7 = null;
                                                            z2 = z6;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            sb = sb2;
                                                            q7 = null;
                                                            c4696hQ2 = c4696hQ8;
                                                            scheduledFutureSchedule = scheduledFutureSchedule;
                                                            z2 = z6;
                                                            if (c4696hQ2.O) {
                                                                q8 = new P7(sb.toString());
                                                                if (scheduledFutureSchedule != null) {
                                                                    scheduledFutureSchedule.cancel(false);
                                                                }
                                                                if (interfaceC8062u00U != null) {
                                                                    interfaceC8062u00U.a();
                                                                }
                                                            } else if (atomicBoolean.get()) {
                                                                if (interfaceC4950iN != 0) {
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    }
                                                                    strConcat = "exception: ".concat(message);
                                                                } else {
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    }
                                                                    strConcat = "exception: ".concat(message);
                                                                }
                                                                q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                                                if (scheduledFutureSchedule != null) {
                                                                    scheduledFutureSchedule.cancel(false);
                                                                }
                                                                if (interfaceC8062u00U != null) {
                                                                    interfaceC8062u00U.a();
                                                                }
                                                            } else {
                                                                if (interfaceC4950iN != 0) {
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    }
                                                                    strConcat = "exception: ".concat(message);
                                                                } else {
                                                                    message = e.getMessage();
                                                                    if (message == null) {
                                                                        message = e.getClass().getSimpleName();
                                                                    }
                                                                    strConcat = "exception: ".concat(message);
                                                                }
                                                                q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                                                if (scheduledFutureSchedule != null) {
                                                                    scheduledFutureSchedule.cancel(false);
                                                                }
                                                                if (interfaceC8062u00U != null) {
                                                                    interfaceC8062u00U.a();
                                                                }
                                                            }
                                                            x7.k();
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    sb = sb2;
                                                    q7 = null;
                                                    c4696hQ2 = c4696hQ8;
                                                    scheduledFutureSchedule = scheduledFutureSchedule;
                                                    z2 = z6;
                                                    throw th;
                                                }
                                            }
                                            InterfaceC0139Bi0 interfaceC0139Bi7 = x7.h;
                                            String str6 = c6252nE.h;
                                            String strValueOf3 = "-";
                                            if (str6.length() == 0) {
                                                str6 = "-";
                                            }
                                            long j2 = c5498kQ1.O;
                                            if (j2 > 0) {
                                                try {
                                                    strValueOf = String.valueOf(j2 - jCurrentTimeMillis);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    sb = sb2;
                                                    c4696hQ2 = c4696hQ8;
                                                    scheduledFutureSchedule = scheduledFutureSchedule;
                                                    z2 = z6;
                                                    q7 = null;
                                                    throw th;
                                                }
                                            } else {
                                                strValueOf = "-";
                                            }
                                            int length2 = bytes.length / 1024;
                                            int i12 = c6252nE.j;
                                            String strValueOf4 = i12 >= 0 ? String.valueOf(i12) : "-";
                                            try {
                                                int i13 = c6252nE.k;
                                                if (i13 >= 0) {
                                                    try {
                                                        strValueOf2 = String.valueOf(i13);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        sb = sb2;
                                                        c4696hQ2 = c4696hQ8;
                                                        z2 = z6;
                                                        scheduledFutureSchedule = scheduledFutureSchedule;
                                                        q7 = null;
                                                        throw th;
                                                    }
                                                } else {
                                                    strValueOf2 = "-";
                                                }
                                                sb = sb2;
                                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                try {
                                                    int i14 = c6252nE.l;
                                                    if (i14 >= 0) {
                                                        try {
                                                            strValueOf3 = String.valueOf(i14);
                                                            String str7 = strValueOf3;
                                                            c4696hQ8 = c4696hQ8;
                                                            try {
                                                                i3 = c6252nE.m;
                                                                if (i3 > 0) {
                                                                    try {
                                                                        str2 = " reasoning_chars=" + i3;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        z2 = z6;
                                                                        gu1F = gu1F;
                                                                        c4696hQ2 = c4696hQ8;
                                                                        q7 = null;
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    str2 = r7;
                                                                }
                                                                if (z6) {
                                                                    str3 = " spec=1";
                                                                } else {
                                                                    str3 = r7;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (c6252nE.i.length() > 0) {
                                                                                    try {
                                                                                        z2 = z6;
                                                                                        try {
                                                                                            String str8 = AbstractC8011tn2.n(c6252nE.i, x7.b) ? "" : " served=" + c6252nE.i;
                                                                                            interfaceC0139Bi7.k("AGENTIC llm provider=" + ((Object) str6) + " ttfb_ms=" + jCurrentTimeMillis2 + " first_text_ms=" + strValueOf + " req_kb=" + length2 + " prompt=" + strValueOf4 + " cached=" + strValueOf2 + " total_ms=" + jCurrentTimeMillis3 + " out=" + str7 + str2 + str3 + str8);
                                                                                            c4696hQ2 = c4696hQ8;
                                                                                            if (c4696hQ2.O) {
                                                                                                try {
                                                                                                } catch (Throwable th6) {
                                                                                                    th = th6;
                                                                                                    scheduledFutureSchedule = scheduledFutureSchedule;
                                                                                                    gu1F = gu1F;
                                                                                                    q7 = null;
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                            AbstractC8254uh3.a(gu1F, null);
                                                                                            if (scheduledFutureSchedule != 0) {
                                                                                                scheduledFutureSchedule.cancel(false);
                                                                                            }
                                                                                            if (interfaceC8062u00U != null) {
                                                                                                interfaceC8062u00U.a();
                                                                                            }
                                                                                            x7.k();
                                                                                            q7 = null;
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            th = th;
                                                                                            gu1F = gu1F;
                                                                                            c4696hQ2 = c4696hQ8;
                                                                                            q7 = null;
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                        z2 = z6;
                                                                                    }
                                                                                } else {
                                                                                    z2 = z6;
                                                                                }
                                                                                AbstractC8254uh3.a(gu1F, null);
                                                                                if (scheduledFutureSchedule != 0) {
                                                                                    scheduledFutureSchedule.cancel(false);
                                                                                }
                                                                                if (interfaceC8062u00U != null) {
                                                                                    interfaceC8062u00U.a();
                                                                                }
                                                                                x7.k();
                                                                                q7 = null;
                                                                            } catch (Exception e2) {
                                                                                e = e2;
                                                                                q7 = null;
                                                                                if (c4696hQ2.O) {
                                                                                    q8 = new P7(sb.toString());
                                                                                    if (scheduledFutureSchedule != null) {
                                                                                        scheduledFutureSchedule.cancel(false);
                                                                                    }
                                                                                    if (interfaceC8062u00U != null) {
                                                                                        interfaceC8062u00U.a();
                                                                                    }
                                                                                } else if (atomicBoolean.get()) {
                                                                                    if (interfaceC4950iN != 0) {
                                                                                        message = e.getMessage();
                                                                                        if (message == null) {
                                                                                            message = e.getClass().getSimpleName();
                                                                                        }
                                                                                        strConcat = "exception: ".concat(message);
                                                                                    } else {
                                                                                        message = e.getMessage();
                                                                                        if (message == null) {
                                                                                            message = e.getClass().getSimpleName();
                                                                                        }
                                                                                        strConcat = "exception: ".concat(message);
                                                                                    }
                                                                                    q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                                                                    if (scheduledFutureSchedule != null) {
                                                                                        scheduledFutureSchedule.cancel(false);
                                                                                    }
                                                                                    if (interfaceC8062u00U != null) {
                                                                                        interfaceC8062u00U.a();
                                                                                    }
                                                                                } else {
                                                                                    if (interfaceC4950iN != 0) {
                                                                                        message = e.getMessage();
                                                                                        if (message == null) {
                                                                                            message = e.getClass().getSimpleName();
                                                                                        }
                                                                                        strConcat = "exception: ".concat(message);
                                                                                    } else {
                                                                                        message = e.getMessage();
                                                                                        if (message == null) {
                                                                                            message = e.getClass().getSimpleName();
                                                                                        }
                                                                                        strConcat = "exception: ".concat(message);
                                                                                    }
                                                                                    q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                                                                    if (scheduledFutureSchedule != null) {
                                                                                        scheduledFutureSchedule.cancel(false);
                                                                                    }
                                                                                    if (interfaceC8062u00U != null) {
                                                                                        interfaceC8062u00U.a();
                                                                                    }
                                                                                }
                                                                                x7.k();
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                scheduledFutureSchedule = scheduledFutureSchedule;
                                                                                if (scheduledFutureSchedule != null) {
                                                                                    scheduledFutureSchedule.cancel(false);
                                                                                }
                                                                                if (interfaceC8062u00U != null) {
                                                                                    interfaceC8062u00U.a();
                                                                                }
                                                                                x7.k();
                                                                                throw th;
                                                                            }
                                                                            q8 = c4696hQ2.O ? new P7(sb.toString()) : x7.a(c6252nE, zF, strC);
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                            scheduledFutureSchedule = scheduledFutureSchedule;
                                                                            gu1F = gu1F;
                                                                            th = th;
                                                                            q7 = null;
                                                                            throw th;
                                                                        }
                                                                        interfaceC0139Bi7.k("AGENTIC llm provider=" + ((Object) str6) + " ttfb_ms=" + jCurrentTimeMillis2 + " first_text_ms=" + strValueOf + " req_kb=" + length2 + " prompt=" + strValueOf4 + " cached=" + strValueOf2 + " total_ms=" + jCurrentTimeMillis3 + " out=" + str7 + str2 + str3 + str8);
                                                                        c4696hQ2 = c4696hQ8;
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        gu1F = gu1F;
                                                                        c4696hQ2 = c4696hQ8;
                                                                        th = th;
                                                                        q7 = null;
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    z2 = z6;
                                                                }
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                z2 = z6;
                                                                gu1F = gu1F;
                                                            }
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            c4696hQ2 = c4696hQ8;
                                                            z2 = z6;
                                                            scheduledFutureSchedule = scheduledFutureSchedule;
                                                            gu1F = gu1F;
                                                            q7 = null;
                                                            throw th;
                                                        }
                                                    } else {
                                                        String str9 = strValueOf3;
                                                        c4696hQ8 = c4696hQ8;
                                                        i3 = c6252nE.m;
                                                        if (i3 > 0) {
                                                            str2 = " reasoning_chars=" + i3;
                                                        } else {
                                                            str2 = r7;
                                                        }
                                                        if (z6) {
                                                            str3 = " spec=1";
                                                        } else {
                                                            str3 = r7;
                                                        }
                                                        if (c6252nE.i.length() > 0) {
                                                            z2 = z6;
                                                            if (AbstractC8011tn2.n(c6252nE.i, x7.b)) {
                                                            }
                                                            interfaceC0139Bi7.k("AGENTIC llm provider=" + ((Object) str6) + " ttfb_ms=" + jCurrentTimeMillis2 + " first_text_ms=" + strValueOf + " req_kb=" + length2 + " prompt=" + strValueOf4 + " cached=" + strValueOf2 + " total_ms=" + jCurrentTimeMillis3 + " out=" + str9 + str2 + str3 + str8);
                                                            c4696hQ2 = c4696hQ8;
                                                            if (c4696hQ2.O) {
                                                            }
                                                            AbstractC8254uh3.a(gu1F, null);
                                                            if (scheduledFutureSchedule != 0) {
                                                                scheduledFutureSchedule.cancel(false);
                                                            }
                                                            if (interfaceC8062u00U != null) {
                                                                interfaceC8062u00U.a();
                                                            }
                                                            x7.k();
                                                            q7 = null;
                                                        } else {
                                                            z2 = z6;
                                                        }
                                                        interfaceC0139Bi7.k("AGENTIC llm provider=" + ((Object) str6) + " ttfb_ms=" + jCurrentTimeMillis2 + " first_text_ms=" + strValueOf + " req_kb=" + length2 + " prompt=" + strValueOf4 + " cached=" + strValueOf2 + " total_ms=" + jCurrentTimeMillis3 + " out=" + str9 + str2 + str3 + str8);
                                                        c4696hQ2 = c4696hQ8;
                                                        if (c4696hQ2.O) {
                                                        }
                                                        AbstractC8254uh3.a(gu1F, null);
                                                        if (scheduledFutureSchedule != 0) {
                                                            scheduledFutureSchedule.cancel(false);
                                                        }
                                                        if (interfaceC8062u00U != null) {
                                                            interfaceC8062u00U.a();
                                                        }
                                                        x7.k();
                                                        q7 = null;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    c4696hQ2 = c4696hQ8;
                                                    z2 = z6;
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                sb = sb2;
                                                c4696hQ2 = c4696hQ8;
                                                z2 = z6;
                                                scheduledFutureSchedule = scheduledFutureSchedule;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                            sb = sb2;
                                            c4696hQ2 = c4696hQ8;
                                            scheduledFutureSchedule = scheduledFutureSchedule;
                                            z2 = z6;
                                        }
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    sb = sb2;
                                    z2 = z6;
                                }
                            }
                            sb = sb2;
                            scheduledFutureSchedule = scheduledFutureSchedule;
                            z2 = z6;
                            c4696hQ2 = c4696hQ8;
                            try {
                                q8 = new Q7(EnumC6297nP0.X, "empty response body", null, 0, null, null, 60);
                                q7 = null;
                                try {
                                    AbstractC8254uh3.a(gu1F, null);
                                    if (scheduledFutureSchedule != null) {
                                        scheduledFutureSchedule.cancel(false);
                                    }
                                    if (interfaceC8062u00U != null) {
                                        interfaceC8062u00U.a();
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    if (c4696hQ2.O) {
                                        q8 = new P7(sb.toString());
                                        if (scheduledFutureSchedule != null) {
                                            scheduledFutureSchedule.cancel(false);
                                        }
                                        if (interfaceC8062u00U != null) {
                                            interfaceC8062u00U.a();
                                        }
                                    } else if (atomicBoolean.get() || !((interfaceC4950iN == 0 || ((C5181jE0) interfaceC4950iN).c()) && sb.length() == 0)) {
                                        if (interfaceC4950iN != 0 || ((C5181jE0) interfaceC4950iN).c()) {
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                            strConcat = "exception: ".concat(message);
                                        } else {
                                            strConcat = "cancelled";
                                        }
                                        q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                        if (scheduledFutureSchedule != null) {
                                            scheduledFutureSchedule.cancel(false);
                                        }
                                        if (interfaceC8062u00U != null) {
                                            interfaceC8062u00U.a();
                                        }
                                    } else {
                                        q8 = (S7) c8864x.a();
                                        if (scheduledFutureSchedule != null) {
                                            scheduledFutureSchedule.cancel(false);
                                        }
                                        if (interfaceC8062u00U != null) {
                                            interfaceC8062u00U.a();
                                        }
                                    }
                                }
                                x7.k();
                            } catch (Throwable th19) {
                                th = th19;
                                q7 = null;
                                th = th;
                                throw th;
                            }
                        } else {
                            if (scheduledFutureSchedule != null) {
                                try {
                                    scheduledFutureSchedule.cancel(false);
                                } catch (Throwable th20) {
                                    th = th20;
                                    sb = sb2;
                                    z2 = z6;
                                    c4696hQ2 = c4696hQ8;
                                    q7 = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th21) {
                                        AbstractC8254uh3.a(gu1F, th);
                                        throw th21;
                                    }
                                }
                            }
                            try {
                                Integer numValueOf2 = Integer.valueOf(gu1F.R);
                                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                                String strP0 = AbstractC5868ln2.p0(2000, strY != null ? strY : "");
                                String strD3 = gu1F.T.d("X-Maya-Relay");
                                if (strD3 == null) {
                                    strD3 = null;
                                }
                                q8 = (S7) w7.i(numValueOf2, strP0, Boolean.valueOf(AbstractC2894ag3.b(strD3, "1")));
                                q7 = null;
                                try {
                                    AbstractC8254uh3.a(gu1F, null);
                                    if (scheduledFutureSchedule != null) {
                                        scheduledFutureSchedule.cancel(false);
                                    }
                                    if (interfaceC8062u00U != null) {
                                        interfaceC8062u00U.a();
                                    }
                                    x7.k();
                                    z2 = z6;
                                } catch (Exception e4) {
                                    e = e4;
                                    sb = sb2;
                                    scheduledFutureSchedule = scheduledFutureSchedule;
                                    z2 = z6;
                                    c4696hQ2 = c4696hQ8;
                                    try {
                                        if (c4696hQ2.O) {
                                            q8 = new P7(sb.toString());
                                            if (scheduledFutureSchedule != null) {
                                                scheduledFutureSchedule.cancel(false);
                                            }
                                            if (interfaceC8062u00U != null) {
                                                interfaceC8062u00U.a();
                                            }
                                        } else if (atomicBoolean.get()) {
                                            if (interfaceC4950iN != 0) {
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                strConcat = "exception: ".concat(message);
                                            } else {
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                strConcat = "exception: ".concat(message);
                                            }
                                            q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                            if (scheduledFutureSchedule != null) {
                                                scheduledFutureSchedule.cancel(false);
                                            }
                                            if (interfaceC8062u00U != null) {
                                                interfaceC8062u00U.a();
                                            }
                                        } else {
                                            if (interfaceC4950iN != 0) {
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                strConcat = "exception: ".concat(message);
                                            } else {
                                                message = e.getMessage();
                                                if (message == null) {
                                                    message = e.getClass().getSimpleName();
                                                }
                                                strConcat = "exception: ".concat(message);
                                            }
                                            q8 = new Q7(EnumC6297nP0.X, strConcat, sb.toString(), 0, null, null, 56);
                                            if (scheduledFutureSchedule != null) {
                                                scheduledFutureSchedule.cancel(false);
                                            }
                                            if (interfaceC8062u00U != null) {
                                                interfaceC8062u00U.a();
                                            }
                                        }
                                        x7.k();
                                    } catch (Throwable th22) {
                                        th = th22;
                                        if (scheduledFutureSchedule != null) {
                                            scheduledFutureSchedule.cancel(false);
                                        }
                                        if (interfaceC8062u00U != null) {
                                            interfaceC8062u00U.a();
                                        }
                                        x7.k();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th23) {
                                q7 = null;
                                th = th23;
                                sb = sb2;
                                scheduledFutureSchedule = scheduledFutureSchedule;
                                z2 = z6;
                                c4696hQ2 = c4696hQ8;
                                throw th;
                            }
                        }
                        if (q8 != null) {
                            if (!c4696hQ6.O) {
                                return q8;
                            }
                            Q7 q9 = q8 instanceof Q7 ? (Q7) q8 : q7;
                            if (q9 != null && q9.a != EnumC6297nP0.Z) {
                                if (q9.d != 0) {
                                    return q8;
                                }
                                x7.o.f = false;
                                return q8;
                            }
                            x7.o.e = 2048;
                            x7.h.k("AGENTIC llm output cap: the refusal went away at 2048 - kept for " + x7.b);
                            return q8;
                        }
                        i6 = i10 + 1;
                        c4696hQ4 = c4696hQ6;
                        z3 = true;
                        i5 = i11;
                        interfaceC0139Bi5 = interfaceC0139Bi6;
                        z4 = z2;
                    } catch (Throwable th24) {
                        th = th24;
                        sb = sb2;
                        scheduledFutureSchedule = scheduledFutureSchedule;
                        z2 = z6;
                        c4696hQ2 = c4696hQ8;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sb = sb2;
                    z2 = z6;
                    c4696hQ2 = c4696hQ8;
                }
            } catch (Throwable th25) {
                th = th25;
                scheduledFutureSchedule = scheduledFutureSchedule;
            }
        }
        return new Q7(EnumC6297nP0.a0, "the server kept rejecting the request shape", null, 0, null, null, 60);
    }

    public final S7 a(C6252nE c6252nE, boolean z, String str) {
        C5984mE c5984mE;
        String string = c6252nE.d.toString();
        C5911ly1 c5911ly1 = c6252nE.g;
        if (c5911ly1 != null) {
            int iIntValue = ((Number) c5911ly1.O).intValue();
            String str2 = (String) c5911ly1.P;
            LQ1 lq1 = EnumC6297nP0.O;
            return new Q7(AbstractC2734a52.a(iIntValue, str2), AbstractC6079mb1.c(iIntValue, "stream error ", ": ", AbstractC5868ln2.p0(160, str2)), string, iIntValue, AbstractC5868ln2.p0(600, str2), null, 32);
        }
        boolean zB = AbstractC2894ag3.b(c6252nE.e, "length");
        TreeMap treeMap = c6252nE.c;
        int i = (zB && (treeMap.isEmpty() ^ true)) ? (Integer) treeMap.lastKey() : -1;
        Set<Map.Entry> setEntrySet = treeMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Integer num = (Integer) entry.getKey();
            C5716lE c5716lE = (C5716lE) entry.getValue();
            if (c5716lE.c.length() == 0) {
                c5984mE = null;
            } else {
                String str3 = c5716lE.a;
                if (str3.length() == 0) {
                    str3 = "call_" + num;
                }
                String string2 = c5716lE.c.toString();
                String string3 = c5716lE.d.toString();
                if (AbstractC8011tn2.o(string3)) {
                    string3 = AbstractC2894ag3.b(num, i) ? "" : "{}";
                }
                c5984mE = new C5984mE(str3, string2, string3, c5716lE.b);
            }
            if (c5984mE != null) {
                arrayList.add(c5984mE);
            }
        }
        if (AbstractC2894ag3.b(c6252nE.e, "length")) {
            String str4 = !arrayList.isEmpty() ? "tool_call" : AbstractC8011tn2.o(string) ^ true ? "text" : "nothing";
            int length = string.length();
            int size = arrayList.size();
            StringBuilder sbN = AbstractC0094Ax.n("AGENTIC llm reply cut at the output ceiling kind=", str4, " ", str, " free=");
            sbN.append(this.d);
            sbN.append(" model=");
            NK.i(length, this.b, " chars=", " calls=", sbN);
            sbN.append(size);
            this.h.k(sbN.toString());
        }
        if (!c6252nE.f && c6252nE.e.length() <= 0 && !z) {
            return new Q7(EnumC6297nP0.X, "stream cut mid-reply", string, 0, null, null, 56);
        }
        if (!AbstractC8011tn2.o(string) || !arrayList.isEmpty()) {
            return new R7(string, arrayList, c6252nE.e, c6252nE.i);
        }
        EnumC6297nP0 enumC6297nP0 = EnumC6297nP0.Z;
        String str5 = c6252nE.e;
        if (str5.length() == 0) {
            str5 = "none";
        }
        return new Q7(enumC6297nP0, "no words and no tool call (finish=" + ((Object) str5) + ")", null, 0, null, null, 60);
    }

    public final boolean b() {
        return this.e != null;
    }

    public final Q7 e(Bb3 bb3) {
        EnumC6297nP0 enumC6297nP0;
        this.h.k(AbstractC6079mb1.e("AGENTIC plan no bearer: ", bb3.i(), i(bb3)));
        if (bb3 instanceof DE1 ? true : bb3 instanceof EE1) {
            enumC6297nP0 = EnumC6297nP0.b0;
        } else {
            if (bb3.equals(AE1.e) ? true : bb3 instanceof CE1) {
                enumC6297nP0 = EnumC6297nP0.d0;
            } else {
                if (bb3.equals(AE1.h) ? true : bb3 instanceof FE1 ? true : bb3 instanceof HE1 ? true : bb3.equals(AE1.g) ? true : bb3.equals(AE1.d)) {
                    enumC6297nP0 = EnumC6297nP0.e0;
                } else if (bb3 instanceof BE1) {
                    enumC6297nP0 = EnumC6297nP0.f0;
                } else {
                    if (!(bb3 instanceof IE1 ? true : bb3 instanceof GE1 ? true : bb3.equals(AE1.f) ? true : bb3.equals(AE1.c))) {
                        throw new C6288nN();
                    }
                    enumC6297nP0 = EnumC6297nP0.X;
                }
            }
        }
        return new Q7(enumC6297nP0, AbstractC6079mb1.e("plan: no bearer (", bb3.i(), ")"), null, 0, null, bb3, 28);
    }

    public final JSONObject f() {
        if (!this.k || this.c || this.o.a) {
            return null;
        }
        return new JSONObject().put("enabled", false);
    }

    public final JSONObject g() {
        if (!this.m || this.c || this.o.a) {
            return null;
        }
        return AbstractC0094Ax.p("type", "disabled");
    }

    public final LT1 h(byte[] bArr, boolean z, String str, boolean z2) {
        KT1 kt1 = new KT1();
        kt1.f(this.j);
        kt1.c.g("Authorization", "Bearer " + str);
        kt1.c.g("Content-Type", "application/json");
        if (z) {
            kt1.c.g("Accept", "text/event-stream");
        }
        if (this.k) {
            kt1.c.g("HTTP-Referer", "https://getmaya.online");
            kt1.c.g("X-Title", "Maya Android");
        }
        for (Map.Entry entry : this.f.entrySet()) {
            kt1.c((String) entry.getKey(), (String) entry.getValue());
        }
        if (z2 && z && this.e != null) {
            kt1.c.g("X-Maya-Speculative", "1");
        }
        int length = bArr.length;
        AbstractC5471kJ2.c(bArr.length, 0, length);
        kt1.d("POST", new NT1(r, length, bArr, 0));
        return kt1.a();
    }

    public final void k() {
        String str = this.n;
        if (str.length() > 0) {
            t.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
