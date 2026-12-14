package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: kT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5509kT0 {
    public final FT0 a;
    public final boolean b;
    public final List c;

    public C5509kT0(FT0 ft0, boolean z, ArrayList arrayList) {
        this.a = ft0;
        this.b = z;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5509kT0)) {
            return false;
        }
        C5509kT0 c5509kT0 = (C5509kT0) obj;
        return AbstractC2894ag3.b(this.a, c5509kT0.a) && this.b == c5509kT0.b && AbstractC2894ag3.b(this.c, c5509kT0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(state=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", played=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
