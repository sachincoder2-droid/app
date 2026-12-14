package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2017Tk {
    public static final C1799Rh1 b = new C1799Rh1(20);
    public static volatile C2017Tk c;
    public final SharedPreferences a;

    public C2017Tk(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("maya_whatsapp_autoreply", 0);
    }

    public static boolean b(C2017Tk c2017Tk, String str) throws JSONException {
        Object nu1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = c2017Tk.a;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return false;
        }
        try {
            String string = sharedPreferences.getString("support_noticed", "{}");
            if (string == null) {
                string = "";
            }
            nu1 = new JSONObject(string);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONObject();
        }
        JSONObject jSONObject = (JSONObject) nu1;
        long jOptLong = jSONObject.optLong(lowerCase, 0L);
        if (1 <= jOptLong && jOptLong <= jCurrentTimeMillis && jCurrentTimeMillis - jOptLong < 3600000) {
            return false;
        }
        jSONObject.put(lowerCase, jCurrentTimeMillis);
        if (jSONObject.length() > 80) {
            Iterator it = AbstractC6552oM.l0(AbstractC6552oM.k0(Z42.n(Z42.d(jSONObject.keys())), new C1913Sk(0, jSONObject)), jSONObject.length() - 80).iterator();
            while (it.hasNext()) {
                jSONObject.remove((String) it.next());
            }
        }
        sharedPreferences.edit().putString("support_noticed", jSONObject.toString()).apply();
        return true;
    }

    public static Set d(String str) {
        if (str == null) {
            str = "";
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList2);
    }

    public final Set a() {
        return d(this.a.getString("block", null));
    }

    public final C8264uk c(String str) {
        boolean zM = m();
        JSONObject jSONObjectOptJSONObject = l().optJSONObject(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
        return new C8264uk(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("at") : 0L, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("n") : 0, zM ? 0 : this.a.getInt("total_today", 0));
    }

    public final String e() {
        LQ1 lq1 = C0978Jk.a;
        String string = AbstractC5868ln2.s0(h()).toString();
        return (string.length() == 0 || C0978Jk.d(string).equals(C0978Jk.d("Politely say I am busy right now and will reply myself soon. Keep it short, warm and friendly. Reply in the same language they wrote in."))) ? "Understand what they wrote and answer it properly, using what you know about me. Keep it short, warm and natural, in the language they wrote in. If it needs my decision, or you are not sure, say I will reply myself soon." : string;
    }

    public final boolean f() {
        return this.a.getBoolean("enabled", false);
    }

    public final String g() {
        String str = null;
        String string = this.a.getString("fallback", null);
        if (string != null && (!AbstractC8011tn2.o(string))) {
            str = string;
        }
        return str == null ? "Abhi busy hoon, thodi der me reply karta hoon." : str;
    }

    public final String h() {
        String string = this.a.getString("instructions", null);
        return string == null ? "" : string;
    }

    public final List i() {
        Object nu1;
        try {
            String string = this.a.getString("log", "[]");
            if (string == null) {
                string = "";
            }
            nu1 = new JSONArray(string);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONArray();
        }
        JSONArray jSONArray = (JSONArray) nu1;
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = zb0O.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((TB0) it).a());
            C1705Qk c1705Qk = null;
            if (jSONObjectOptJSONObject != null) {
                long jOptLong = jSONObjectOptJSONObject.optLong("at");
                String strOptString = jSONObjectOptJSONObject.optString("chat");
                String strOptString2 = jSONObjectOptJSONObject.optString("in");
                String strOptString3 = jSONObjectOptJSONObject.optString("out");
                String strOptString4 = jSONObjectOptJSONObject.optString("skip");
                c1705Qk = new C1705Qk(jOptLong, strOptString, strOptString2, strOptString3, strOptString4.length() > 0 ? strOptString4 : null, jSONObjectOptJSONObject.optString("via"));
            }
            if (c1705Qk != null) {
                arrayList.add(c1705Qk);
            }
        }
        return AbstractC6552oM.k0(arrayList, new C8751wa(11));
    }

    public final void j(String str, String str2, String str3, String str4, String str5) throws JSONException {
        Object nu1;
        SharedPreferences sharedPreferences = this.a;
        try {
            String string = sharedPreferences.getString("log", "[]");
            if (string == null) {
                string = "";
            }
            nu1 = new JSONArray(string);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONArray();
        }
        JSONArray jSONArray = (JSONArray) nu1;
        JSONObject jSONObjectPut = new JSONObject().put("at", System.currentTimeMillis()).put("chat", AbstractC5868ln2.p0(60, str)).put("in", AbstractC5868ln2.p0(160, str2)).put("out", AbstractC5868ln2.p0(160, str3));
        if (str4 == null) {
            str4 = "";
        }
        jSONArray.put(jSONObjectPut.put("skip", str4).put("via", str5));
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int iMax = Math.max(0, jSONArray.length() - 60); iMax < length; iMax++) {
            jSONArray2.put(jSONArray.get(iMax));
        }
        sharedPreferences.edit().putString("log", jSONArray2.toString()).apply();
    }

    public final JSONObject l() {
        Object nu1;
        try {
            String string = this.a.getString("per_chat", "{}");
            if (string == null) {
                string = "";
            }
            nu1 = new JSONObject(string);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONObject();
        }
        return (JSONObject) nu1;
    }

    public final boolean m() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(6) + (calendar.get(1) * 1000);
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences.getInt("day", 0) == i) {
            return false;
        }
        sharedPreferences.edit().putInt("day", i).putInt("total_today", 0).putString("per_chat", "{}").apply();
        return true;
    }

    public final void n(String str) {
        this.a.edit().putString("instructions", AbstractC5868ln2.p0(1200, AbstractC5868ln2.s0(str).toString())).apply();
    }

    public final boolean o() {
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences.getBoolean("support_enabled", false) && sharedPreferences.getBoolean("support_granted", false);
    }

    public final EnumC1809Rk p() {
        EnumC1809Rk enumC1809Rk = null;
        String string = this.a.getString("volume", null);
        for (EnumC1809Rk enumC1809Rk2 : EnumC1809Rk.values()) {
            if (AbstractC2894ag3.b(enumC1809Rk2.O, string)) {
                enumC1809Rk = enumC1809Rk2;
                break;
            }
        }
        return enumC1809Rk == null ? EnumC1809Rk.R : enumC1809Rk;
    }
}
