package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ya2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9290ya2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ JSONObject W;
    public final /* synthetic */ long X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ List a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9290ya2(String str, String str2, boolean z, JSONObject jSONObject, long j, InterfaceC0139Bi0 interfaceC0139Bi0, String str3, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = z;
        this.W = jSONObject;
        this.X = j;
        this.Y = interfaceC0139Bi0;
        this.Z = str3;
        this.a0 = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9290ya2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9290ya2 c9290ya2 = new C9290ya2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c9290ya2.S = obj;
        return c9290ya2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        ?? r5;
        ?? r6;
        int i;
        C4420gO1 c4420gO1B;
        Object nu1;
        Map map;
        Gg3.i(obj);
        StringBuilder sb = new StringBuilder();
        sb.append(this.T);
        String str = this.U;
        sb.append(str);
        String string = sb.toString();
        int[] iArr = C4816hs0.a;
        if (C4816hs0.b(string) && this.V) {
            String strA = YM0.a();
            JSONObject jSONObject = this.W;
            jSONObject.put("nonce", strA);
            long jNanoTime = System.nanoTime();
            try {
                try {
                    String string2 = jSONObject.toString();
                    try {
                        KT1 kt1 = new KT1();
                        kt1.f(string);
                        Pattern pattern = C0432Ed1.d;
                        C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
                        Charset charset = SD.a;
                        Charset charsetA = c0432Ed1B.a(null);
                        if (charsetA == null) {
                            c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
                        } else {
                            charset = charsetA;
                        }
                        byte[] bytes = string2.getBytes(charset);
                        int length = bytes.length;
                        try {
                            try {
                                AbstractC5471kJ2.c(bytes.length, 0, length);
                                kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
                                try {
                                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.Y;
                                    if (interfaceC0139Bi0 != null && (map = (Map) interfaceC0139Bi0.k(string2)) != null) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            kt1.c((String) entry.getKey(), (String) entry.getValue());
                                        }
                                    }
                                    LT1 lt1A = kt1.a();
                                    long j = this.X;
                                    if (j > 0) {
                                        C4005eq1 c4005eq1A = C9558za2.a.a();
                                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                        c4005eq1A.a(j, timeUnit);
                                        c4420gO1B = new C4273fq1(c4005eq1A).b(lt1A);
                                        r5 = timeUnit;
                                    } else {
                                        c4420gO1B = C9558za2.a.b(lt1A);
                                        r5 = string2;
                                    }
                                    try {
                                        GU1 gu1F = c4420gO1B.f();
                                        String str2 = this.Z;
                                        List list = this.a0;
                                        try {
                                            try {
                                                if (!gu1F.c()) {
                                                    int i2 = gu1F.R;
                                                    C1885Sd c1885SdC = C9558za2.c(i2 == 429 ? 2 : i2 >= 500 ? 3 : 4, jNanoTime, str, "http_" + i2);
                                                    AbstractC8254uh3.a(gu1F, null);
                                                    return c1885SdC;
                                                }
                                                C6026mO1 c6026mO1 = gu1F.U;
                                                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                                                if (strY == null) {
                                                    strY = "";
                                                }
                                                String str3 = strY;
                                                try {
                                                    nu1 = new JSONObject(str3);
                                                } catch (Throwable th) {
                                                    nu1 = new NU1(th);
                                                }
                                                if (nu1 instanceof NU1) {
                                                    nu1 = null;
                                                }
                                                JSONObject jSONObject2 = (JSONObject) nu1;
                                                if (jSONObject2 == null) {
                                                    C1885Sd c1885SdC2 = C9558za2.c(1, jNanoTime, str, "portal");
                                                    AbstractC8254uh3.a(gu1F, null);
                                                    return c1885SdC2;
                                                }
                                                C9558za2.b(str);
                                                AbstractC2093Ud abstractC2093UdA = C9558za2.a(jSONObject2, str3, strA, str2, list);
                                                AbstractC8254uh3.a(gu1F, null);
                                                return abstractC2093UdA;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        Throwable th4 = th;
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            AbstractC8254uh3.a(gu1F, th4);
                                            throw th5;
                                        }
                                    } catch (IOException e) {
                                        e = e;
                                        i = 1;
                                        r6 = r5;
                                        C4273fq1 c4273fq1 = C9558za2.a;
                                        return C9558za2.c(i, jNanoTime, r6, AbstractC6761p73.c(e));
                                    } catch (Exception e2) {
                                        e = e2;
                                        C4273fq1 c4273fq2 = C9558za2.a;
                                        return C9558za2.c(1, jNanoTime, r5, AbstractC6761p73.c(e));
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    r5 = str;
                                    i = 1;
                                    r6 = r5;
                                    C4273fq1 c4273fq3 = C9558za2.a;
                                    return C9558za2.c(i, jNanoTime, r6, AbstractC6761p73.c(e));
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            r5 = str;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        r5 = str;
                    }
                } catch (Exception e7) {
                    e = e7;
                    r5 = str;
                }
            } catch (IOException e8) {
                e = e8;
                r6 = str;
                i = 1;
            }
        }
        return new C1989Td(1);
    }
}
