package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: t83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7837t83 {
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0058, B:29:0x006d, B:31:0x0075, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0087 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.InterfaceC9576ze0 r7, defpackage.C9497zL1 r8, boolean r9, defpackage.InterfaceC4174fU r10) {
        /*
            boolean r0 = r10 instanceof defpackage.C0643Ge0
            if (r0 == 0) goto L13
            r0 = r10
            Ge0 r0 = (defpackage.C0643Ge0) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            Ge0 r0 = new Ge0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.U
            Ot r7 = r0.T
            AO1 r8 = r0.S
            ze0 r2 = r0.R
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L58
        L35:
            r7 = move-exception
            goto L92
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.U
            Ot r7 = r0.T
            AO1 r8 = r0.S
            ze0 r2 = r0.R
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L35
            goto L6d
        L4b:
            defpackage.Gg3.i(r10)
            boolean r10 = r7 instanceof defpackage.C8118uB2
            if (r10 != 0) goto Lad
            wD r10 = r8.R     // Catch: java.lang.Throwable -> L35
            Ot r10 = r10.iterator()     // Catch: java.lang.Throwable -> L35
        L58:
            r0.R = r7     // Catch: java.lang.Throwable -> L35
            r0.S = r8     // Catch: java.lang.Throwable -> L35
            r0.T = r10     // Catch: java.lang.Throwable -> L35
            r0.U = r9     // Catch: java.lang.Throwable -> L35
            r0.W = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L69
            return r1
        L69:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.R = r2     // Catch: java.lang.Throwable -> L35
            r0.S = r8     // Catch: java.lang.Throwable -> L35
            r0.T = r7     // Catch: java.lang.Throwable -> L35
            r0.U = r9     // Catch: java.lang.Throwable -> L35
            r0.W = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.p(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L8a:
            if (r9 == 0) goto L8f
            r8.g(r3)
        L8f:
            UG2 r7 = defpackage.UG2.a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9d:
            if (r3 != 0) goto La9
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La9:
            r8.g(r3)
        Lac:
            throw r10
        Lad:
            uB2 r7 = (defpackage.C8118uB2) r7
            java.lang.Throwable r7 = r7.O
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC7837t83.a(ze0, zL1, boolean, fU):java.lang.Object");
    }

    public static C3219bu1 b(String str) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        if (!AbstractC8011tn2.u(str, "data:", false)) {
            return null;
        }
        String string = AbstractC5868ln2.s0(str.substring(5)).toString();
        if (string.length() == 0 || string.equals("[DONE]")) {
            return null;
        }
        try {
            nu1 = new JSONObject(string);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("error");
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString = jSONObjectOptJSONObject2.optString("message");
            if (strOptString.length() == 0) {
                strOptString = AbstractC6494o8.j("error ", jSONObjectOptJSONObject2.optInt("code"));
            }
            return new C3219bu1(null, strOptString);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choices");
        JSONObject jSONObjectOptJSONObject3 = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optJSONObject("delta");
        if (jSONObjectOptJSONObject3 == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("audio");
        String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("data") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (strOptString2.length() == 0) {
            return null;
        }
        return new C3219bu1(strOptString2, null);
    }

    public static int c(C9632zr c9632zr, C2493Xz c2493Xz) {
        int i = c2493Xz.g ? 100 : 0;
        if (!c2493Xz.c().equals("(no label)")) {
            i += 50;
        }
        String str = c2493Xz.d;
        if (str != null) {
            i += 20;
        }
        if (c2493Xz.f) {
            i += 10;
        }
        int iF = c9632zr.f();
        C9632zr c9632zr2 = c2493Xz.e;
        if (iF > 0 && c9632zr2.e() > ((double) c9632zr.f()) * 0.8d) {
            i += 35;
        }
        if (!c2493Xz.h) {
            i -= 40;
        }
        if (c2493Xz.c().equals("(no label)") && str == null) {
            i -= 25;
        }
        return (c9632zr.c() <= 0 || ((double) c9632zr2.c()) <= ((double) c9632zr.c()) * 0.5d) ? i : i - 30;
    }

    public static String d(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Qg3.j(cCharAt)) {
                z = sb.length() > 0;
            } else {
                if (z) {
                    sb.append(' ');
                    z = false;
                }
                if (cCharAt == 8216 || cCharAt == 8217) {
                    sb.append('\'');
                } else if (cCharAt == 8220 || cCharAt == 8221) {
                    sb.append('\"');
                } else if (cCharAt != 8230) {
                    sb.append(Character.toLowerCase(cCharAt));
                } else {
                    sb.append("...");
                }
            }
        }
        return sb.toString();
    }

    public static List e(String str, ArrayList arrayList) {
        C9035xd0 c9035xd0F = Z42.f(new HE2(new C0554Fi(arrayList, 1), new C7419rb2(str, 9)), C2248Vp2.b0);
        C3878eN c3878eNB = B52.b(C2248Vp2.c0, C2248Vp2.d0, C2248Vp2.e0, C2248Vp2.f0, C2248Vp2.g0, C2248Vp2.h0);
        List listO = Z42.o(c9035xd0F);
        AbstractC7891tM.t(listO, c3878eNB);
        Iterator it = ((ArrayList) listO).iterator();
        if (!it.hasNext()) {
            return Q50.O;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        return arrayList2;
    }

    public static C7095qN2 f(int i, String str) {
        Object nu1;
        C7095qN2 c7095qN2;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            nu1 = AbstractC5868ln2.p0(120, strOptString);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str2 = (String) (nu1 instanceof NU1 ? "" : nu1);
        if (i == 401 || i == 403) {
            c7095qN2 = new C7095qN2(600000L, 1, AbstractC6494o8.j("http ", i));
        } else {
            if (i == 402) {
                return new C7095qN2(600000L, 2, AbstractC5868ln2.s0("credits: ".concat(str2)).toString());
            }
            if (i == 429) {
                return new C7095qN2(3, "rate limited");
            }
            if (i == 400 || i == 404) {
                c7095qN2 = new C7095qN2(5, AbstractC5868ln2.s0("http " + i + " " + str2).toString());
            } else if (i >= 500) {
                c7095qN2 = new C7095qN2(20000L, 6, AbstractC6494o8.j("http ", i));
            } else {
                c7095qN2 = new C7095qN2(5, AbstractC5868ln2.s0("http " + i + " " + str2).toString());
            }
        }
        return c7095qN2;
    }

    public static final BU0 g(I2 i2, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.c0(-1408504823);
        T03.o(i2, c7639sQ);
        Object objO = T03.o(interfaceC0139Bi0, c7639sQ);
        Object obj = (String) AbstractC6374ng3.d(new Object[0], null, C7792t.V, c7639sQ, 3072, 6);
        EQ eq = TP0.a;
        c7639sQ.c0(1418020823);
        R2 r2 = (R2) c7639sQ.l(TP0.a);
        if (r2 == null) {
            Object baseContext = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof R2) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            r2 = (R2) baseContext;
        }
        c7639sQ.r(false);
        if (r2 == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner".toString());
        }
        AbstractActivityC9503zN abstractActivityC9503zN = (AbstractActivityC9503zN) r2;
        c7639sQ.c0(-1672765924);
        Object objQ = c7639sQ.Q();
        Object obj2 = C6300nQ.a;
        if (objQ == obj2) {
            objQ = new J2();
            c7639sQ.l0(objQ);
        }
        J2 j2 = (J2) objQ;
        c7639sQ.r(false);
        c7639sQ.c0(-1672765850);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == obj2) {
            objQ2 = new BU0(j2);
            c7639sQ.l0(objQ2);
        }
        BU0 bu0 = (BU0) objQ2;
        c7639sQ.r(false);
        c7639sQ.c0(-1672765582);
        boolean zG = c7639sQ.g(j2);
        Object obj3 = abstractActivityC9503zN.W;
        boolean zG2 = c7639sQ.g(obj3) | zG | c7639sQ.g(obj) | c7639sQ.g(i2) | c7639sQ.g(objO);
        Object objQ3 = c7639sQ.Q();
        if (zG2 || objQ3 == obj2) {
            Object q2 = new Q2(j2, obj3, obj, i2, objO, 0);
            c7639sQ.l0(q2);
            objQ3 = q2;
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) objQ3;
        c7639sQ.r(false);
        boolean zG3 = c7639sQ.g(i2) | c7639sQ.g(obj) | c7639sQ.g(obj3);
        Object objQ4 = c7639sQ.Q();
        if (zG3 || objQ4 == obj2) {
            objQ4 = new C6991q00(interfaceC0139Bi1);
            c7639sQ.l0(objQ4);
        }
        c7639sQ.r(false);
        return bu0;
    }
}
