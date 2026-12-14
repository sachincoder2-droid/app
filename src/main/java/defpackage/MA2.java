package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MA2 {
    public final C7192qj2 a;
    public final C7192qj2 b;
    public final C7192qj2 c;
    public final C7192qj2 d;

    public MA2(C7192qj2 c7192qj2, C7192qj2 c7192qj3, C7192qj2 c7192qj4, C7192qj2 c7192qj5) {
        this.a = c7192qj2;
        this.b = c7192qj3;
        this.c = c7192qj4;
        this.d = c7192qj5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MA2)) {
            return false;
        }
        MA2 ma2 = (MA2) obj;
        return AbstractC2894ag3.b(this.a, ma2.a) && AbstractC2894ag3.b(this.b, ma2.b) && AbstractC2894ag3.b(this.c, ma2.c) && AbstractC2894ag3.b(this.d, ma2.d);
    }

    public final int hashCode() {
        C7192qj2 c7192qj2 = this.a;
        int iHashCode = (c7192qj2 != null ? c7192qj2.hashCode() : 0) * 31;
        C7192qj2 c7192qj3 = this.b;
        int iHashCode2 = (iHashCode + (c7192qj3 != null ? c7192qj3.hashCode() : 0)) * 31;
        C7192qj2 c7192qj4 = this.c;
        int iHashCode3 = (iHashCode2 + (c7192qj4 != null ? c7192qj4.hashCode() : 0)) * 31;
        C7192qj2 c7192qj5 = this.d;
        return iHashCode3 + (c7192qj5 != null ? c7192qj5.hashCode() : 0);
    }
}
