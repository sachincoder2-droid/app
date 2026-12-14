package defpackage;

import android.util.Pair;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: renamed from: ie0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5023ie0 implements BN1 {
    public static final HashSet a;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        Locale locale = Locale.US;
        hashSet.add(new Pair("sprd".toLowerCase(locale), "lemp".toLowerCase(locale)));
        hashSet.add(new Pair("sprd".toLowerCase(locale), "DM20C".toLowerCase(locale)));
    }
}
