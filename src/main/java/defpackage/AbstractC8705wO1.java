package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: wO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8705wO1 {
    public static final Set a = B52.i("haan", "han", "ha", "hmm", "hm", "ok", "okay", "okk", "theek", "thik", "accha", "acha", "achha", "ji", "nahi", "na", "no", "yes", "yeah", "bye", "thanks", "thank", "shukriya", "sahi", "hello", "hi", "oye", "suno", "bolo", "chalo", "done", "good", "nice", "wah", "waah");
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final LQ1 e;
    public static final LQ1 f;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        b = new LQ1("\\b(naukri|nokri|job|apply|application|resume|cv|biodata|interview|cover\\s+letter|linkedin|naukri\\.com|indeed)\\b", mq1);
        c = new LQ1("\\b(form|fill|bharo|bhar\\s+do|bhar\\s+de|register|registration|sign\\s?up|signup|admission|details\\s+(daalo|dalo|bharo|bhar)|kyc|apply)\\b", mq1);
        d = new LQ1("\\b(email|mail|letter|application|chitthi|patra|likho|likh\\s+do|likh\\s+de|draft|bio|introduction|intro)\\b", mq1);
        e = new LQ1("\\b(document|pdf|resume|cv|marksheet|certificate|file|agreement)\\b", mq1);
        f = new LQ1("\\b(yaad\\s+rakh\\w*|yad\\s+rakh\\w*|yaad\\s+kar\\s+lo|remember|save\\s+kar\\w*|rakh\\s+lo|rakh\\s+le|sambhal\\s+ke\\s+rakh\\w*|store\\s+kar\\w*|note\\s+kar\\s+l\\w*|memory\\s+me\\s+(daal|rakh|save)\\w*|keep\\s+(it|this))\\b", mq1);
    }

    public static String a(List list, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        return Z42.i(Z42.m(Z42.f(new C0554Fi(list, 1), new C2265Vu(13, interfaceC0139Bi1)), 5), "\n", new C2265Vu(14, interfaceC0139Bi0), 30);
    }

    public static String b(String str, Set set) {
        List list = WW2.a;
        return AbstractC5868ln2.p0(400, WW2.c(AbstractC5868ln2.s0(str).toString(), set));
    }
}
