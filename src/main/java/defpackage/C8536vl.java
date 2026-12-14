package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8536vl extends AbstractC9356yp {
    public final List a;

    public C8536vl(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC9356yp)) {
            return false;
        }
        return this.a.equals(((C8536vl) ((AbstractC9356yp) obj)).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("BatchedLogRequest{logRequests="), this.a, "}");
    }
}
