package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: renamed from: uU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8193uU1 {
    public final Resources a;
    public final Resources.Theme b;

    public C8193uU1(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8193uU1.class != obj.getClass()) {
            return false;
        }
        C8193uU1 c8193uU1 = (C8193uU1) obj;
        return this.a.equals(c8193uU1.a) && Objects.equals(this.b, c8193uU1.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
