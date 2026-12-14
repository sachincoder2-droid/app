package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class I5 implements K5 {
    public final List a;
    public final String b;

    public I5(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I5)) {
            return false;
        }
        I5 i5 = (I5) obj;
        return AbstractC2894ag3.b(this.a, i5.a) && AbstractC2894ag3.b(this.b, i5.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Replanned(steps=" + this.a + ", note=" + this.b + ")";
    }
}
