package defpackage;

/* JADX INFO: renamed from: gD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4376gD1 extends AbstractC4644hD1 {
    public final String e;

    public C4376gD1(String str) {
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4376gD1) && AbstractC2894ag3.b(this.e, ((C4376gD1) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("TermuxOnly(path="), this.e, ")");
    }
}
