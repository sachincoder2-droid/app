package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8801wk0 {
    public static final C8801wk0 a = new C8801wk0();
    public static final C0432Ed1 b;

    static {
        Pattern pattern = C0432Ed1.d;
        b = AbstractC2983b13.b("application/json");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x020f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0213  */
    /* JADX WARN: Code duplicated, block: B:122:0x021f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0237  */
    /* JADX WARN: Code duplicated, block: B:127:0x023f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0251  */
    /* JADX WARN: Code duplicated, block: B:131:0x025f  */
    /* JADX WARN: Code duplicated, block: B:133:0x026d  */
    /* JADX WARN: Code duplicated, block: B:138:0x029e A[Catch: Exception -> 0x0339, TryCatch #10 {Exception -> 0x0339, blocks: (B:136:0x027f, B:138:0x029e, B:140:0x02a5, B:142:0x02be), top: B:249:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02a5 A[Catch: Exception -> 0x0339, TryCatch #10 {Exception -> 0x0339, blocks: (B:136:0x027f, B:138:0x029e, B:140:0x02a5, B:142:0x02be), top: B:249:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f2 A[Catch: Exception -> 0x02fa, TryCatch #8 {Exception -> 0x02fa, blocks: (B:144:0x02d4, B:146:0x02f2, B:149:0x02fd), top: B:245:0x02d4 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x030e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0311  */
    /* JADX WARN: Code duplicated, block: B:178:0x0356  */
    /* JADX WARN: Code duplicated, block: B:185:0x0374  */
    /* JADX WARN: Code duplicated, block: B:187:0x0379  */
    /* JADX WARN: Code duplicated, block: B:190:0x0387  */
    /* JADX WARN: Code duplicated, block: B:192:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x039c  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:204:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:205:0x03de  */
    /* JADX WARN: Code duplicated, block: B:207:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:212:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:214:0x040a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0426  */
    /* JADX WARN: Code duplicated, block: B:219:0x0442  */
    /* JADX WARN: Code duplicated, block: B:221:0x0448  */
    /* JADX WARN: Code duplicated, block: B:239:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x02a5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r5v9, types: [Nj0] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static C7729sk0 a(String str, String str2, String str3, C4273fq1 c4273fq1, boolean z, long j) throws JSONException {
        String str4;
        C7398rW2 c7398rW2;
        Object obj;
        C1390Nj0 c1390Nj0;
        ?? r4;
        C7398rW2 c7398rW3;
        long jCurrentTimeMillis;
        long j2;
        AbstractC9291ya3 abstractC9291ya3;
        AbstractC4248fk0 abstractC4248fk0;
        C8533vk0 c8533vk0;
        int i;
        C6869pY0 c6869pY0B;
        ?? J;
        String str5;
        String str6;
        AbstractC4248fk0 abstractC4248fk1;
        String str7;
        int i2;
        String string;
        String strC;
        boolean zO;
        C8265uk0 c8265uk0;
        Object obj2;
        int i3;
        String str8;
        ?? r5;
        String message;
        boolean z2;
        Object c2534Yj0;
        C7398rW2 c7398rW4;
        ?? r6;
        String str9;
        C0432Ed1 c0432Ed1D;
        Charset charset;
        C4420gO1 c4420gO1B;
        GU1 gu1F;
        Throwable th;
        C6026mO1 c6026mO1;
        String strY;
        Charset charsetA;
        C7398rW2 c7398rW5;
        Object c5433kA0;
        Object c4899iA0;
        Object nu1;
        Object nu2;
        C7398rW2 c7398rW6;
        String strX = AbstractC5868ln2.X("models/", str);
        C1390Nj0 c1390Nj1 = C1390Nj0.d;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strC2 = C8648wA0.a() ? "relay" : AbstractC5808la3.c(str3);
        if (!z) {
            synchronized (c1390Nj1.b) {
                C0975Jj0 c0975Jj0I = c1390Nj1.i(jCurrentTimeMillis2, strC2, strX);
                C1390Nj0.f(c0975Jj0I, jCurrentTimeMillis2);
                c0975Jj0I.a.h(Long.valueOf(jCurrentTimeMillis2));
            }
        }
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        try {
            if (C8648wA0.a()) {
                String strD = AbstractC7291r63.d("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (strD.length() == 0) {
                    c5433kA0 = C4631hA0.a;
                } else {
                    Context context = MayaApplication.O;
                    Context context2 = MayaApplication.O;
                    if (context2 != null) {
                        String strN = C8648wA0.n(context2, strD);
                        if (strN == null) {
                            c5433kA0 = C8648wA0.m;
                        } else {
                            JSONObject jSONObjectJ = AbstractC6079mb1.j("model", strX);
                            jSONObjectJ.put("body", new JSONObject(str2));
                            String string2 = jSONObjectJ.toString();
                            KT1 kt1 = new KT1();
                            kt1.f(strD.concat("/v1/generate"));
                            kt1.c.g("Authorization", "Bearer ".concat(strN));
                            C0432Ed1 c0432Ed1D2 = C8648wA0.a;
                            Charset charset2 = SD.a;
                            if (c0432Ed1D2 != null) {
                                Charset charsetA2 = c0432Ed1D2.a(null);
                                if (charsetA2 == null) {
                                    Pattern pattern = C0432Ed1.d;
                                    c0432Ed1D2 = AbstractC6494o8.d(c0432Ed1D2, "; charset=utf-8");
                                } else {
                                    charset2 = charsetA2;
                                }
                            }
                            byte[] bytes = string2.getBytes(charset2);
                            int length = bytes.length;
                            str4 = strX;
                            AbstractC5471kJ2.c(bytes.length, 0, length);
                            kt1.d("POST", new NT1(c0432Ed1D2, length, bytes, 0));
                            LT1 lt1A = kt1.a();
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            try {
                                C4420gO1 c4420gO1B2 = C8648wA0.c().b(lt1A);
                                if (j > 0) {
                                    c4420gO1B2.T.g(j, TimeUnit.MILLISECONDS);
                                }
                                GU1 gu1F2 = c4420gO1B2.f();
                                try {
                                    C6026mO1 c6026mO2 = gu1F2.U;
                                    String strY2 = c6026mO2 != null ? c6026mO2.y() : null;
                                    if (strY2 == null) {
                                        strY2 = "";
                                    }
                                    String str10 = strY2;
                                    String strD2 = gu1F2.T.d("X-Maya-Relay");
                                    if (strD2 == null) {
                                        strD2 = null;
                                    }
                                    if (!AbstractC2894ag3.b(strD2, "1") || gu1F2.c()) {
                                        c4899iA0 = new C4899iA0(gu1F2.R, str10);
                                    } else {
                                        try {
                                            nu1 = new JSONObject(str10).optString("error");
                                        } catch (Throwable th2) {
                                            nu1 = new NU1(th2);
                                        }
                                        if (nu1 instanceof NU1) {
                                            nu1 = "";
                                        }
                                        String str11 = (String) nu1;
                                        try {
                                            nu2 = new JSONObject(str10).optString("reason");
                                        } catch (Throwable th3) {
                                            nu2 = new NU1(th3);
                                        }
                                        if (nu2 instanceof NU1) {
                                            nu2 = "";
                                        }
                                        String str12 = (String) nu2;
                                        if (AbstractC2894ag3.b(str11, "ticket_expired")) {
                                            synchronized (C8648wA0.i) {
                                                C8648wA0.c = null;
                                                C8648wA0.d = 0L;
                                            }
                                            c5433kA0 = new C5433kA0("ticket_expired");
                                            AbstractC8254uh3.a(gu1F2, null);
                                        } else {
                                            if (str11.length() == 0) {
                                                str11 = "refused";
                                            }
                                            c4899iA0 = new C5165jA0(str11, str12);
                                        }
                                    }
                                    AbstractC8254uh3.a(gu1F2, null);
                                    c5433kA0 = c4899iA0;
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        AbstractC8254uh3.a(gu1F2, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Exception e) {
                                if (j <= 0 || ((!(e instanceof InterruptedIOException) || (e instanceof SocketTimeoutException)) && System.currentTimeMillis() - jCurrentTimeMillis3 < j - 50)) {
                                    String message2 = e.getMessage();
                                    if (message2 == null) {
                                        message2 = e.getClass().getSimpleName();
                                    }
                                    c5433kA0 = new C5433kA0(message2);
                                } else {
                                    c5433kA0 = new C5433kA0("deadline");
                                }
                            }
                        }
                        if (c5433kA0 instanceof C4899iA0) {
                            if (c5433kA0 instanceof C5165jA0) {
                                C5165jA0 c5165jA0 = (C5165jA0) c5433kA0;
                                c7398rW6 = new C7398rW2(21, "relay", new C7997tk0(c5165jA0.a, c5165jA0.b), (Object) null);
                            } else if (c5433kA0 instanceof C5433kA0) {
                                boolean z3 = c5433kA0 instanceof C4631hA0;
                            } else if (AbstractC2894ag3.b(((C5433kA0) c5433kA0).a, "deadline")) {
                                c7398rW2 = new C7398rW2(21, "relay", C8265uk0.a, new C3445ck0(System.currentTimeMillis() - jCurrentTimeMillis2, false));
                            }
                            if (c7398rW2 == null) {
                                C1390Nj0 c1390Nj2 = C1390Nj0.d;
                                strC = AbstractC5808la3.c(str3);
                                zO = AbstractC8011tn2.o(str3);
                                c8265uk0 = C8265uk0.a;
                                if (!zO) {
                                    obj2 = null;
                                    i3 = 21;
                                    S72.g.getClass();
                                    if (C3809e62.f(str3)) {
                                        try {
                                            KT1 kt2 = new KT1();
                                            StringBuilder sb = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                                            str9 = str4;
                                            try {
                                                sb.append(str9);
                                                sb.append(":generateContent");
                                                kt2.f(sb.toString());
                                                kt2.c.g("x-goog-api-key", str3);
                                                c0432Ed1D = b;
                                                charset = SD.a;
                                                if (c0432Ed1D != null) {
                                                    charsetA = c0432Ed1D.a(null);
                                                    if (charsetA == null) {
                                                        Pattern pattern2 = C0432Ed1.d;
                                                        c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                                                    } else {
                                                        charset = charsetA;
                                                    }
                                                }
                                                byte[] bytes2 = str2.getBytes(charset);
                                                int length2 = bytes2.length;
                                                str8 = "";
                                                c1390Nj0 = c1390Nj1;
                                                str4 = str9;
                                                try {
                                                    AbstractC5471kJ2.c(bytes2.length, 0, length2);
                                                    kt2.d("POST", new NT1(c0432Ed1D, length2, bytes2, 0));
                                                    c4420gO1B = c4273fq1.b(kt2.a());
                                                    r5 = 0;
                                                    if (j > 0) {
                                                        C4152fO1 c4152fO1 = c4420gO1B.T;
                                                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                        c4152fO1.g(j, timeUnit);
                                                        r5 = timeUnit;
                                                    }
                                                    try {
                                                        gu1F = c4420gO1B.f();
                                                        try {
                                                            c6026mO1 = gu1F.U;
                                                            if (c6026mO1 != null) {
                                                                try {
                                                                    strY = c6026mO1.y();
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    r5 = 0;
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th7) {
                                                                        AbstractC8254uh3.a(gu1F, th);
                                                                        throw th7;
                                                                    }
                                                                }
                                                            } else {
                                                                strY = null;
                                                            }
                                                            if (strY == null) {
                                                                strY = str8;
                                                            }
                                                            int i4 = gu1F.R;
                                                            C8533vk0 c8533vk1 = new C8533vk0(i4, strY);
                                                            List list = AbstractC4248fk0.b;
                                                            c7398rW4 = new C7398rW2(21, strC, c8533vk1, AbstractC7148qa3.e(i4, strY));
                                                            r6 = 0;
                                                            AbstractC8254uh3.a(gu1F, null);
                                                        } catch (Throwable th8) {
                                                            r5 = 0;
                                                            th = th8;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            message = str8;
                                                        }
                                                        String lowerCase = message.toLowerCase(Locale.ROOT);
                                                        if (j > 0 || jCurrentTimeMillis4 < j - 50) {
                                                            z2 = e instanceof SocketTimeoutException;
                                                            if (!z2 && !AbstractC5868ln2.x(lowerCase, "connect", false)) {
                                                                c2534Yj0 = new C3445ck0(jCurrentTimeMillis4, false);
                                                            } else if ((e instanceof InterruptedIOException) || z2 || !AbstractC5868ln2.x(lowerCase, "timeout", false)) {
                                                                c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                            } else {
                                                                c2534Yj0 = new C3445ck0(jCurrentTimeMillis4, false);
                                                            }
                                                        } else {
                                                            c2534Yj0 = new C3445ck0(jCurrentTimeMillis4, false);
                                                        }
                                                        c7398rW4 = new C7398rW2(21, strC, c8265uk0, c2534Yj0);
                                                        r6 = r5;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    r5 = 0;
                                                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis2;
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = str8;
                                                    }
                                                    String lowerCase2 = message.toLowerCase(Locale.ROOT);
                                                    if (j > 0) {
                                                        z2 = e instanceof SocketTimeoutException;
                                                        if (!z2) {
                                                            if (e instanceof InterruptedIOException) {
                                                                c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                            } else {
                                                                c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                            }
                                                        } else if (e instanceof InterruptedIOException) {
                                                            c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                        } else {
                                                            c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                        }
                                                    } else {
                                                        z2 = e instanceof SocketTimeoutException;
                                                        if (!z2) {
                                                            if (e instanceof InterruptedIOException) {
                                                                c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                            } else {
                                                                c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                            }
                                                        } else if (e instanceof InterruptedIOException) {
                                                            c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                        } else {
                                                            c2534Yj0 = new C2534Yj0(e.getClass().getSimpleName());
                                                        }
                                                    }
                                                    c7398rW4 = new C7398rW2(21, strC, c8265uk0, c2534Yj0);
                                                    r6 = r5;
                                                    c7398rW2 = c7398rW4;
                                                    r4 = r6;
                                                    c7398rW3 = c7398rW2;
                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                    j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                                                    abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                                                    abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                                                    if (abstractC4248fk0 != null) {
                                                        c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                                                    } else if (abstractC9291ya3 instanceof C8533vk0) {
                                                        String str13 = (String) c7398rW3.R;
                                                        List list2 = AbstractC4248fk0.b;
                                                        c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                                                        J = r4;
                                                        if (c6869pY0B != null) {
                                                            str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                                            J = r4;
                                                            if (str5 != null) {
                                                                J = AbstractC7743sn2.j(10, str5);
                                                            }
                                                        }
                                                        c1390Nj0.h(str13, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                                                    }
                                                    str6 = (String) c7398rW3.R;
                                                    abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                                                    if (abstractC4248fk1 == null) {
                                                        str7 = str4;
                                                        if (abstractC9291ya3 instanceof C8533vk0) {
                                                            StringBuilder sbN = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                                            sbN.append(j2);
                                                            string = sbN.toString();
                                                        }
                                                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                                                    }
                                                    StringBuilder sbN2 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                                                    sbN2.append(str6);
                                                    sbN2.append(" ms=");
                                                    sbN2.append(j2);
                                                    string = sbN2.toString();
                                                    AbstractC3806e6.c(string);
                                                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                str8 = "";
                                                c1390Nj0 = c1390Nj1;
                                                str4 = str9;
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            str8 = "";
                                            str4 = str4;
                                            r5 = 0;
                                            c1390Nj0 = c1390Nj1;
                                        }
                                        c7398rW2 = c7398rW4;
                                        r4 = r6;
                                    } else {
                                        c7398rW5 = new C7398rW2(i3, strC, c8265uk0, obj2);
                                    }
                                    c7398rW3 = c7398rW2;
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                                    abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                                    abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                                    if (abstractC4248fk0 != null) {
                                        c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                                    } else if ((abstractC9291ya3 instanceof C8533vk0) && 200 <= (i = (c8533vk0 = (C8533vk0) abstractC9291ya3).a) && i < 300) {
                                        String str14 = (String) c7398rW3.R;
                                        List list3 = AbstractC4248fk0.b;
                                        c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                                        J = r4;
                                        if (c6869pY0B != null) {
                                            str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                            J = r4;
                                            if (str5 != null) {
                                                J = AbstractC7743sn2.j(10, str5);
                                            }
                                        }
                                        c1390Nj0.h(str14, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                                    }
                                    str6 = (String) c7398rW3.R;
                                    abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                                    if (abstractC4248fk1 == null) {
                                        str7 = str4;
                                        if ((abstractC9291ya3 instanceof C8533vk0) && 200 <= (i2 = ((C8533vk0) abstractC9291ya3).a) && i2 < 300 && j2 >= 30000) {
                                            StringBuilder sbN3 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                            sbN3.append(j2);
                                            string = sbN3.toString();
                                        }
                                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                                    }
                                    StringBuilder sbN4 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                                    sbN4.append(str6);
                                    sbN4.append(" ms=");
                                    sbN4.append(j2);
                                    string = sbN4.toString();
                                    AbstractC3806e6.c(string);
                                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                                }
                                obj2 = null;
                                c7398rW5 = new C7398rW2(21, strC, c8265uk0, obj2);
                                c7398rW2 = c7398rW5;
                                obj = obj2;
                            } else {
                                obj = null;
                            }
                            c1390Nj0 = c1390Nj1;
                            r4 = obj;
                            c7398rW3 = c7398rW2;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                            abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                            abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                            if (abstractC4248fk0 != null) {
                                c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                            } else if (abstractC9291ya3 instanceof C8533vk0) {
                                String str15 = (String) c7398rW3.R;
                                List list4 = AbstractC4248fk0.b;
                                c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                                J = r4;
                                if (c6869pY0B != null) {
                                    str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                    J = r4;
                                    if (str5 != null) {
                                        J = AbstractC7743sn2.j(10, str5);
                                    }
                                }
                                c1390Nj0.h(str15, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                            }
                            str6 = (String) c7398rW3.R;
                            abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                            if (abstractC4248fk1 == null) {
                                str7 = str4;
                                if (abstractC9291ya3 instanceof C8533vk0) {
                                    StringBuilder sbN5 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                    sbN5.append(j2);
                                    string = sbN5.toString();
                                }
                                return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                            }
                            StringBuilder sbN6 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                            sbN6.append(str6);
                            sbN6.append(" ms=");
                            sbN6.append(j2);
                            string = sbN6.toString();
                            AbstractC3806e6.c(string);
                            return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                        }
                        C4899iA0 c4899iA1 = (C4899iA0) c5433kA0;
                        int i5 = c4899iA1.a;
                        String str16 = c4899iA1.b;
                        C8533vk0 c8533vk2 = new C8533vk0(i5, str16);
                        List list5 = AbstractC4248fk0.b;
                        c7398rW6 = new C7398rW2(21, "relay", c8533vk2, AbstractC7148qa3.e(i5, str16));
                        c7398rW2 = c7398rW6;
                        if (c7398rW2 == null) {
                            C1390Nj0 c1390Nj3 = C1390Nj0.d;
                            strC = AbstractC5808la3.c(str3);
                            zO = AbstractC8011tn2.o(str3);
                            c8265uk0 = C8265uk0.a;
                            if (!zO) {
                                obj2 = null;
                                i3 = 21;
                                S72.g.getClass();
                                if (C3809e62.f(str3)) {
                                    c7398rW5 = new C7398rW2(i3, strC, c8265uk0, obj2);
                                } else {
                                    KT1 kt3 = new KT1();
                                    StringBuilder sb2 = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                                    str9 = str4;
                                    sb2.append(str9);
                                    sb2.append(":generateContent");
                                    kt3.f(sb2.toString());
                                    kt3.c.g("x-goog-api-key", str3);
                                    c0432Ed1D = b;
                                    charset = SD.a;
                                    if (c0432Ed1D != null) {
                                        charsetA = c0432Ed1D.a(null);
                                        if (charsetA == null) {
                                            Pattern pattern3 = C0432Ed1.d;
                                            c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                                        } else {
                                            charset = charsetA;
                                        }
                                    }
                                    byte[] bytes3 = str2.getBytes(charset);
                                    int length3 = bytes3.length;
                                    str8 = "";
                                    c1390Nj0 = c1390Nj1;
                                    str4 = str9;
                                    AbstractC5471kJ2.c(bytes3.length, 0, length3);
                                    kt3.d("POST", new NT1(c0432Ed1D, length3, bytes3, 0));
                                    c4420gO1B = c4273fq1.b(kt3.a());
                                    r5 = 0;
                                    if (j > 0) {
                                        C4152fO1 c4152fO2 = c4420gO1B.T;
                                        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                                        c4152fO2.g(j, timeUnit2);
                                        r5 = timeUnit2;
                                    }
                                    gu1F = c4420gO1B.f();
                                    c6026mO1 = gu1F.U;
                                    if (c6026mO1 != null) {
                                        strY = c6026mO1.y();
                                    } else {
                                        strY = null;
                                    }
                                    if (strY == null) {
                                        strY = str8;
                                    }
                                    int i6 = gu1F.R;
                                    C8533vk0 c8533vk3 = new C8533vk0(i6, strY);
                                    List list6 = AbstractC4248fk0.b;
                                    c7398rW4 = new C7398rW2(21, strC, c8533vk3, AbstractC7148qa3.e(i6, strY));
                                    r6 = 0;
                                    AbstractC8254uh3.a(gu1F, null);
                                    c7398rW2 = c7398rW4;
                                    r4 = r6;
                                }
                                c7398rW3 = c7398rW2;
                                jCurrentTimeMillis = System.currentTimeMillis();
                                j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                                abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                                abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                                if (abstractC4248fk0 != null) {
                                    c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                                } else if (abstractC9291ya3 instanceof C8533vk0) {
                                    String str17 = (String) c7398rW3.R;
                                    List list7 = AbstractC4248fk0.b;
                                    c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                                    J = r4;
                                    if (c6869pY0B != null) {
                                        str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                        J = r4;
                                        if (str5 != null) {
                                            J = AbstractC7743sn2.j(10, str5);
                                        }
                                    }
                                    c1390Nj0.h(str17, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                                }
                                str6 = (String) c7398rW3.R;
                                abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                                if (abstractC4248fk1 == null) {
                                    str7 = str4;
                                    if (abstractC9291ya3 instanceof C8533vk0) {
                                        StringBuilder sbN7 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                        sbN7.append(j2);
                                        string = sbN7.toString();
                                    }
                                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                                }
                                StringBuilder sbN8 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                                sbN8.append(str6);
                                sbN8.append(" ms=");
                                sbN8.append(j2);
                                string = sbN8.toString();
                                AbstractC3806e6.c(string);
                                return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                            }
                            obj2 = null;
                            c7398rW5 = new C7398rW2(21, strC, c8265uk0, obj2);
                            c7398rW2 = c7398rW5;
                            obj = obj2;
                        } else {
                            obj = null;
                        }
                        c1390Nj0 = c1390Nj1;
                        r4 = obj;
                        c7398rW3 = c7398rW2;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                        abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                        abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                        if (abstractC4248fk0 != null) {
                            c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                        } else if (abstractC9291ya3 instanceof C8533vk0) {
                            String str18 = (String) c7398rW3.R;
                            List list8 = AbstractC4248fk0.b;
                            c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                            J = r4;
                            if (c6869pY0B != null) {
                                str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                J = r4;
                                if (str5 != null) {
                                    J = AbstractC7743sn2.j(10, str5);
                                }
                            }
                            c1390Nj0.h(str18, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                        }
                        str6 = (String) c7398rW3.R;
                        abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                        if (abstractC4248fk1 == null) {
                            str7 = str4;
                            if (abstractC9291ya3 instanceof C8533vk0) {
                                StringBuilder sbN9 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                sbN9.append(j2);
                                string = sbN9.toString();
                            }
                            return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                        }
                        StringBuilder sbN10 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                        sbN10.append(str6);
                        sbN10.append(" ms=");
                        sbN10.append(j2);
                        string = sbN10.toString();
                        AbstractC3806e6.c(string);
                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                    }
                    c5433kA0 = C4631hA0.a;
                }
                str4 = strX;
                if (c5433kA0 instanceof C4899iA0) {
                    if (c5433kA0 instanceof C5165jA0) {
                        C5165jA0 c5165jA1 = (C5165jA0) c5433kA0;
                        c7398rW6 = new C7398rW2(21, "relay", new C7997tk0(c5165jA1.a, c5165jA1.b), (Object) null);
                    } else if (c5433kA0 instanceof C5433kA0) {
                        boolean z4 = c5433kA0 instanceof C4631hA0;
                    } else if (AbstractC2894ag3.b(((C5433kA0) c5433kA0).a, "deadline")) {
                        c7398rW2 = new C7398rW2(21, "relay", C8265uk0.a, new C3445ck0(System.currentTimeMillis() - jCurrentTimeMillis2, false));
                    }
                    if (c7398rW2 == null) {
                        C1390Nj0 c1390Nj4 = C1390Nj0.d;
                        strC = AbstractC5808la3.c(str3);
                        zO = AbstractC8011tn2.o(str3);
                        c8265uk0 = C8265uk0.a;
                        if (!zO) {
                            obj2 = null;
                            i3 = 21;
                            S72.g.getClass();
                            if (C3809e62.f(str3)) {
                                c7398rW5 = new C7398rW2(i3, strC, c8265uk0, obj2);
                            } else {
                                KT1 kt4 = new KT1();
                                StringBuilder sb3 = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                                str9 = str4;
                                sb3.append(str9);
                                sb3.append(":generateContent");
                                kt4.f(sb3.toString());
                                kt4.c.g("x-goog-api-key", str3);
                                c0432Ed1D = b;
                                charset = SD.a;
                                if (c0432Ed1D != null) {
                                    charsetA = c0432Ed1D.a(null);
                                    if (charsetA == null) {
                                        Pattern pattern4 = C0432Ed1.d;
                                        c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                                    } else {
                                        charset = charsetA;
                                    }
                                }
                                byte[] bytes4 = str2.getBytes(charset);
                                int length4 = bytes4.length;
                                str8 = "";
                                c1390Nj0 = c1390Nj1;
                                str4 = str9;
                                AbstractC5471kJ2.c(bytes4.length, 0, length4);
                                kt4.d("POST", new NT1(c0432Ed1D, length4, bytes4, 0));
                                c4420gO1B = c4273fq1.b(kt4.a());
                                r5 = 0;
                                if (j > 0) {
                                    C4152fO1 c4152fO3 = c4420gO1B.T;
                                    TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                                    c4152fO3.g(j, timeUnit3);
                                    r5 = timeUnit3;
                                }
                                gu1F = c4420gO1B.f();
                                c6026mO1 = gu1F.U;
                                if (c6026mO1 != null) {
                                    strY = c6026mO1.y();
                                } else {
                                    strY = null;
                                }
                                if (strY == null) {
                                    strY = str8;
                                }
                                int i7 = gu1F.R;
                                C8533vk0 c8533vk4 = new C8533vk0(i7, strY);
                                List list9 = AbstractC4248fk0.b;
                                c7398rW4 = new C7398rW2(21, strC, c8533vk4, AbstractC7148qa3.e(i7, strY));
                                r6 = 0;
                                AbstractC8254uh3.a(gu1F, null);
                                c7398rW2 = c7398rW4;
                                r4 = r6;
                            }
                            c7398rW3 = c7398rW2;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                            abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                            abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                            if (abstractC4248fk0 != null) {
                                c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                            } else if (abstractC9291ya3 instanceof C8533vk0) {
                                String str19 = (String) c7398rW3.R;
                                List list10 = AbstractC4248fk0.b;
                                c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                                J = r4;
                                if (c6869pY0B != null) {
                                    str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                    J = r4;
                                    if (str5 != null) {
                                        J = AbstractC7743sn2.j(10, str5);
                                    }
                                }
                                c1390Nj0.h(str19, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                            }
                            str6 = (String) c7398rW3.R;
                            abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                            if (abstractC4248fk1 == null) {
                                str7 = str4;
                                if (abstractC9291ya3 instanceof C8533vk0) {
                                    StringBuilder sbN11 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                    sbN11.append(j2);
                                    string = sbN11.toString();
                                }
                                return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                            }
                            StringBuilder sbN12 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                            sbN12.append(str6);
                            sbN12.append(" ms=");
                            sbN12.append(j2);
                            string = sbN12.toString();
                            AbstractC3806e6.c(string);
                            return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                        }
                        obj2 = null;
                        c7398rW5 = new C7398rW2(21, strC, c8265uk0, obj2);
                        c7398rW2 = c7398rW5;
                        obj = obj2;
                    } else {
                        obj = null;
                    }
                    c1390Nj0 = c1390Nj1;
                    r4 = obj;
                    c7398rW3 = c7398rW2;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                    abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                    abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                    if (abstractC4248fk0 != null) {
                        c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                    } else if (abstractC9291ya3 instanceof C8533vk0) {
                        String str110 = (String) c7398rW3.R;
                        List list11 = AbstractC4248fk0.b;
                        c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                        J = r4;
                        if (c6869pY0B != null) {
                            str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                            J = r4;
                            if (str5 != null) {
                                J = AbstractC7743sn2.j(10, str5);
                            }
                        }
                        c1390Nj0.h(str110, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                    }
                    str6 = (String) c7398rW3.R;
                    abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                    if (abstractC4248fk1 == null) {
                        str7 = str4;
                        if (abstractC9291ya3 instanceof C8533vk0) {
                            StringBuilder sbN13 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                            sbN13.append(j2);
                            string = sbN13.toString();
                        }
                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                    }
                    StringBuilder sbN14 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                    sbN14.append(str6);
                    sbN14.append(" ms=");
                    sbN14.append(j2);
                    string = sbN14.toString();
                    AbstractC3806e6.c(string);
                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                }
                C4899iA0 c4899iA2 = (C4899iA0) c5433kA0;
                int i8 = c4899iA2.a;
                String str111 = c4899iA2.b;
                C8533vk0 c8533vk5 = new C8533vk0(i8, str111);
                List list12 = AbstractC4248fk0.b;
                c7398rW6 = new C7398rW2(21, "relay", c8533vk5, AbstractC7148qa3.e(i8, str111));
                c7398rW2 = c7398rW6;
                if (c7398rW2 == null) {
                    C1390Nj0 c1390Nj5 = C1390Nj0.d;
                    strC = AbstractC5808la3.c(str3);
                    zO = AbstractC8011tn2.o(str3);
                    c8265uk0 = C8265uk0.a;
                    if (!zO) {
                        obj2 = null;
                        i3 = 21;
                        S72.g.getClass();
                        if (C3809e62.f(str3)) {
                            c7398rW5 = new C7398rW2(i3, strC, c8265uk0, obj2);
                        } else {
                            KT1 kt5 = new KT1();
                            StringBuilder sb4 = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                            str9 = str4;
                            sb4.append(str9);
                            sb4.append(":generateContent");
                            kt5.f(sb4.toString());
                            kt5.c.g("x-goog-api-key", str3);
                            c0432Ed1D = b;
                            charset = SD.a;
                            if (c0432Ed1D != null) {
                                charsetA = c0432Ed1D.a(null);
                                if (charsetA == null) {
                                    Pattern pattern5 = C0432Ed1.d;
                                    c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                                } else {
                                    charset = charsetA;
                                }
                            }
                            byte[] bytes5 = str2.getBytes(charset);
                            int length5 = bytes5.length;
                            str8 = "";
                            c1390Nj0 = c1390Nj1;
                            str4 = str9;
                            AbstractC5471kJ2.c(bytes5.length, 0, length5);
                            kt5.d("POST", new NT1(c0432Ed1D, length5, bytes5, 0));
                            c4420gO1B = c4273fq1.b(kt5.a());
                            r5 = 0;
                            if (j > 0) {
                                C4152fO1 c4152fO4 = c4420gO1B.T;
                                TimeUnit timeUnit4 = TimeUnit.MILLISECONDS;
                                c4152fO4.g(j, timeUnit4);
                                r5 = timeUnit4;
                            }
                            gu1F = c4420gO1B.f();
                            c6026mO1 = gu1F.U;
                            if (c6026mO1 != null) {
                                strY = c6026mO1.y();
                            } else {
                                strY = null;
                            }
                            if (strY == null) {
                                strY = str8;
                            }
                            int i9 = gu1F.R;
                            C8533vk0 c8533vk6 = new C8533vk0(i9, strY);
                            List list13 = AbstractC4248fk0.b;
                            c7398rW4 = new C7398rW2(21, strC, c8533vk6, AbstractC7148qa3.e(i9, strY));
                            r6 = 0;
                            AbstractC8254uh3.a(gu1F, null);
                            c7398rW2 = c7398rW4;
                            r4 = r6;
                        }
                        c7398rW3 = c7398rW2;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                        abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                        abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                        if (abstractC4248fk0 != null) {
                            c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                        } else if (abstractC9291ya3 instanceof C8533vk0) {
                            String str112 = (String) c7398rW3.R;
                            List list14 = AbstractC4248fk0.b;
                            c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                            J = r4;
                            if (c6869pY0B != null) {
                                str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                                J = r4;
                                if (str5 != null) {
                                    J = AbstractC7743sn2.j(10, str5);
                                }
                            }
                            c1390Nj0.h(str112, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                        }
                        str6 = (String) c7398rW3.R;
                        abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                        if (abstractC4248fk1 == null) {
                            str7 = str4;
                            if (abstractC9291ya3 instanceof C8533vk0) {
                                StringBuilder sbN15 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                                sbN15.append(j2);
                                string = sbN15.toString();
                            }
                            return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                        }
                        StringBuilder sbN16 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                        sbN16.append(str6);
                        sbN16.append(" ms=");
                        sbN16.append(j2);
                        string = sbN16.toString();
                        AbstractC3806e6.c(string);
                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                    }
                    obj2 = null;
                    c7398rW5 = new C7398rW2(21, strC, c8265uk0, obj2);
                    c7398rW2 = c7398rW5;
                    obj = obj2;
                } else {
                    obj = null;
                }
                c1390Nj0 = c1390Nj1;
                r4 = obj;
                c7398rW3 = c7398rW2;
                jCurrentTimeMillis = System.currentTimeMillis();
                j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                if (abstractC4248fk0 != null) {
                    c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                } else if (abstractC9291ya3 instanceof C8533vk0) {
                    String str113 = (String) c7398rW3.R;
                    List list15 = AbstractC4248fk0.b;
                    c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                    J = r4;
                    if (c6869pY0B != null) {
                        str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                        J = r4;
                        if (str5 != null) {
                            J = AbstractC7743sn2.j(10, str5);
                        }
                    }
                    c1390Nj0.h(str113, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                }
                str6 = (String) c7398rW3.R;
                abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                if (abstractC4248fk1 == null) {
                    str7 = str4;
                    if (abstractC9291ya3 instanceof C8533vk0) {
                        StringBuilder sbN17 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                        sbN17.append(j2);
                        string = sbN17.toString();
                    }
                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                }
                StringBuilder sbN18 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                sbN18.append(str6);
                sbN18.append(" ms=");
                sbN18.append(j2);
                string = sbN18.toString();
                AbstractC3806e6.c(string);
                return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
            }
            str4 = strX;
            if (c7398rW2 == null) {
                C1390Nj0 c1390Nj6 = C1390Nj0.d;
                strC = AbstractC5808la3.c(str3);
                zO = AbstractC8011tn2.o(str3);
                c8265uk0 = C8265uk0.a;
                if (!zO) {
                    obj2 = null;
                    i3 = 21;
                    S72.g.getClass();
                    if (C3809e62.f(str3)) {
                        c7398rW5 = new C7398rW2(i3, strC, c8265uk0, obj2);
                    } else {
                        KT1 kt6 = new KT1();
                        StringBuilder sb5 = new StringBuilder("https://generativelanguage.googleapis.com/v1beta/models/");
                        str9 = str4;
                        sb5.append(str9);
                        sb5.append(":generateContent");
                        kt6.f(sb5.toString());
                        kt6.c.g("x-goog-api-key", str3);
                        c0432Ed1D = b;
                        charset = SD.a;
                        if (c0432Ed1D != null) {
                            charsetA = c0432Ed1D.a(null);
                            if (charsetA == null) {
                                Pattern pattern6 = C0432Ed1.d;
                                c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                            } else {
                                charset = charsetA;
                            }
                        }
                        byte[] bytes6 = str2.getBytes(charset);
                        int length6 = bytes6.length;
                        str8 = "";
                        c1390Nj0 = c1390Nj1;
                        str4 = str9;
                        AbstractC5471kJ2.c(bytes6.length, 0, length6);
                        kt6.d("POST", new NT1(c0432Ed1D, length6, bytes6, 0));
                        c4420gO1B = c4273fq1.b(kt6.a());
                        r5 = 0;
                        if (j > 0) {
                            C4152fO1 c4152fO5 = c4420gO1B.T;
                            TimeUnit timeUnit5 = TimeUnit.MILLISECONDS;
                            c4152fO5.g(j, timeUnit5);
                            r5 = timeUnit5;
                        }
                        gu1F = c4420gO1B.f();
                        c6026mO1 = gu1F.U;
                        if (c6026mO1 != null) {
                            strY = c6026mO1.y();
                        } else {
                            strY = null;
                        }
                        if (strY == null) {
                            strY = str8;
                        }
                        int i10 = gu1F.R;
                        C8533vk0 c8533vk7 = new C8533vk0(i10, strY);
                        List list16 = AbstractC4248fk0.b;
                        c7398rW4 = new C7398rW2(21, strC, c8533vk7, AbstractC7148qa3.e(i10, strY));
                        r6 = 0;
                        AbstractC8254uh3.a(gu1F, null);
                        c7398rW2 = c7398rW4;
                        r4 = r6;
                    }
                    c7398rW3 = c7398rW2;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
                    abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
                    abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
                    if (abstractC4248fk0 != null) {
                        c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
                    } else if (abstractC9291ya3 instanceof C8533vk0) {
                        String str114 = (String) c7398rW3.R;
                        List list17 = AbstractC4248fk0.b;
                        c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
                        J = r4;
                        if (c6869pY0B != null) {
                            str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                            J = r4;
                            if (str5 != null) {
                                J = AbstractC7743sn2.j(10, str5);
                            }
                        }
                        c1390Nj0.h(str114, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
                    }
                    str6 = (String) c7398rW3.R;
                    abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
                    if (abstractC4248fk1 == null) {
                        str7 = str4;
                        if (abstractC9291ya3 instanceof C8533vk0) {
                            StringBuilder sbN19 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                            sbN19.append(j2);
                            string = sbN19.toString();
                        }
                        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                    }
                    StringBuilder sbN110 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
                    sbN110.append(str6);
                    sbN110.append(" ms=");
                    sbN110.append(j2);
                    string = sbN110.toString();
                    AbstractC3806e6.c(string);
                    return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
                }
                obj2 = null;
                c7398rW5 = new C7398rW2(21, strC, c8265uk0, obj2);
                c7398rW2 = c7398rW5;
                obj = obj2;
            } else {
                obj = null;
            }
            if (abstractC4248fk1 == null) {
                str7 = str4;
                if (abstractC9291ya3 instanceof C8533vk0) {
                    StringBuilder sbN111 = AbstractC0094Ax.n("GEMINI late model=", str7, " route=", str6, " ms=");
                    sbN111.append(j2);
                    string = sbN111.toString();
                }
                return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
            }
            StringBuilder sbN112 = AbstractC0094Ax.n("GEMINI fault model=", str4, " ", abstractC4248fk1.a(), " route=");
            sbN112.append(str6);
            sbN112.append(" ms=");
            sbN112.append(j2);
            string = sbN112.toString();
            AbstractC3806e6.c(string);
        } catch (Throwable unused) {
        }
        c7398rW2 = null;
        c1390Nj0 = c1390Nj1;
        r4 = obj;
        c7398rW3 = c7398rW2;
        jCurrentTimeMillis = System.currentTimeMillis();
        j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
        abstractC9291ya3 = (AbstractC9291ya3) c7398rW3.P;
        abstractC4248fk0 = (AbstractC4248fk0) c7398rW3.Q;
        if (abstractC4248fk0 != null) {
            c1390Nj0.g((String) c7398rW3.R, str4, abstractC4248fk0, jCurrentTimeMillis);
        } else if (abstractC9291ya3 instanceof C8533vk0) {
            String str115 = (String) c7398rW3.R;
            List list18 = AbstractC4248fk0.b;
            c6869pY0B = LQ1.b(AbstractC4248fk0.e, c8533vk0.b);
            J = r4;
            if (c6869pY0B != null) {
                str5 = (String) ((C6333nY0) c6869pY0B.a()).get(1);
                J = r4;
                if (str5 != null) {
                    J = AbstractC7743sn2.j(10, str5);
                }
            }
            c1390Nj0.h(str115, str4, J, jCurrentTimeMillis2, jCurrentTimeMillis);
        }
        str6 = (String) c7398rW3.R;
        abstractC4248fk1 = (AbstractC4248fk0) c7398rW3.Q;
        return new C7729sk0(abstractC9291ya3, (AbstractC4248fk0) c7398rW3.Q);
    }

    public final AbstractC9291ya3 b(String str, String str2, String str3, C4273fq1 c4273fq1) throws JSONException {
        return a(str, str2, str3, c4273fq1, false, 0L).a;
    }
}
