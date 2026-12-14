package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IR2 {
    public final boolean a;
    public final List b;

    public IR2(ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IR2)) {
            return false;
        }
        IR2 ir2 = (IR2) obj;
        return this.a == ir2.a && AbstractC2894ag3.b(this.b, ir2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Alert(stranger=" + this.a + ", names=" + this.b + ")";
    }
}
