package defpackage;

/* JADX INFO: renamed from: um2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8275um2 extends AbstractC8811wm2 {
    public final String a;

    public C8275um2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8275um2) && AbstractC2894ag3.b(this.a, ((C8275um2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Reasoner(note="), this.a, ")");
    }
}
