package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class XE2 implements WE2 {
    public final Set a;
    public final C0674Gm b;
    public final ZE2 c;

    public XE2(Set set, C0674Gm c0674Gm, ZE2 ze2) {
        this.a = set;
        this.b = c0674Gm;
        this.c = ze2;
    }

    public final YE2 a(String str, B60 b60, FE2 fe2) {
        Set set = this.a;
        if (set.contains(b60)) {
            return new YE2(this.b, str, b60, fe2, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", b60, set));
    }
}
