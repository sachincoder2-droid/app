package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: renamed from: zE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9469zE1 {
    public static final DateTimeFormatter a;
    public static final DateTimeFormatter b;

    static {
        Locale locale = Locale.ENGLISH;
        a = DateTimeFormatter.ofPattern("d MMMM", locale);
        b = DateTimeFormatter.ofPattern("H:mm", locale);
    }

    public static String a(EnumC6297nP0 enumC6297nP0, Bb3 bb3, ZoneId zoneId) {
        if (bb3 != null) {
            return b(bb3, zoneId);
        }
        if (enumC6297nP0 == EnumC6297nP0.c0) {
            return "Is kaam ki apni limit poori ho gayi, isliye ye kaam yahin ruk gaya. Baaki baat chalti rahegi.";
        }
        if (enumC6297nP0.c() || enumC6297nP0 == EnumC6297nP0.a0) {
            return "Agentic plan ke server me abhi dikkat hai, hamari taraf se - tumhe kuch nahi karna. Thodi der normal mode chalega.";
        }
        if (!enumC6297nP0.b() && enumC6297nP0 != EnumC6297nP0.f0) {
            enumC6297nP0 = null;
        }
        if (enumC6297nP0 != null) {
            return enumC6297nP0.a();
        }
        return null;
    }

    public static String b(Bb3 bb3, ZoneId zoneId) {
        String strK;
        boolean z = bb3 instanceof DE1;
        DateTimeFormatter dateTimeFormatter = b;
        if (z) {
            long j = ((DE1) bb3).b;
            String strJ = "raat 12 baje";
            if (j > 0) {
                ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zoneId);
                if (zonedDateTimeAtZone.getHour() != 0 || zonedDateTimeAtZone.getMinute() != 0) {
                    strJ = AbstractC3708dj.j(dateTimeFormatter.format(zonedDateTimeAtZone), " baje");
                }
            }
            return AbstractC6079mb1.e("Agentic plan ki aaj ki limit poori ho gayi. Ye ", strJ, " phir khul jayegi - tab tak normal mode chalega.");
        }
        boolean z2 = bb3 instanceof EE1;
        DateTimeFormatter dateTimeFormatter2 = a;
        if (z2) {
            long j2 = ((EE1) bb3).b;
            if (j2 <= 0) {
                strK = "agle hafte";
            } else {
                ZonedDateTime zonedDateTimeAtZone2 = Instant.ofEpochMilli(j2).atZone(zoneId);
                String strJ2 = AbstractC3708dj.j(dateTimeFormatter2.format(zonedDateTimeAtZone2), " ko");
                strK = (zonedDateTimeAtZone2.getHour() == 0 && zonedDateTimeAtZone2.getMinute() == 0) ? strJ2 : AbstractC7055qD2.k(strJ2, " ", dateTimeFormatter.format(zonedDateTimeAtZone2), " baje");
            }
            return AbstractC6079mb1.e("Agentic plan ki is hafte ki limit poori ho gayi. Ye ", strK, " phir khul jayegi - tab tak normal mode chalega.");
        }
        if (bb3.equals(AE1.e)) {
            return "Is licence pe Agentic plan active nahi hai. Ise hamari website ke dashboard se le sakte ho - tab tak normal mode chalega.";
        }
        if (bb3 instanceof CE1) {
            long j3 = ((CE1) bb3).b;
            return AbstractC3708dj.j(j3 > 0 ? AbstractC6079mb1.e("Tumhara Agentic plan ", dateTimeFormatter2.format(Instant.ofEpochMilli(j3).atZone(zoneId)), " ko khatam ho gaya. ") : "Tumhara Agentic plan khatam ho gaya hai. ", "hamari website ke dashboard pe renew kar lo - tab tak normal mode chalega.");
        }
        if (bb3.equals(AE1.h)) {
            return "Agentic plan abhi sirf testing me hai, is phone ke liye abhi khula nahi hai. Tab tak normal mode chalega.";
        }
        if (bb3 instanceof FE1) {
            return "Agentic plan ke liye is phone pe active licence chahiye, aur server ke hisaab se abhi nahi hai. Tab tak normal mode chalega.";
        }
        if (bb3 instanceof HE1) {
            return "Agentic plan band hai kyunki ye licence ya ye phone block kiya gaya hai. Support se baat karo - tab tak normal mode chalega.";
        }
        if (bb3.equals(AE1.g)) {
            return "Agentic plan abhi hamare server pe band hai - tumhare phone ya internet me koi dikkat nahi. Tab tak normal mode chalega.";
        }
        if (bb3 instanceof BE1) {
            return "Agentic plan ka server abhi busy hai. Thodi der me phir bolo.";
        }
        if (bb3 instanceof IE1) {
            return ((IE1) bb3).b == 1 ? "Agentic plan ka server abhi nahi mil raha. Internet dekh lo, phir bolo." : "Agentic plan ke server me abhi dikkat hai, hamari taraf se. Thodi der me phir bolo.";
        }
        if (bb3.equals(AE1.d)) {
            return "Phone ki date ya time galat lag rahi hai, isliye Agentic plan nahi khula. Settings me Date & time theek karo.";
        }
        if (bb3 instanceof GE1) {
            return "Agentic plan ke server ne abhi request nahi maani. Ek baar phir bolo.";
        }
        if (bb3.equals(AE1.f) ? true : bb3.equals(AE1.c)) {
            return null;
        }
        throw new C6288nN();
    }
}
