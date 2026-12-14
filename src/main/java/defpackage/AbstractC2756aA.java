package defpackage;

/* JADX INFO: renamed from: aA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2756aA {
    public static final LQ1 a;
    public static final LQ1 b;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("(i'?m|i am) (just )?(a|an) (large )?(language|ai|text-based) ?(language )?model\\b|\\bas an? (ai|language model)\\b.{0,40}\\b(can'?t|cannot|can not|unable to) (help|assist|do)", mq1);
        b = new LQ1("((i'?m|i am) (just )?(a|an) (large )?(language|ai|text-based) ?(language )?model\\b|\\bas an? (ai|language model)\\b.{0,40}\\b(can'?t|cannot|can not|unable to) (help|assist|do))[^.!?\\n]*[.!?]?", mq1);
    }
}
