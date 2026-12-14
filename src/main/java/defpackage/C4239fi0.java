package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4239fi0 extends Q93 {
    public final List a;

    public C4239fi0(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4239fi0) && AbstractC2894ag3.b(this.a, ((C4239fi0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Many(friends="), this.a, ")");
    }
}
