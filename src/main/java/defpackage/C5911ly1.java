package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: ly1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5911ly1 implements Serializable {
    public final Object O;
    public final Object P;

    public C5911ly1(Object obj, Object obj2) {
        this.O = obj;
        this.P = obj2;
    }

    public final Object a() {
        return this.O;
    }

    public final Object b() {
        return this.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5911ly1)) {
            return false;
        }
        C5911ly1 c5911ly1 = (C5911ly1) obj;
        return AbstractC2894ag3.b(this.O, c5911ly1.O) && AbstractC2894ag3.b(this.P, c5911ly1.P);
    }

    public final int hashCode() {
        Object obj = this.O;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.P;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.O + ", " + this.P + ')';
    }
}
