package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T42 {
    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static U42 a(String str) {
        for (U42 u42 : U42.values()) {
            if (AbstractC8011tn2.n(u42.name(), str)) {
                if (u42 == null) {
                    return U42.BALANCED;
                }
                return u42;
            }
        }
        u42 = null;
        if (u42 == null) {
            return U42.BALANCED;
        }
        return u42;
    }
}
