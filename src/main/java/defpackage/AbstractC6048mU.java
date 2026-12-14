package defpackage;

/* JADX INFO: renamed from: mU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6048mU {
    public static final LQ1 a;
    public static final LQ1 b;
    public static final LQ1 c;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("^\\s*[-*]?\\s*FACT\\s*:\\s*(.+)$", mq1);
        b = new LQ1("^\\s*[-*]?\\s*CARD\\s+([a-z_]+)\\s*[:=]\\s*(.+)$", mq1);
        c = new LQ1("^\\s*[-*]?\\s*SUMMARY\\s*:\\s*(.+)$", mq1);
    }
}
