package defpackage;

/* JADX INFO: renamed from: eD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3840eD1 extends AbstractC4644hD1 {
    public final String e;

    public C3840eD1(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3840eD1) && AbstractC2894ag3.b(this.e, ((C3840eD1) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Named(query="), this.e, ")");
    }
}
