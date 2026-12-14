package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: vs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8567vs2 extends AbstractC0493Es2 {
    public final int b;

    public C8567vs2(int i) {
        super("other_cannot_".concat(AbstractC2951au1.k(i).toLowerCase(Locale.ROOT)));
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8567vs2) && this.b == ((C8567vs2) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        return "OtherCannotReceive(why=" + AbstractC2951au1.m(this.b) + ")";
    }
}
