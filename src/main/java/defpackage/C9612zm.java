package defpackage;

import java.util.List;

/* JADX INFO: renamed from: zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9612zm {
    public final C8555vp2 a;
    public final List b;

    public C9612zm(C8555vp2 c8555vp2, List list) {
        if (c8555vp2 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.a = c8555vp2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9612zm)) {
            return false;
        }
        C9612zm c9612zm = (C9612zm) obj;
        return this.a.equals(c9612zm.a) && this.b.equals(c9612zm.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{surfaceEdge=");
        sb.append(this.a);
        sb.append(", outConfigs=");
        return AbstractC3708dj.m(sb, this.b, "}");
    }
}
