package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface BN {
    default Object b(Class cls) {
        return h(C3345cN1.a(cls));
    }

    LM1 c(C3345cN1 c3345cN1);

    default Set e(C3345cN1 c3345cN1) {
        return (Set) c(c3345cN1).get();
    }

    default LM1 f(Class cls) {
        return g(C3345cN1.a(cls));
    }

    LM1 g(C3345cN1 c3345cN1);

    default Object h(C3345cN1 c3345cN1) {
        LM1 lm1G = g(c3345cN1);
        if (lm1G == null) {
            return null;
        }
        return lm1G.get();
    }
}
