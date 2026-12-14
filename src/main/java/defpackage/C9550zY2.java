package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: zY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9550zY2 {
    public final /* synthetic */ int a;

    public /* synthetic */ C9550zY2(int i) {
        this.a = i;
    }

    public static final void e(LW1 lw1, GA2 ga2) {
        if (!ga2.d() || Ma3.m(ga2.a.f, 3)) {
            return;
        }
        long j = ga2.c;
        lw1.w(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
    }

    public static void f(InterfaceC2990b30 interfaceC2990b30, NA2 na2, String str, long j, ZA2 za2) {
        GA2 ga2A = NA2.a(na2, new C0950Jd(6, str, null), za2, 1, true, Reader.READ_DONE, AbstractC5848li3.a(0, Math.round((float) Math.ceil(C2088Ub2.d(interfaceC2990b30.d()) - C1935Sp1.e(j))), 0, Math.round((float) Math.ceil(C2088Ub2.b(interfaceC2990b30.d()) - C1935Sp1.f(j)))), interfaceC2990b30.getLayoutDirection(), interfaceC2990b30, null, false, 1568);
        C7398rW2 c7398rW2H = interfaceC2990b30.H();
        long jC = c7398rW2H.C();
        c7398rW2H.t().o();
        try {
            LW1 lw1 = (LW1) c7398rW2H.P;
            lw1.M(C1935Sp1.e(j), C1935Sp1.f(j));
            e(lw1, ga2A);
            C7994tj1.h(ga2A.b, interfaceC2990b30.H().t(), 0L, null, null, null, 3, 30);
        } finally {
            AbstractC3708dj.p(c7398rW2H, jC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public static C9453zA1 g(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        IA1 ia1;
        List list;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        IA1 ia2 = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("jobs")) == null) {
            return null;
        }
        C9453zA1 c9453zA1 = new C9453zA1();
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject == null) {
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                String strOptString2 = jSONObjectOptJSONObject.optString("state");
                IA1[] ia1ArrValues = IA1.values();
                int length2 = ia1ArrValues.length;
                int i3 = i;
                while (true) {
                    if (i3 >= length2) {
                        ia1 = ia2;
                        break;
                    }
                    IA1 ia3 = ia1ArrValues[i3];
                    if (AbstractC2894ag3.b(ia3.O, strOptString2)) {
                        ia1 = ia3;
                        break;
                    }
                    i3++;
                }
                if (ia1 == null || AbstractC8011tn2.o(strOptString)) {
                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                } else {
                    LinkedHashMap linkedHashMap = c9453zA1.a;
                    String strOptString3 = jSONObjectOptJSONObject.optString("task");
                    int iOptInt = jSONObjectOptJSONObject.optInt("steps");
                    List listK = k(jSONObjectOptJSONObject.optJSONArray("last"));
                    long jOptLong = jSONObjectOptJSONObject.optLong("started");
                    long jOptLong2 = jSONObjectOptJSONObject.optLong("news");
                    long jOptLong3 = jSONObjectOptJSONObject.optLong("ended");
                    String strOptString4 = jSONObjectOptJSONObject.optString("text");
                    double dOptDouble = jSONObjectOptJSONObject.optDouble("took", 0.0d);
                    Double dValueOf = Double.valueOf(dOptDouble);
                    if (!(!Double.isNaN(dOptDouble))) {
                        dValueOf = null;
                    }
                    double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("told");
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("seqs");
                    if (jSONArrayOptJSONArray2 == null) {
                        list = Q50.O;
                    } else {
                        ZB0 zb0O = AbstractC9316yf3.o(i, jSONArrayOptJSONArray2.length());
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                        YB0 it = zb0O.iterator();
                        while (it.Q) {
                            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(it.a())));
                        }
                        list = arrayList;
                    }
                    linkedHashMap.put(strOptString, new C9185yA1(strOptString, strOptString3, ia1, iOptInt, listK, jOptLong, jOptLong2, jOptLong3, strOptString4, dDoubleValue, zOptBoolean, list, jSONObjectOptJSONObject.optBoolean("hidden"), jSONObjectOptJSONObject.optString("asked"), jSONObjectOptJSONObject.optString("pending_req")));
                }
            }
            i2++;
            c9453zA1 = c9453zA1;
            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            ia2 = null;
            i = 0;
        }
        C9453zA1 c9453zA2 = c9453zA1;
        Iterator it2 = k(jSONObject.optJSONArray("answered")).iterator();
        while (it2.hasNext()) {
            C9453zA1 c9453zA3 = c9453zA2;
            c9453zA3.b.add((String) it2.next());
            c9453zA2 = c9453zA3;
        }
        return c9453zA2;
    }

    public static boolean h(byte[] bArr) {
        int iMin = Math.min(bArr.length, 8000);
        for (int i = 0; i < iMin; i++) {
            if (bArr[i] == 0) {
                return false;
            }
        }
        return true;
    }

    public static String i(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(cCharAt);
                z = false;
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public static String j(byte[] bArr) {
        return AbstractC0450Ei.D(MessageDigest.getInstance("SHA-256").digest(bArr), "", null, null, C3169bi0.f0, 30);
    }

    public static List k(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            String strOptString = jSONArray.optString(it.a());
            if (!(!AbstractC8011tn2.o(strOptString))) {
                strOptString = null;
            }
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public InterfaceC2509Yd a(Context context, Looper looper, IN in, Object obj, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        switch (this.a) {
            case 0:
                in.getClass();
                Integer num = (Integer) in.g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", (Account) in.a);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C8754wa2(context, looper, in, bundle, interfaceC0259Cm0, interfaceC0363Dm0);
            case 1:
                AbstractC9355yo2.m(obj);
                throw null;
            default:
                return d(context, looper, in, obj, interfaceC0259Cm0, interfaceC0363Dm0);
        }
    }

    public InterfaceC2509Yd b(Context context, Looper looper, IN in, Object obj, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        switch (this.a) {
            case 2:
                return new C4465gZ2(context, looper, in, (C5904lw2) obj, interfaceC0259Cm0, interfaceC0363Dm0);
            case 3:
                return new C5803lZ2(context, looper, 308, in, interfaceC0259Cm0, interfaceC0363Dm0);
            default:
                return c(context, looper, in, obj, interfaceC0259Cm0, interfaceC0363Dm0);
        }
    }

    public final InterfaceC2509Yd c(Context context, Looper looper, IN in, Object obj, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public final InterfaceC2509Yd d(Context context, Looper looper, IN in, Object obj, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        return b(context, looper, in, obj, interfaceC0259Cm0, interfaceC0363Dm0);
    }
}
