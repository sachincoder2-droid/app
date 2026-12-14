package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class TT2 {
    public static final List a;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = AbstractC6820pM.i(new LQ1("^reacted\\b", mq1), new LQ1("\\breacted to\\b", mq1), new LQ1("\\breacted\\s+\\S{1,4}\\s+to\\b", mq1), new LQ1("\\breact\\s+kiya\\b", mq1), new LQ1("\\bpratikriya\\s+di\\b", mq1));
    }
}
