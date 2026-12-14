package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Dl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0359Dl0 {
    public final C8537vl0 a;
    public final String b;

    public C0359Dl0(C8537vl0 c8537vl0, String str) {
        this.a = c8537vl0;
        this.b = str;
    }

    public static JSONArray a(C0359Dl0 c0359Dl0, String str, String str2) {
        c0359Dl0.getClass();
        return new JSONArray(b(c0359Dl0.a.c(str, "application/vnd.github+json"), str2));
    }

    public static String b(AbstractC4788hl0 abstractC4788hl0, String str) throws C0463El0 {
        if (abstractC4788hl0 instanceof C4520gl0) {
            return ((C4520gl0) abstractC4788hl0).a;
        }
        throw new C0463El0(c(abstractC4788hl0, str));
    }

    public static String c(AbstractC4788hl0 abstractC4788hl0, String str) {
        if (abstractC4788hl0 instanceof C4252fl0) {
            return C6536oI.w(str, 1, 0, null, null, null, 124);
        }
        if (abstractC4788hl0 instanceof C3984el0) {
            C3984el0 c3984el0 = (C3984el0) abstractC4788hl0;
            return C6536oI.w(str, C6536oI.B(c3984el0.b, c3984el0.a, c3984el0.c), c3984el0.a, c3984el0.b, c3984el0.d, c3984el0.e, 64);
        }
        if (abstractC4788hl0 instanceof C4520gl0) {
            return "";
        }
        throw new C6288nN();
    }

    public static JSONObject d(C0359Dl0 c0359Dl0, String str, String str2) {
        c0359Dl0.getClass();
        return new JSONObject(b(c0359Dl0.a.c(str, "application/vnd.github+json"), str2));
    }

    public static JSONObject e(C0359Dl0 c0359Dl0, String str) throws C0463El0 {
        Object nu1;
        AbstractC4788hl0 abstractC4788hl0C = c0359Dl0.a.c(str, "application/vnd.github+json");
        if (abstractC4788hl0C instanceof C4520gl0) {
            try {
                nu1 = new JSONObject(((C4520gl0) abstractC4788hl0C).a);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
        }
        if ((abstractC4788hl0C instanceof C3984el0) && ((C3984el0) abstractC4788hl0C).a == 404) {
            return null;
        }
        throw new C0463El0(c(abstractC4788hl0C, "wo file"));
    }

    public static String g(C0359Dl0 c0359Dl0, JSONObject jSONObject) {
        c0359Dl0.getClass();
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        return C0675Gm0.G(jSONObject.optString("repo"), c0359Dl0.b);
    }

    public static String h(C0359Dl0 c0359Dl0, String str, String str2) {
        return b(c0359Dl0.a.c(str, "application/vnd.github.raw"), str2);
    }

    public final JSONObject f(String str, String str2, JSONObject jSONObject) {
        return new JSONObject(b(this.a.g("POST", str, jSONObject.toString()), str2));
    }
}
