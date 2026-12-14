package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: tF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7866tF2 implements Serializable {
    public final Object O;
    public final Object P;
    public final Object Q;

    public C7866tF2(Object obj, Object obj2, Object obj3) {
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7866tF2)) {
            return false;
        }
        C7866tF2 c7866tF2 = (C7866tF2) obj;
        return AbstractC2894ag3.b(this.O, c7866tF2.O) && AbstractC2894ag3.b(this.P, c7866tF2.P) && AbstractC2894ag3.b(this.Q, c7866tF2.Q);
    }

    public final int hashCode() {
        Object obj = this.O;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.P;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.Q;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.O + ", " + this.P + ", " + this.Q + ')';
    }
}
