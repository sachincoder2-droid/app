package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class M9 {
    public static final List a;
    public static final LQ1 b;

    static {
        Set setSingleton = Collections.singleton(MQ1.IGNORE_CASE);
        a = AbstractC6820pM.i(new LQ1("\\bapks?\\b", setSingleton), new LQ1("\\bandroid\\s*(?:apps?|application|aap)\\b", setSingleton), new LQ1("\\bandroid\\s+(?:ka|ke\\s+liye|wala|wali|me|mein)\\s+(?:app|aap)\\b", setSingleton), new LQ1("\\b(?:phone|mobile)\\s+(?:ka|ke\\s+liye|ki|wala|wali|me|mein|pe|par)\\s+(?:app|aap)\\b", setSingleton), new LQ1("\\bmobile\\s+(?:app|aap)\\b", setSingleton), new LQ1("\\binstall\\s+(?:hone|ho\\s+jaane|karne)\\s+wal[aie]\\s+(?:app|aap)\\b", setSingleton));
        b = new LQ1("\\b(?:website|web\\s*site|web\\s*page|webpage|landing\\s*page|html|portfolio|python|script|bot|flask|django|node(?:\\.?js)?|bash|shell|scraper)\\b", setSingleton);
    }
}
