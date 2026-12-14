package defpackage;

import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2280Vx2 {
    public static final Set a = B52.i("github.com", "objects.githubusercontent.com", "release-assets.githubusercontent.com", "github-releases.githubusercontent.com");

    public static C1448Nx2 a(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("assets")) == null) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("name"), "Termux.apk")) {
                String strOptString = jSONObjectOptJSONObject.optString("browser_download_url");
                String strB = b(strOptString);
                if (!(strB == null ? false : a.contains(strB))) {
                    return null;
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("url");
                if (AbstractC2894ag3.b(b(strOptString2), "api.github.com")) {
                    String strConcat = "/".concat(AbstractC5868ln2.h0(AbstractC5868ln2.X("https://", strOptString2), '/', ""));
                    if (AbstractC8011tn2.u(strConcat, "/repos/HunterisLive-1/Turmux-setup/releases/assets/", false)) {
                        String strX = AbstractC5868ln2.X("/repos/HunterisLive-1/Turmux-setup/releases/assets/", strConcat);
                        if (strX.length() > 0) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= strX.length()) {
                                    z = true;
                                    break;
                                }
                                if (!Character.isDigit(strX.charAt(i2))) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
                return new C1448Nx2(strOptString, jSONObjectOptJSONObject.optLong("size", 0L), z ? strOptString2 : null);
            }
        }
        return null;
    }

    public static String b(String str) {
        if (!AbstractC8011tn2.u(str, "https://", false)) {
            return null;
        }
        String strX = AbstractC5868ln2.X("https://", str);
        String strL0 = AbstractC5868ln2.l0(strX, '/', strX);
        String strL1 = AbstractC5868ln2.l0(strL0, '?', strL0);
        String strL2 = AbstractC5868ln2.l0(strL1, '#', strL1);
        if (AbstractC5868ln2.y(strL2, '@') || AbstractC5868ln2.y(strL2, ':')) {
            return null;
        }
        return strL2.toLowerCase(Locale.ROOT);
    }

    public static AbstractC2176Ux2 c(Integer num, int i, long j, long j2, String str) {
        if (num == null) {
            return new C1760Qx2(7);
        }
        if (num.intValue() == 8) {
            return (str == null || str.length() == 0) ? new C1760Qx2(3) : new C2072Tx2(str);
        }
        if (num.intValue() == 16) {
            return new C1760Qx2((i == 1006 || i == 1007) ? 4 : 3);
        }
        return new C1656Px2(AbstractC9316yf3.c(j, 0L), j2);
    }

    public static String d(AbstractC2176Ux2 abstractC2176Ux2) {
        if (abstractC2176Ux2.equals(C1864Rx2.b) ? true : abstractC2176Ux2.equals(C1864Rx2.a)) {
            return "Termux ka download shuru kar rahi hoon (~114 MB, owner ke GitHub release se). Abhi kuch install nahi hua — 'ho gaya' mat bolna.";
        }
        if (abstractC2176Ux2 instanceof C1656Px2) {
            C1656Px2 c1656Px2 = (C1656Px2) abstractC2176Ux2;
            long j = 1048576;
            long j2 = c1656Px2.a / j;
            long j3 = c1656Px2.b;
            StringBuilder sbL = AbstractC0094Ax.l("Termux download ho raha hai: ", j2, " MB", j3 > 0 ? AbstractC2951au1.f(j3 / j, " / ", " MB") : "");
            sbL.append(". Ho jaane pe Android ka installer khulega aur user ko sirf Install dabana hoga. Install hua ya nahi, wo main tabhi bataungi jab phone pe Termux sach me dikhe — abhi 'install ho gaya' MAT bolna. Thodi der baad yahi tool dobara chalao to bata dungi kahan tak pahuncha.");
            return sbL.toString();
        }
        if (abstractC2176Ux2 instanceof C2072Tx2) {
            return "Termux.apk download ho gaya (Download folder me). User ko bolo Maya app me Terminal page (ya Settings → Advanced → Permissions → Termux commands) pe Install dabaye — phir Android ke installer me Install. Abhi install NAHI hua hai.";
        }
        if (abstractC2176Ux2 instanceof C1968Sx2) {
            return "Android ka installer khul gaya hai — user ko bolo wahan Install dabaye. Installer pe kya hua wo mujhe Android nahi batata, isliye 'install ho gaya' tab tak MAT bolna jab tak ye tool khud na kahe.";
        }
        if (abstractC2176Ux2.equals(C1864Rx2.c)) {
            return "Termux phone pe install ho gaya — maine phone se check kiya. Ab user ek baar Termux kholke use chalu hone de; phir koi bhi Termux command chalao, permission ka popup apne aap aayega.";
        }
        if (!(abstractC2176Ux2 instanceof C1760Qx2)) {
            throw new C6288nN();
        }
        switch (AbstractC0094Ax.C(((C1760Qx2) abstractC2176Ux2).a)) {
            case 0:
                return "Termux ka download nahi hua: internet nahi mila. Internet chalu karke dobara bolo.";
            case 1:
                return "GitHub pe owner ke release me Termux.apk nahi mila, isliye download nahi hua. User F-Droid se Termux le sakta hai (f-droid.org/packages/com.termux) — Play Store wala nahi.";
            case 2:
                return "Termux ka download fail ho gaya (GitHub ke dono raaste try kiye). Thodi der baad dobara koshish karun? User haan bole to yahi tool dobara chalao. Ya user browser me github.com/HunterisLive-1/Turmux-setup/releases/latest kholke Termux.apk khud download kar le.";
            case 3:
                return "Termux ka download nahi hua: phone me jagah kam hai (~130 MB chahiye). Pehle kuch jagah khali karo.";
            case 4:
                return "Phone ka Download Manager band hai, isliye download shuru hi nahi hua. Settings → Apps me 'Download Manager' ko enable karna padega, ya F-Droid se Termux lo.";
            case 5:
                return "Download ho gaya par installer nahi khula. User Files app me Download folder kholke Termux.apk pe khud tap kare.";
            case 6:
                return "Termux ka download rok diya gaya (shayad notification se). Dobara chahiye to user bole, main phir se shuru kar dungi.";
            default:
                throw new C6288nN();
        }
    }
}
