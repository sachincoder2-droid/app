package defpackage;

import android.graphics.Shader;

/* JADX INFO: renamed from: Ei2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0453Ei2 extends AbstractC8032tt {
    public final long a;

    public C0453Ei2(long j) {
        this.a = j;
    }

    @Override // defpackage.AbstractC8032tt
    public final void a(float f, long j, C0734Hb c0734Hb) {
        c0734Hb.g(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = C8427vM.b(C8427vM.d(jB) * f, jB);
        }
        c0734Hb.i(jB);
        if (((Shader) c0734Hb.c) != null) {
            c0734Hb.m(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0453Ei2) {
            return C8427vM.c(this.a, ((C0453Ei2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C8427vM.i(this.a)) + ')';
    }
}
