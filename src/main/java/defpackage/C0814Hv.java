package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: renamed from: Hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0814Hv extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ ZoneId R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0814Hv(long j, ZoneId zoneId, int i) {
        super(1);
        this.P = i;
        this.Q = j;
        this.R = zoneId;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strF;
        String str;
        switch (this.P) {
            case 0:
                C0294Cv c0294Cv = (C0294Cv) obj;
                int i = c0294Cv.c;
                if (i == 1 || i == 2 || i == 7) {
                    long j = c0294Cv.e;
                    if (j <= 0) {
                        strF = "";
                    } else {
                        strF = j < 60 ? AbstractC2951au1.f(j, " ", "s") : AbstractC2951au1.f(j / 60, " ", " min");
                    }
                } else {
                    strF = "";
                }
                String str2 = c0294Cv.a;
                String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() <= 0) {
                    String str3 = c0294Cv.b;
                    String str4 = str3 != null ? str3 : "";
                    StringBuilder sb = new StringBuilder();
                    int length = str4.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        char cCharAt = str4.charAt(i2);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String string2 = sb.toString();
                    string = string2.length() < 3 ? "private number" : AbstractC6079mb1.e("unsaved number (last 4 digits ", AbstractC5868ln2.q0(4, string2), ")");
                }
                switch (i) {
                    case 1:
                    case 7:
                        str = "aayi thi (incoming)";
                        break;
                    case 2:
                        str = "ki thi (outgoing)";
                        break;
                    case 3:
                        str = "missed";
                        break;
                    case 4:
                        str = "voicemail";
                        break;
                    case 5:
                        str = "kaati thi (rejected)";
                        break;
                    case 6:
                        str = "blocked";
                        break;
                    default:
                        str = "call";
                        break;
                }
                Instant instantOfEpochMilli = Instant.ofEpochMilli(c0294Cv.d);
                ZoneId zoneId = this.R;
                ZonedDateTime zonedDateTimeAtZone = instantOfEpochMilli.atZone(zoneId);
                LocalDate localDate = Instant.ofEpochMilli(this.Q).atZone(zoneId).toLocalDate();
                Locale locale = Locale.ENGLISH;
                String str5 = zonedDateTimeAtZone.format(DateTimeFormatter.ofPattern("h:mm a", locale));
                LocalDate localDate2 = zonedDateTimeAtZone.toLocalDate();
                String strH = AbstractC2894ag3.b(localDate2, localDate) ? AbstractC1329Mu.h("aaj ", str5) : AbstractC2894ag3.b(localDate2, localDate.minusDays(1L)) ? AbstractC1329Mu.h("kal ", str5) : NK.g(zonedDateTimeAtZone.format(DateTimeFormatter.ofPattern("d MMM", locale)), " ", str5);
                StringBuilder sbC = AbstractC2868ab2.c(string, " - ", str, strF, " - ");
                sbC.append(strH);
                return sbC.toString();
            case 1:
                return AbstractC6111mh3.d((UY1) obj, this.Q, this.R);
            default:
                return AbstractC6111mh3.d((UY1) obj, this.Q, this.R);
        }
    }
}
