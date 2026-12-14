package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Mf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1271Mf1 {
    public static final List a = AbstractC6820pM.i(new C1168Lf1(0, "acknowledgement", "Enquiry acknowledgement", "Namaste {name} ji, {business} me enquiry karne ke liye dhanyavaad. {service} ke baare me aapka message mil gaya hai - hum jaldi hi aapse baat karenge. Koi sawaal ho to isi number pe message kar dijiye.", null, true, 17), new C1168Lf1(0, "follow_up", "Follow-up", "Namaste {name} ji, {business} se bol rahe hain. {service} ke liye aapne enquiry ki thi - kya aapko koi aur jaankari chahiye? Aap chahein to hum call pe 5 minute me sab samjha denge.", null, true, 17), new C1168Lf1(0, "quotation_follow_up", "Quotation follow-up", "Namaste {name} ji, {service} ka quotation humne bhej diya tha. Kya aapne dekh liya? Koi badlav ya sawaal ho to bataiye, hum turant update kar denge. - {business}", null, true, 17), new C1168Lf1(0, "appointment_reminder", "Appointment reminder", "Namaste {name} ji, yaad dilana tha - {business} me aapka appointment {when} ko hai. Agar time badalna ho to isi number pe bata dijiye.", null, true, 17), new C1168Lf1(0, "offer", "Offer message", "Namaste {name} ji, {business} me abhi {offer} chal raha hai. {service} ke liye aap is offer ka fayda le sakte hain. Details ke liye reply kijiye.", null, true, 17), new C1168Lf1(0, "review_request", "Review request", "Namaste {name} ji, {business} ko chunne ke liye dhanyavaad! Agar aapko hamari service achhi lagi ho to ek chhota sa Google review hamare liye bahut madadgaar hoga: {review_link}", null, true, 17), new C1168Lf1(0, "no_response", "Gentle last check-in", "Namaste {name} ji, {service} ke liye aapki enquiry ke baare me ek aakhri baar pooch rahe hain - agar abhi zaroorat nahi hai to koi baat nahi. Jab bhi zaroorat ho, {business} yahin hai.", null, true, 17));

    public static LinkedHashMap a(JK0 jk0, C5625ku c5625ku, Map map) {
        FU0 fu0 = new FU0();
        if (jk0 != null) {
            fu0.put("name", jk0.c);
            fu0.put("service", jk0.g);
            fu0.put("location", jk0.i);
            fu0.put("phone", jk0.d);
        }
        if (c5625ku != null) {
            fu0.put("business", c5625ku.b);
            fu0.put("business_phone", c5625ku.o);
            fu0.put("website", c5625ku.p);
            String str = (String) AbstractC6552oM.K(c5625ku.i);
            if (str != null) {
            }
            String str2 = jk0 != null ? jk0.i : null;
            if (str2 == null || AbstractC8011tn2.o(str2)) {
                fu0.put("location", c5625ku.d);
            }
        }
        fu0.putAll(map);
        FU0 fu0B = fu0.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : (GU0) fu0B.entrySet()) {
            if (!AbstractC8011tn2.o((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
