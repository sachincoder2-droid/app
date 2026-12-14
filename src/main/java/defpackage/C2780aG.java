package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2780aG {
    public final C5850lj0 a;
    public final boolean b;
    public final List c;

    public C2780aG(C5850lj0 c5850lj0, boolean z, ArrayList arrayList) {
        this.a = c5850lj0;
        this.b = z;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2780aG)) {
            return false;
        }
        C2780aG c2780aG = (C2780aG) obj;
        return AbstractC2894ag3.b(this.a, c2780aG.a) && this.b == c2780aG.b && AbstractC2894ag3.b(this.c, c2780aG.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(game=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", played=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
