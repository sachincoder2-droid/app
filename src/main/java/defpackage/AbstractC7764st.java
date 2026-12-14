package defpackage;

/* JADX INFO: renamed from: st, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7764st {
    public static final LQ1 a = new LQ1("\\([^)]*Android[^)]*\\)");

    public static boolean a(String str) {
        return str != null && (AbstractC8011tn2.u(str, "https://", true) || AbstractC8011tn2.u(str, "http://", true));
    }
}
