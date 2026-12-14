package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: fC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4105fC2 {
    public final String a;
    public final String b;
    public final String c;
    public final Set d;

    public C4105fC2(String str, String str2, String str3, Set set) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4105fC2)) {
            return false;
        }
        C4105fC2 c4105fC2 = (C4105fC2) obj;
        return AbstractC2894ag3.b(this.a, c4105fC2.a) && AbstractC2894ag3.b(this.b, c4105fC2.b) && AbstractC2894ag3.b(this.c, c4105fC2.c) && AbstractC2894ag3.b(this.d, c4105fC2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "Entry(name=" + this.a + ", description=" + this.b + ", params=" + this.c + ", tokens=" + this.d + ")";
    }
}
