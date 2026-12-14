package defpackage;

import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public final class EQ0 {
    public final LocaleList a;

    public EQ0(Object obj) {
        this.a = (LocaleList) obj;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((EQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
