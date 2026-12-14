package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Yt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2575Yt1 implements InterfaceC8130uE2 {
    public static final C0432Ed1 u;
    public static final C3208br2 v;
    public final String a;
    public final String b;
    public final List c;
    public final C3816e8 d;
    public final InterfaceC7594sE2 e;
    public final InterfaceC0139Bi0 f;
    public final C4273fq1 g;
    public final InterfaceC0035Ai0 h;
    public final String i;
    public final HJ2 j;
    public ByteArrayOutputStream k;
    public boolean l;
    public long m;
    public volatile ExecutorService n;
    public volatile ExecutorService o;
    public volatile C4420gO1 p;
    public volatile boolean q;
    public volatile boolean r;
    public int s;
    public volatile boolean t;

    static {
        Pattern pattern = C0432Ed1.d;
        u = AbstractC2983b13.b("application/json; charset=utf-8");
        v = new C3208br2(EZ0.p0);
    }

    public C2575Yt1(String str, String str2, String str3, List list, C3816e8 c3816e8, InterfaceC7594sE2 interfaceC7594sE2) {
        C6724p01 c6724p01 = C6724p01.p0;
        C4273fq1 c4273fq1 = (C4273fq1) v.getValue();
        C2471Xt1 c2471Xt1 = C2471Xt1.W;
        this.a = str;
        this.b = str3;
        this.c = list;
        this.d = c3816e8;
        this.e = interfaceC7594sE2;
        this.f = c6724p01;
        this.g = c4273fq1;
        this.h = c2471Xt1;
        this.i = AbstractC3708dj.j(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str2).toString(), '/'), "/chat/completions");
        this.j = new HJ2(null, 31);
        this.k = new ByteArrayOutputStream();
        this.n = Executors.newSingleThreadExecutor(new GQ("openrouter-ears", 2));
        this.o = Executors.newSingleThreadExecutor(new GQ("openrouter-ears-signal", 2));
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean a() {
        return this.t;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean b(byte[] bArr) throws IOException {
        if (!this.t || this.q) {
            return false;
        }
        AbstractC3424cf3 abstractC3424cf3B = this.j.b(bArr);
        if (!abstractC3424cf3B.equals(EJ2.a)) {
            if (abstractC3424cf3B instanceof FJ2) {
                this.k = new ByteArrayOutputStream();
                Iterator it = ((FJ2) abstractC3424cf3B).a.iterator();
                while (it.hasNext()) {
                    this.k.write((byte[]) it.next());
                }
                this.l = false;
            } else {
                try {
                    if (abstractC3424cf3B instanceof DJ2) {
                        DJ2 dj2 = (DJ2) abstractC3424cf3B;
                        this.k.write(dj2.a);
                        if (dj2.b >= 350) {
                            long jLongValue = ((Number) this.h.a()).longValue();
                            if (!this.l || jLongValue - this.m >= 200) {
                                this.l = true;
                                this.m = jLongValue;
                                this.o.execute(new RunnableC2263Vt1(this, 2));
                            }
                        }
                    } else if (abstractC3424cf3B instanceof CJ2) {
                        CJ2 cj2 = (CJ2) abstractC3424cf3B;
                        this.k.write(cj2.a);
                        final byte[] byteArray = this.k.toByteArray();
                        this.k = new ByteArrayOutputStream();
                        final long j = cj2.b;
                        if (j >= 250) {
                            final boolean z = cj2.c;
                            final long jLongValue2 = ((Number) this.h.a()).longValue();
                            this.n.execute(new Runnable() { // from class: Wt1
                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Code duplicated, block: B:120:0x02e2  */
                                /* JADX WARN: Code duplicated, block: B:124:0x0346  */
                                /* JADX WARN: Code duplicated, block: B:125:0x034d  */
                                /* JADX WARN: Code duplicated, block: B:127:0x0385  */
                                /* JADX WARN: Code duplicated, block: B:129:0x0389 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:143:0x03cb  */
                                /* JADX WARN: Code duplicated, block: B:145:0x03d1  */
                                /* JADX WARN: Code duplicated, block: B:147:0x03d4  */
                                /* JADX WARN: Code duplicated, block: B:148:0x03d6  */
                                /* JADX WARN: Code duplicated, block: B:149:0x03d8  */
                                /* JADX WARN: Code duplicated, block: B:151:0x03db  */
                                /* JADX WARN: Code duplicated, block: B:152:0x03dd  */
                                /* JADX WARN: Code duplicated, block: B:153:0x03de A[DONT_INVERT, PHI: r3
  0x03de: PHI (r3v13 int) = (r3v12 int), (r3v14 int), (r3v16 int), (r3v17 int), (r3v19 int) binds: [B:142:0x03c8, B:152:0x03dd, B:151:0x03db, B:148:0x03d6, B:147:0x03d4] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:154:0x03e0  */
                                /* JADX WARN: Code duplicated, block: B:185:0x03ff A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:186:0x02f5 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:187:0x03ba A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:188:0x03bc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:53:0x021d  */
                                /* JADX WARN: Code duplicated, block: B:71:0x0276  */
                                /* JADX WARN: Instruction removed from duplicated block: B:125:0x034d, please report this as an issue */
                                /* JADX WARN: Instruction removed from duplicated block: B:154:0x03e0, please report this as an issue */
                                /* JADX WARN: Type inference failed for: r9v16 */
                                /* JADX WARN: Type inference failed for: r9v17, types: [gO1, java.lang.Throwable] */
                                /* JADX WARN: Type inference failed for: r9v19 */
                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    C2575Yt1 c2575Yt1;
                                    String strA;
                                    String simpleName;
                                    int i;
                                    long jLongValue3;
                                    int i2;
                                    int i3;
                                    int i4;
                                    Object nu1;
                                    String str;
                                    ?? r9;
                                    C2575Yt1 c2575Yt2 = this.O;
                                    byte[] bArr2 = byteArray;
                                    long j2 = j;
                                    boolean z2 = z;
                                    long j3 = jLongValue2;
                                    if (c2575Yt2.q || c2575Yt2.r) {
                                        return;
                                    }
                                    Base64.Encoder encoder = Base64.getEncoder();
                                    List list = AbstractC2159Ut1.a;
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr2.length + 44);
                                    Charset charset = SD.b;
                                    byteArrayOutputStream.write("RIFF".getBytes(charset));
                                    AbstractC2159Ut1.b(byteArrayOutputStream, bArr2.length + 36);
                                    byteArrayOutputStream.write("WAVE".getBytes(charset));
                                    byteArrayOutputStream.write("fmt ".getBytes(charset));
                                    AbstractC2159Ut1.b(byteArrayOutputStream, 16);
                                    AbstractC2159Ut1.c(byteArrayOutputStream, 1);
                                    AbstractC2159Ut1.c(byteArrayOutputStream, 1);
                                    AbstractC2159Ut1.b(byteArrayOutputStream, 16000);
                                    AbstractC2159Ut1.b(byteArrayOutputStream, 32000);
                                    AbstractC2159Ut1.c(byteArrayOutputStream, 2);
                                    AbstractC2159Ut1.c(byteArrayOutputStream, 16);
                                    byteArrayOutputStream.write("data".getBytes(charset));
                                    AbstractC2159Ut1.b(byteArrayOutputStream, bArr2.length);
                                    byteArrayOutputStream.write(bArr2);
                                    String strEncodeToString = encoder.encodeToString(byteArrayOutputStream.toByteArray());
                                    String str2 = c2575Yt2.b;
                                    List list2 = c2575Yt2.c;
                                    C3816e8 c3816e8 = c2575Yt2.d;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("model", str2);
                                    jSONObject.put("temperature", 0);
                                    jSONObject.put("max_tokens", 400);
                                    boolean z3 = z2;
                                    JSONArray jSONArrayPut = new JSONArray().put(AbstractC0094Ax.p("role", "system").put("content", c3816e8.b("sttSystem")));
                                    JSONObject jSONObjectP = AbstractC0094Ax.p("role", "user");
                                    JSONArray jSONArray = new JSONArray();
                                    long j4 = j2;
                                    JSONObject jSONObjectP2 = AbstractC0094Ax.p("type", "text");
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : list2) {
                                        if (!AbstractC8011tn2.o((String) obj)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 3), ", ", null, null, null, 62);
                                    jSONObject.put("messages", jSONArrayPut.put(jSONObjectP.put("content", jSONArray.put(jSONObjectP2.put("text", strQ.length() == 0 ? c3816e8.b("sttAsk") : c3816e8.a("sttAskHint", new C5911ly1("languages", strQ)))).put(AbstractC0094Ax.p("type", "input_audio").put("input_audio", AbstractC0094Ax.A("data", strEncodeToString, "format", "wav"))))));
                                    String string = jSONObject.toString();
                                    int i5 = 0;
                                    for (int i6 = 2; i5 < i6; i6 = 2) {
                                        long jLongValue4 = ((Number) c2575Yt2.h.a()).longValue();
                                        try {
                                            KT1 kt1 = new KT1();
                                            kt1.f(c2575Yt2.i);
                                            kt1.c.g("Authorization", "Bearer " + c2575Yt2.a);
                                            C0432Ed1 c0432Ed1D = C2575Yt1.u;
                                            try {
                                                Charset charset2 = SD.a;
                                                if (c0432Ed1D != null) {
                                                    Charset charsetA = c0432Ed1D.a(null);
                                                    if (charsetA == null) {
                                                        Pattern pattern = C0432Ed1.d;
                                                        c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                                                    } else {
                                                        charset2 = charsetA;
                                                    }
                                                }
                                                byte[] bytes = string.getBytes(charset2);
                                                int length = bytes.length;
                                                C2575Yt1 c2575Yt3 = c2575Yt2;
                                                C0432Ed1 c0432Ed1 = c0432Ed1D;
                                                try {
                                                    AbstractC5471kJ2.c(bytes.length, 0, length);
                                                    kt1.d("POST", new NT1(c0432Ed1, length, bytes, 0));
                                                    c2575Yt1 = c2575Yt3;
                                                    try {
                                                        try {
                                                            C4420gO1 c4420gO1B = c2575Yt1.g.b(kt1.a());
                                                            c2575Yt1.p = c4420gO1B;
                                                            GU1 gu1F = c4420gO1B.f();
                                                            try {
                                                                C6026mO1 c6026mO1 = gu1F.U;
                                                                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                                                                if (strY == null) {
                                                                    strY = "";
                                                                }
                                                                int i7 = 5;
                                                                try {
                                                                    if (gu1F.c()) {
                                                                        try {
                                                                            nu1 = new JSONObject(strY);
                                                                        } catch (Throwable th) {
                                                                            nu1 = new NU1(th);
                                                                        }
                                                                        if (nu1 instanceof NU1) {
                                                                            nu1 = null;
                                                                        }
                                                                        JSONObject jSONObject2 = (JSONObject) nu1;
                                                                        if (jSONObject2 != null) {
                                                                            List list3 = AbstractC2159Ut1.a;
                                                                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("error");
                                                                            if (jSONObjectOptJSONObject != null) {
                                                                                String strOptString = jSONObjectOptJSONObject.optString("message");
                                                                                str = strOptString.length() == 0 ? "error " + jSONObjectOptJSONObject.optInt("code") : strOptString;
                                                                            } else {
                                                                                str = null;
                                                                            }
                                                                        } else {
                                                                            str = null;
                                                                        }
                                                                        if (jSONObject2 != null) {
                                                                            if (str != null) {
                                                                                simpleName = AbstractC5868ln2.p0(80, str);
                                                                            } else {
                                                                                strA = AbstractC2159Ut1.a(jSONObject2);
                                                                                simpleName = "";
                                                                                r9 = 0;
                                                                                i = 0;
                                                                            }
                                                                            AbstractC8254uh3.a(gu1F, r9);
                                                                            c2575Yt1.p = r9;
                                                                            if (c2575Yt1.q) {
                                                                                return;
                                                                            }
                                                                            jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                                            if (i == 0) {
                                                                                c2575Yt1.s = 0;
                                                                                InterfaceC0139Bi0 interfaceC0139Bi0 = c2575Yt1.f;
                                                                                int length2 = bArr2.length / 32;
                                                                                int length3 = strA.length();
                                                                                StringBuilder sb = new StringBuilder("STT openrouter clip_ms=");
                                                                                sb.append(length2);
                                                                                sb.append(" speech_ms=");
                                                                                sb.append(j4);
                                                                                sb.append(" cut=");
                                                                                sb.append(z3);
                                                                                sb.append(" chars=");
                                                                                sb.append(length3);
                                                                                PU1.h(sb, " ms=", jLongValue3, " waited_ms=");
                                                                                sb.append(jLongValue4 - j3);
                                                                                sb.append(" try=");
                                                                                sb.append(i5 + 1);
                                                                                interfaceC0139Bi0.k(sb.toString());
                                                                                if (strA.length() > 0) {
                                                                                    c2575Yt1.e.h(strA);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            boolean z4 = z3;
                                                                            long j5 = j4;
                                                                            int i8 = i5 + 1;
                                                                            String str3 = string;
                                                                            c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i8);
                                                                            if (i != 1) {
                                                                                i2 = 2;
                                                                                i3 = 4;
                                                                                if (i == 2 && i != 4 && i5 == 0 && ((Number) c2575Yt1.h.a()).longValue() - j3 < 6000) {
                                                                                    try {
                                                                                        Thread.sleep(700L);
                                                                                    } catch (Throwable unused) {
                                                                                    }
                                                                                    if (c2575Yt1.q) {
                                                                                        return;
                                                                                    }
                                                                                    j4 = j5;
                                                                                    i5 = i8;
                                                                                    string = str3;
                                                                                    z3 = z4;
                                                                                    c2575Yt2 = c2575Yt1;
                                                                                }
                                                                            } else {
                                                                                i2 = 2;
                                                                                i3 = 4;
                                                                            }
                                                                            i4 = c2575Yt1.s + 1;
                                                                            c2575Yt1.s = i4;
                                                                            List list4 = AbstractC2159Ut1.a;
                                                                            switch (AbstractC0094Ax.C(i)) {
                                                                                case 0:
                                                                                case 3:
                                                                                    if (i2 != 0) {
                                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                case 1:
                                                                                    i2 = 3;
                                                                                    if (i2 != 0) {
                                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                case 2:
                                                                                case 4:
                                                                                    if (i4 >= 3) {
                                                                                        i2 = 1;
                                                                                    } else {
                                                                                        i2 = 0;
                                                                                    }
                                                                                    if (i2 != 0) {
                                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                case 5:
                                                                                case 6:
                                                                                    if (i4 >= 3) {
                                                                                        i2 = i3;
                                                                                    } else {
                                                                                        i2 = 0;
                                                                                    }
                                                                                    if (i2 != 0) {
                                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                default:
                                                                                    throw new C6288nN();
                                                                            }
                                                                        }
                                                                        simpleName = "reply was not json";
                                                                    } else {
                                                                        List list5 = AbstractC2159Ut1.a;
                                                                        int i9 = gu1F.R;
                                                                        if (i9 == 415 || i9 == 422) {
                                                                            i7 = 4;
                                                                        } else if (i9 != 429) {
                                                                            switch (i9) {
                                                                                case 400:
                                                                                case 404:
                                                                                    i7 = 4;
                                                                                    break;
                                                                                case 401:
                                                                                case 403:
                                                                                    i7 = 1;
                                                                                    break;
                                                                                case 402:
                                                                                    i7 = 2;
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            i7 = 3;
                                                                        }
                                                                        simpleName = "http " + i9;
                                                                    }
                                                                    AbstractC8254uh3.a(gu1F, r9);
                                                                    c2575Yt1.p = r9;
                                                                } catch (InterruptedIOException e) {
                                                                    e = e;
                                                                    simpleName = e.getClass().getSimpleName();
                                                                    c2575Yt1.p = null;
                                                                    i = 6;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    simpleName = e.getClass().getSimpleName();
                                                                    c2575Yt1.p = null;
                                                                    i = 7;
                                                                }
                                                                i = i7;
                                                                strA = "";
                                                                r9 = 0;
                                                                if (c2575Yt1.q) {
                                                                    return;
                                                                }
                                                                jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                                if (i == 0) {
                                                                    c2575Yt1.s = 0;
                                                                    InterfaceC0139Bi0 interfaceC0139Bi1 = c2575Yt1.f;
                                                                    int length4 = bArr2.length / 32;
                                                                    int length5 = strA.length();
                                                                    StringBuilder sb2 = new StringBuilder("STT openrouter clip_ms=");
                                                                    sb2.append(length4);
                                                                    sb2.append(" speech_ms=");
                                                                    sb2.append(j4);
                                                                    sb2.append(" cut=");
                                                                    sb2.append(z3);
                                                                    sb2.append(" chars=");
                                                                    sb2.append(length5);
                                                                    PU1.h(sb2, " ms=", jLongValue3, " waited_ms=");
                                                                    sb2.append(jLongValue4 - j3);
                                                                    sb2.append(" try=");
                                                                    sb2.append(i5 + 1);
                                                                    interfaceC0139Bi1.k(sb2.toString());
                                                                    if (strA.length() > 0) {
                                                                        c2575Yt1.e.h(strA);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                boolean z5 = z3;
                                                                long j6 = j4;
                                                                int i10 = i5 + 1;
                                                                String str4 = string;
                                                                c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i10);
                                                                if (i != 1) {
                                                                    i2 = 2;
                                                                    i3 = 4;
                                                                    if (i == 2) {
                                                                    }
                                                                } else {
                                                                    i2 = 2;
                                                                    i3 = 4;
                                                                }
                                                                i4 = c2575Yt1.s + 1;
                                                                c2575Yt1.s = i4;
                                                                List list6 = AbstractC2159Ut1.a;
                                                                switch (AbstractC0094Ax.C(i)) {
                                                                    case 0:
                                                                    case 3:
                                                                        if (i2 != 0) {
                                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    case 1:
                                                                        i2 = 3;
                                                                        if (i2 != 0) {
                                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    case 2:
                                                                    case 4:
                                                                        if (i4 >= 3) {
                                                                            i2 = 1;
                                                                        } else {
                                                                            i2 = 0;
                                                                        }
                                                                        if (i2 != 0) {
                                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    case 5:
                                                                    case 6:
                                                                        if (i4 >= 3) {
                                                                            i2 = i3;
                                                                        } else {
                                                                            i2 = 0;
                                                                        }
                                                                        if (i2 != 0) {
                                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                            return;
                                                                        }
                                                                        return;
                                                                    default:
                                                                        throw new C6288nN();
                                                                }
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    AbstractC8254uh3.a(gu1F, th2);
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (InterruptedIOException e3) {
                                                            e = e3;
                                                            strA = "";
                                                            simpleName = e.getClass().getSimpleName();
                                                            c2575Yt1.p = null;
                                                            i = 6;
                                                            if (c2575Yt1.q) {
                                                                return;
                                                            }
                                                            jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                            if (i == 0) {
                                                                c2575Yt1.s = 0;
                                                                InterfaceC0139Bi0 interfaceC0139Bi2 = c2575Yt1.f;
                                                                int length6 = bArr2.length / 32;
                                                                int length7 = strA.length();
                                                                StringBuilder sb3 = new StringBuilder("STT openrouter clip_ms=");
                                                                sb3.append(length6);
                                                                sb3.append(" speech_ms=");
                                                                sb3.append(j4);
                                                                sb3.append(" cut=");
                                                                sb3.append(z3);
                                                                sb3.append(" chars=");
                                                                sb3.append(length7);
                                                                PU1.h(sb3, " ms=", jLongValue3, " waited_ms=");
                                                                sb3.append(jLongValue4 - j3);
                                                                sb3.append(" try=");
                                                                sb3.append(i5 + 1);
                                                                interfaceC0139Bi2.k(sb3.toString());
                                                                if (strA.length() > 0) {
                                                                    c2575Yt1.e.h(strA);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            boolean z6 = z3;
                                                            long j7 = j4;
                                                            int i11 = i5 + 1;
                                                            String str5 = string;
                                                            c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i11);
                                                            if (i != 1) {
                                                                i2 = 2;
                                                                i3 = 4;
                                                                if (i == 2) {
                                                                }
                                                            } else {
                                                                i2 = 2;
                                                                i3 = 4;
                                                            }
                                                            i4 = c2575Yt1.s + 1;
                                                            c2575Yt1.s = i4;
                                                            List list7 = AbstractC2159Ut1.a;
                                                            switch (AbstractC0094Ax.C(i)) {
                                                                case 0:
                                                                case 3:
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 1:
                                                                    i2 = 3;
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 2:
                                                                case 4:
                                                                    if (i4 >= 3) {
                                                                        i2 = 1;
                                                                    } else {
                                                                        i2 = 0;
                                                                    }
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 5:
                                                                case 6:
                                                                    if (i4 >= 3) {
                                                                        i2 = i3;
                                                                    } else {
                                                                        i2 = 0;
                                                                    }
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                default:
                                                                    throw new C6288nN();
                                                            }
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            strA = "";
                                                            simpleName = e.getClass().getSimpleName();
                                                            c2575Yt1.p = null;
                                                            i = 7;
                                                            if (c2575Yt1.q) {
                                                                return;
                                                            }
                                                            jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                            if (i == 0) {
                                                                c2575Yt1.s = 0;
                                                                InterfaceC0139Bi0 interfaceC0139Bi3 = c2575Yt1.f;
                                                                int length8 = bArr2.length / 32;
                                                                int length9 = strA.length();
                                                                StringBuilder sb4 = new StringBuilder("STT openrouter clip_ms=");
                                                                sb4.append(length8);
                                                                sb4.append(" speech_ms=");
                                                                sb4.append(j4);
                                                                sb4.append(" cut=");
                                                                sb4.append(z3);
                                                                sb4.append(" chars=");
                                                                sb4.append(length9);
                                                                PU1.h(sb4, " ms=", jLongValue3, " waited_ms=");
                                                                sb4.append(jLongValue4 - j3);
                                                                sb4.append(" try=");
                                                                sb4.append(i5 + 1);
                                                                interfaceC0139Bi3.k(sb4.toString());
                                                                if (strA.length() > 0) {
                                                                    c2575Yt1.e.h(strA);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            boolean z7 = z3;
                                                            long j8 = j4;
                                                            int i12 = i5 + 1;
                                                            String str6 = string;
                                                            c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i12);
                                                            if (i != 1) {
                                                                i2 = 2;
                                                                i3 = 4;
                                                                if (i == 2) {
                                                                }
                                                            } else {
                                                                i2 = 2;
                                                                i3 = 4;
                                                            }
                                                            i4 = c2575Yt1.s + 1;
                                                            c2575Yt1.s = i4;
                                                            List list8 = AbstractC2159Ut1.a;
                                                            switch (AbstractC0094Ax.C(i)) {
                                                                case 0:
                                                                case 3:
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 1:
                                                                    i2 = 3;
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 2:
                                                                case 4:
                                                                    if (i4 >= 3) {
                                                                        i2 = 1;
                                                                    } else {
                                                                        i2 = 0;
                                                                    }
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                case 5:
                                                                case 6:
                                                                    if (i4 >= 3) {
                                                                        i2 = i3;
                                                                    } else {
                                                                        i2 = 0;
                                                                    }
                                                                    if (i2 != 0) {
                                                                        c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                                        return;
                                                                    }
                                                                    return;
                                                                default:
                                                                    throw new C6288nN();
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        c2575Yt1.p = null;
                                                        throw th;
                                                    }
                                                } catch (InterruptedIOException e5) {
                                                    e = e5;
                                                    c2575Yt1 = c2575Yt3;
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    c2575Yt1 = c2575Yt3;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    c2575Yt1 = c2575Yt3;
                                                }
                                            } catch (InterruptedIOException e7) {
                                                e = e7;
                                                c2575Yt1 = c2575Yt2;
                                                strA = "";
                                                simpleName = e.getClass().getSimpleName();
                                                c2575Yt1.p = null;
                                                i = 6;
                                                if (c2575Yt1.q) {
                                                    return;
                                                }
                                                jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                if (i == 0) {
                                                    c2575Yt1.s = 0;
                                                    InterfaceC0139Bi0 interfaceC0139Bi4 = c2575Yt1.f;
                                                    int length10 = bArr2.length / 32;
                                                    int length11 = strA.length();
                                                    StringBuilder sb5 = new StringBuilder("STT openrouter clip_ms=");
                                                    sb5.append(length10);
                                                    sb5.append(" speech_ms=");
                                                    sb5.append(j4);
                                                    sb5.append(" cut=");
                                                    sb5.append(z3);
                                                    sb5.append(" chars=");
                                                    sb5.append(length11);
                                                    PU1.h(sb5, " ms=", jLongValue3, " waited_ms=");
                                                    sb5.append(jLongValue4 - j3);
                                                    sb5.append(" try=");
                                                    sb5.append(i5 + 1);
                                                    interfaceC0139Bi4.k(sb5.toString());
                                                    if (strA.length() > 0) {
                                                        c2575Yt1.e.h(strA);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                boolean z8 = z3;
                                                long j9 = j4;
                                                int i13 = i5 + 1;
                                                String str7 = string;
                                                c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i13);
                                                if (i != 1) {
                                                    i2 = 2;
                                                    i3 = 4;
                                                    if (i == 2) {
                                                    }
                                                } else {
                                                    i2 = 2;
                                                    i3 = 4;
                                                }
                                                i4 = c2575Yt1.s + 1;
                                                c2575Yt1.s = i4;
                                                List list9 = AbstractC2159Ut1.a;
                                                switch (AbstractC0094Ax.C(i)) {
                                                    case 0:
                                                    case 3:
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 1:
                                                        i2 = 3;
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 2:
                                                    case 4:
                                                        if (i4 >= 3) {
                                                            i2 = 1;
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 5:
                                                    case 6:
                                                        if (i4 >= 3) {
                                                            i2 = i3;
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        throw new C6288nN();
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                c2575Yt1 = c2575Yt2;
                                                strA = "";
                                                simpleName = e.getClass().getSimpleName();
                                                c2575Yt1.p = null;
                                                i = 7;
                                                if (c2575Yt1.q) {
                                                    return;
                                                }
                                                jLongValue3 = ((Number) c2575Yt1.h.a()).longValue() - jLongValue4;
                                                if (i == 0) {
                                                    c2575Yt1.s = 0;
                                                    InterfaceC0139Bi0 interfaceC0139Bi5 = c2575Yt1.f;
                                                    int length12 = bArr2.length / 32;
                                                    int length13 = strA.length();
                                                    StringBuilder sb6 = new StringBuilder("STT openrouter clip_ms=");
                                                    sb6.append(length12);
                                                    sb6.append(" speech_ms=");
                                                    sb6.append(j4);
                                                    sb6.append(" cut=");
                                                    sb6.append(z3);
                                                    sb6.append(" chars=");
                                                    sb6.append(length13);
                                                    PU1.h(sb6, " ms=", jLongValue3, " waited_ms=");
                                                    sb6.append(jLongValue4 - j3);
                                                    sb6.append(" try=");
                                                    sb6.append(i5 + 1);
                                                    interfaceC0139Bi5.k(sb6.toString());
                                                    if (strA.length() > 0) {
                                                        c2575Yt1.e.h(strA);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                boolean z9 = z3;
                                                long j10 = j4;
                                                int i14 = i5 + 1;
                                                String str8 = string;
                                                c2575Yt1.f.k("STT openrouter fault=" + AbstractC6079mb1.p(i) + " " + ((Object) simpleName) + " ms=" + jLongValue3 + " try=" + i14);
                                                if (i != 1) {
                                                    i2 = 2;
                                                    i3 = 4;
                                                    if (i == 2) {
                                                    }
                                                } else {
                                                    i2 = 2;
                                                    i3 = 4;
                                                }
                                                i4 = c2575Yt1.s + 1;
                                                c2575Yt1.s = i4;
                                                List list10 = AbstractC2159Ut1.a;
                                                switch (AbstractC0094Ax.C(i)) {
                                                    case 0:
                                                    case 3:
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 1:
                                                        i2 = 3;
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 2:
                                                    case 4:
                                                        if (i4 >= 3) {
                                                            i2 = 1;
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    case 5:
                                                    case 6:
                                                        if (i4 >= 3) {
                                                            i2 = i3;
                                                        } else {
                                                            i2 = 0;
                                                        }
                                                        if (i2 != 0) {
                                                            c2575Yt1.g(i2, "openrouter " + AbstractC6079mb1.p(i) + " " + ((Object) simpleName));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        throw new C6288nN();
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                c2575Yt1 = c2575Yt2;
                                                c2575Yt1.p = null;
                                                throw th;
                                            }
                                        } catch (InterruptedIOException e9) {
                                            e = e9;
                                        } catch (Exception e10) {
                                            e = e10;
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void c() {
        this.q = false;
        this.r = false;
        this.s = 0;
        if (this.n.isShutdown()) {
            this.n = Executors.newSingleThreadExecutor(new GQ("openrouter-ears", 2));
        }
        if (this.o.isShutdown()) {
            this.o = Executors.newSingleThreadExecutor(new GQ("openrouter-ears-signal", 2));
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.f;
        String str = this.b;
        String str2 = (String) AbstractC6552oM.K(this.c);
        if (str2 == null) {
            str2 = "";
        }
        interfaceC0139Bi0.k("STT connect openrouter model=" + str + " lang=" + str2);
        C3809e62 c3809e62 = S72.g;
        String str3 = this.a;
        c3809e62.getClass();
        if (!C3809e62.f(str3)) {
            this.n.execute(new RunnableC2263Vt1(this, 0));
            return;
        }
        this.t = true;
        this.f.k("STT ready (openrouter)");
        this.n.execute(new RunnableC2263Vt1(this, 1));
    }

    @Override // defpackage.InterfaceC8130uE2
    public final void close() {
        this.q = true;
        this.t = false;
        try {
            C4420gO1 c4420gO1 = this.p;
            if (c4420gO1 != null) {
                c4420gO1.d();
            }
        } catch (Throwable unused) {
        }
        try {
            this.n.shutdownNow();
        } catch (Throwable unused2) {
        }
        try {
            this.o.shutdownNow();
        } catch (Throwable unused3) {
        }
        HJ2 hj2 = this.j;
        hj2.a();
        C9078xm1 c9078xm1 = hj2.e;
        if (c9078xm1 != null) {
            c9078xm1.b();
            c9078xm1.j = Float.NaN;
            c9078xm1.k = 0L;
        }
        hj2.m = 0.005f;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean d(String str, C0317Da2 c0317Da2) {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean e() {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean f(int i) {
        return false;
    }

    @Override // defpackage.InterfaceC8130uE2
    public final boolean flush() {
        return false;
    }

    public final void g(int i, String str) {
        if (this.q || this.r) {
            return;
        }
        this.r = true;
        this.t = false;
        this.f.k("STT lost (openrouter) cause=" + AbstractC7055qD2.t(i) + " reason=" + str);
        this.e.j(i, str);
    }
}
