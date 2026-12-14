package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Qt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1743Qt1 {
    public static final long[] a = {91136, 2939904, 91136, 2939904};
    public static final long[] b = {91136, 91136, 2939904, 2939904};

    public static JSONObject a() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", false);
        if (!AbstractC8011tn2.o("needs_permission")) {
            jSONObjectR.put("_reason", "needs_permission");
        }
        return jSONObjectR;
    }

    public static PU b(PU pu, PU pu2) {
        return pu2 == O50.O ? pu : (PU) pu2.C(pu, MP.j0);
    }
}
