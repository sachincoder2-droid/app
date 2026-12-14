package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8392vD0 {
    public final List a;
    public final boolean b;

    public C8392vD0(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8392vD0)) {
            return false;
        }
        C8392vD0 c8392vD0 = (C8392vD0) obj;
        return AbstractC2894ag3.b(this.a, c8392vD0.a) && this.b == c8392vD0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Decoded(entries=" + this.a + ", healed=" + this.b + ")";
    }
}
