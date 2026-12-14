package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class SN1 {
    public static final LQ1 a = new LQ1("\"retryDelay\"\\s*:\\s*\"(\\d+(?:\\.\\d+)?)s\"");
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        b = new LQ1("(?:try again|retry)\\s*(?:in|after)?[^\\d]*?(?:(\\d+)m)?(\\d+(?:\\.\\d+)?)\\s*s\\b", mq1);
        c = new LQ1("limit:\\s*0\\b|\"quotaValue\"\\s*:\\s*\"0\"");
        d = new LQ1("limit:\\s*(\\d+)", mq1);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    public static RN1 a(String str, String str2) {
        Double dI;
        Long lValueOf;
        String string;
        Long lK;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        boolean zA = c.a(str2);
        boolean z = AbstractC5868ln2.x(lowerCase, "perday", false) || AbstractC5868ln2.x(lowerCase, "per day", false) || AbstractC5868ln2.x(lowerCase, "per_day", false) || AbstractC5868ln2.x(lowerCase, "daily", false);
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null || (lK = AbstractC7743sn2.k(string)) == null) {
            C6869pY0 c6869pY0B = LQ1.b(a, str2);
            lValueOf = (c6869pY0B == null || (dI = AbstractC7475rn2.i((String) ((C6333nY0) c6869pY0B.a()).get(1))) == null) ? null : Long.valueOf((long) (dI.doubleValue() * ((double) 1000)));
            if (lValueOf == null) {
                C6869pY0 c6869pY0B2 = LQ1.b(b, str2);
                if (c6869pY0B2 != null) {
                    Long lK2 = AbstractC7743sn2.k((String) ((C6333nY0) c6869pY0B2.a()).get(1));
                    long jLongValue = lK2 != null ? lK2.longValue() : 0L;
                    Double dI2 = AbstractC7475rn2.i((String) ((C6333nY0) c6869pY0B2.a()).get(2));
                    if (dI2 != null) {
                        lValueOf = Long.valueOf((jLongValue * 60000) + ((long) (dI2.doubleValue() * ((double) 1000))));
                    } else {
                        lValueOf = null;
                    }
                } else {
                    lValueOf = null;
                }
            }
        } else {
            lValueOf = Long.valueOf(lK.longValue() * 1000);
        }
        return new RN1(lValueOf != null ? Long.valueOf(AbstractC9316yf3.j(lValueOf.longValue(), 2000L, 900000L)) : null, z, zA);
    }
}
