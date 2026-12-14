package defpackage;

import android.content.res.Resources;

/* JADX INFO: renamed from: rz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7521rz0 {
    public final Resources.Theme a;
    public final int b;

    public C7521rz0(Resources.Theme theme, int i) {
        this.a = theme;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7521rz0)) {
            return false;
        }
        C7521rz0 c7521rz0 = (C7521rz0) obj;
        return AbstractC2894ag3.b(this.a, c7521rz0.a) && this.b == c7521rz0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.a);
        sb.append(", id=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
