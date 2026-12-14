package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BQ0 {
    public final EQ0 a;

    static {
        AQ0.a(new Locale[0]);
    }

    public BQ0(EQ0 eq0) {
        this.a = eq0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BQ0) {
            if (this.a.equals(((BQ0) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
