package defpackage;

/* JADX INFO: renamed from: c10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3247c10 extends AbstractC4318g10 {
    public final String c;

    public C3247c10(String str) {
        super(false, "nothing_to_do");
        this.c = str;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return NK.h(new StringBuilder("Badlav ke baad bhi '"), this.c, "' bilkul waisa hi nikla, isliye file nahi chhui. Boss se saaf poochho kya aur kahan badalna hai.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3247c10) && AbstractC2894ag3.b(this.c, ((C3247c10) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unchanged(fileName="), this.c, ")");
    }
}
