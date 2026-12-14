package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: aV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2842aV1 extends Hg3 {
    public final List b;

    public C2842aV1(ArrayList arrayList) {
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2842aV1) && AbstractC2894ag3.b(this.b, ((C2842aV1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Escalate(reasons="), this.b, ")");
    }
}
