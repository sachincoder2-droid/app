package defpackage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class QQ1 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final LQ1 e;
    public static final LQ1 f;
    public static final LQ1 g;
    public static final LQ1 h;
    public static final LQ1 i;
    public static final LQ1 j;
    public static final LQ1 k;
    public static final LQ1 l;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        b = new LQ1("\\b\\d{1,2}\\s+(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)[a-z]*\\.?,?\\s+\\d{4}\\b|\\b\\d{1,2}[/.-]\\d{1,2}[/.-]\\d{2,4}\\b|\\b\\d{4}-\\d{2}-\\d{2}\\b", mq1);
        c = new LQ1("\\b(aaj|aj|today|tonight|aaj\\s?raat)\\b", mq1);
        d = new LQ1("\\b(kal|kl)\\b", mq1);
        e = new LQ1("\\b(parso|parson|parsoon)\\b", mq1);
        f = new LQ1("\\btomorrow\\b", mq1);
        g = new LQ1("\\byesterday\\b", mq1);
        h = new LQ1("\\b(abhi|filhaal|filhal|fil\\s?haal|currently|right\\s+now|aajkal|aaj\\s?kal|is\\s+waqt|these\\s+days|nowadays)\\b", mq1);
        i = new LQ1("\\b(agle\\s+hafte|next\\s+week|agle\\s+week)\\b", mq1);
        j = new LQ1("\\b(tha|thi|the|thay|gaya|gayi|gaye|gya|gyi|kiya|kia|kiye|hua|hui|huye|liya|liye|diya|diye|aaya|aayi|aya|mila|mili|dekha|dekhi|suna|was|were|went|did|had)\\b", mq1);
        k = new LQ1("\\b(hoga|hogi|honge|jana|jaana|jayega|jayegi|jaenge|jayenge|karna|karenge|karega|karegi|aana|aayega|aayegi|aaenge|dilana|milna|milega|will|shall|going\\s+to|plan)\\b", mq1);
        l = new LQ1("\\s*\\([^()]*\\b\\d{4}\\b[^()]*\\)\\s*$");
    }

    public static final PQ1 a(String str, String str2, LocalDate localDate, ZoneId zoneId) {
        return new PQ1(localDate.atStartOfDay(zoneId).toInstant().toEpochMilli(), AbstractC7055qD2.k(str, " (", str2, ")"));
    }

    public static PQ1 b(String str, String str2, LocalDate localDate, ZoneId zoneId) {
        return a(str, NK.g(str2, " = ", localDate.format(a)), localDate, zoneId);
    }
}
