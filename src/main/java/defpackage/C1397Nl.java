package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1397Nl {
    public final String a;
    public final List b;

    public C1397Nl(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1397Nl)) {
            return false;
        }
        C1397Nl c1397Nl = (C1397Nl) obj;
        return this.a.equals(c1397Nl.a) && this.b.equals(c1397Nl.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeartBeatResult{userAgent=");
        sb.append(this.a);
        sb.append(", usedDates=");
        return AbstractC3708dj.m(sb, this.b, "}");
    }
}
