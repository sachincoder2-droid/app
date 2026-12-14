package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: yQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9248yQ0 {
    public final Locale a;

    public C9248yQ0(Locale locale) {
        this.a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C9248yQ0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC2894ag3.b(this.a.toLanguageTag(), ((C9248yQ0) obj).a.toLanguageTag());
    }

    public final int hashCode() {
        return this.a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.a.toLanguageTag();
    }
}
