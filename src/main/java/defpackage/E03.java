package defpackage;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class E03 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;

    static {
        int i = 7;
        a = new C2659Zo1("REMOVED_TASK", i);
        b = new C2659Zo1("CLOSED_EMPTY", i);
    }

    public static void a(String str, JSONObject jSONObject) throws JSONException {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject2 = (JSONObject) nu1;
        if (jSONObject2 == null) {
            return;
        }
        String strOptString = jSONObject2.optString("describe");
        if (!AbstractC8011tn2.o(strOptString)) {
            String strOptString2 = jSONObject.optString("description");
            if (!AbstractC5868ln2.x(strOptString2, AbstractC5868ln2.s0(strOptString).toString(), false)) {
                jSONObject.put("description", strOptString2.concat(strOptString));
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("properties");
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() <= 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("parameters");
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject().put("type", "OBJECT");
            jSONObject.put("parameters", jSONObjectOptJSONObject3);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("properties");
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
            jSONObjectOptJSONObject3.put("properties", jSONObjectOptJSONObject4);
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObjectOptJSONObject4.has(next) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(next)) != null) {
                jSONObjectOptJSONObject4.put(next, jSONObjectOptJSONObject);
            }
        }
    }

    public static AbstractC0133Bg2 b() {
        return (AbstractC0133Bg2) AbstractC0757Hg2.a.i();
    }

    public static AbstractC0133Bg2 c(AbstractC0133Bg2 abstractC0133Bg2) {
        if (abstractC0133Bg2 instanceof SE2) {
            SE2 se2 = (SE2) abstractC0133Bg2;
            if (se2.t == AbstractC8373v83.f()) {
                se2.r = null;
                return abstractC0133Bg2;
            }
        }
        if (abstractC0133Bg2 instanceof TE2) {
            TE2 te2 = (TE2) abstractC0133Bg2;
            if (te2.i == AbstractC8373v83.f()) {
                te2.h = null;
                return abstractC0133Bg2;
            }
        }
        AbstractC0133Bg2 abstractC0133Bg2H = AbstractC0757Hg2.h(abstractC0133Bg2, null, false);
        abstractC0133Bg2H.j();
        return abstractC0133Bg2H;
    }

    public static Object d(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        AbstractC0133Bg2 se2;
        if (interfaceC0139Bi0 == null) {
            return interfaceC0035Ai0.a();
        }
        AbstractC0133Bg2 abstractC0133Bg2 = (AbstractC0133Bg2) AbstractC0757Hg2.a.i();
        if (abstractC0133Bg2 instanceof SE2) {
            SE2 se3 = (SE2) abstractC0133Bg2;
            if (se3.t == AbstractC8373v83.f()) {
                InterfaceC0139Bi0 interfaceC0139Bi1 = se3.r;
                InterfaceC0139Bi0 interfaceC0139Bi2 = se3.s;
                try {
                    ((SE2) abstractC0133Bg2).r = AbstractC0757Hg2.l(interfaceC0139Bi0, interfaceC0139Bi1, true);
                    ((SE2) abstractC0133Bg2).s = AbstractC0757Hg2.b(null, interfaceC0139Bi2);
                    return interfaceC0035Ai0.a();
                } finally {
                    se3.r = interfaceC0139Bi1;
                    se3.s = interfaceC0139Bi2;
                }
            }
        }
        if (abstractC0133Bg2 == null || (abstractC0133Bg2 instanceof C5855lk1)) {
            se2 = new SE2(abstractC0133Bg2 instanceof C5855lk1 ? (C5855lk1) abstractC0133Bg2 : null, interfaceC0139Bi0, null, true, false);
        } else {
            if (interfaceC0139Bi0 == null) {
                return interfaceC0035Ai0.a();
            }
            se2 = abstractC0133Bg2.t(interfaceC0139Bi0);
        }
        try {
            AbstractC0133Bg2 abstractC0133Bg2J = se2.j();
            try {
                Object objA = interfaceC0035Ai0.a();
                AbstractC0133Bg2.p(abstractC0133Bg2J);
                se2.c();
                return objA;
            } catch (Throwable th) {
                AbstractC0133Bg2.p(abstractC0133Bg2J);
                throw th;
            }
        } catch (Throwable th2) {
            se2.c();
            throw th2;
        }
    }

    public static /* synthetic */ void e(C5930m21 c5930m21, String str, JSONObject jSONObject, boolean z, String str2, String str3, int i) {
        if ((i & 64) != 0) {
            str3 = null;
        }
        c5930m21.k(str, jSONObject, z, str2, 0L, false, str3);
    }

    public static void f(AbstractC0133Bg2 abstractC0133Bg2, AbstractC0133Bg2 abstractC0133Bg3, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (abstractC0133Bg2 != abstractC0133Bg3) {
            abstractC0133Bg3.getClass();
            AbstractC0133Bg2.p(abstractC0133Bg2);
            abstractC0133Bg3.c();
        } else if (abstractC0133Bg2 instanceof SE2) {
            ((SE2) abstractC0133Bg2).r = interfaceC0139Bi0;
        } else if (abstractC0133Bg2 instanceof TE2) {
            ((TE2) abstractC0133Bg2).h = interfaceC0139Bi0;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC0133Bg2).toString());
        }
    }
}
