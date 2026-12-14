package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: uN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8165uN1 {
    public static final C8165uN1 a = new C8165uN1();

    public static JSONObject a(AbstractC7094qN1 abstractC7094qN1, String str, AbstractC0493Es2 abstractC0493Es2) throws JSONException {
        if (abstractC7094qN1 instanceof C6558oN1) {
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(b(abstractC0493Es2), "Quick Share screen pe aa gaya, '", str, "' usme taiyar hai. Boss ko bolo: list me paas wala phone chuno, phir doosre phone pe Accept karna hoga. File abhi gayi nahi hai, aur Quick Share pahunchne ki khabar nahi deta: 'bhej diya' mat kehna."), true);
        }
        if (abstractC7094qN1 instanceof C6826pN1) {
            C6826pN1 c6826pN1 = (C6826pN1) abstractC7094qN1;
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(b(abstractC0493Es2), Xa3.r("Quick Share", c6826pN1.a, c6826pN1.b), " Aaya ho to Boss list me paas wala phone chunein, doosre phone pe Accept karna hoga. File abhi gayi nahi hai, aur Quick Share pahunchne ki khabar nahi deta: 'bhej diya' mat kehna."), true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unverified");
            return jSONObjectR;
        }
        if (abstractC7094qN1 instanceof C6290nN1) {
            String strB = b(abstractC0493Es2);
            List list = AbstractC8280uo.a;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(strB, "Quick Share khul NAHI paya - do baar koshish ki, screen pe nahi aaya. '", str, "' nahi gayi. Boss ko sach batao: phone lock ho to unlock karein, ya Maya app kholke phir bolein. 'khol diya' mat bolna.", AbstractC8280uo.a(((C6290nN1) abstractC7094qN1).a)), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "blocked_by_os");
            return jSONObjectR2;
        }
        if (abstractC7094qN1.equals(C5486kN1.a)) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(b(abstractC0493Es2), "Quick Share nahi khola: Maya abhi background me hai aur ye phone background se screen kholne nahi deta. '", str, "' nahi gayi. Boss se kaho Maya app kholke phir bolein (ya Settings me Maya ki Accessibility on kar dein, phir ye seedha khulega)."), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "blocked_by_os");
            return jSONObjectR3;
        }
        if (abstractC7094qN1.equals(C5754lN1.a)) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", b(abstractC0493Es2).concat("Is phone me Quick Share nahi mila, isliye share ki list kholne bheji hai - screen pe dikhe to usme Nearby Share ya jo app chahiye wo chunein; na dikhe to Boss batayein. File abhi gayi nahi hai, aur Quick Share pahunchne ki khabar nahi deta: 'bhej diya' mat kehna."), true);
            if (AbstractC8011tn2.o("quickshare_missing")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "quickshare_missing");
            return jSONObjectR4;
        }
        if (!(abstractC7094qN1 instanceof C6022mN1)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(b(abstractC0493Es2), "Quick Share khul nahi paaya. '", str, "' nahi gayi. Boss se kaho app kholke phir bolen, ya WhatsApp se bhej do."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR5;
        }
        jSONObjectR5.put("_reason", "error");
        return jSONObjectR5;
    }

    public static String b(AbstractC0493Es2 abstractC0493Es2) {
        if (AbstractC2894ag3.b(abstractC0493Es2, C8299us2.b)) {
            return "Is phone me NFC nahi hai, isliye tap se nahi ho sakta. ";
        }
        if (AbstractC2894ag3.b(abstractC0493Es2, C5352js2.b)) {
            return "Ye phone Android 10 se purana hai, isliye tap se nahi ho sakta. ";
        }
        return AbstractC2894ag3.b(abstractC0493Es2, C9103xs2.b) ? "Is phone me Wi-Fi Direct nahi hai, isliye tap se nahi ho sakta. " : "";
    }
}
