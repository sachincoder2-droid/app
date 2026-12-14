package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: z92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9449z92 extends AbstractC8032tt {
    public Shader a;
    public long b = 9205357640488583168L;

    @Override // defpackage.AbstractC8032tt
    public final void a(float f, long j, C0734Hb c0734Hb) {
        Shader shaderB = this.a;
        if (shaderB == null || !C2088Ub2.a(this.b, j)) {
            if (C2088Ub2.e(j)) {
                shaderB = null;
                this.a = null;
                this.b = 9205357640488583168L;
            } else {
                shaderB = b(j);
                this.a = shaderB;
                this.b = j;
            }
        }
        long jB = Qh3.b(((Paint) c0734Hb.b).getColor());
        long j2 = C8427vM.b;
        if (!C8427vM.c(jB, j2)) {
            c0734Hb.i(j2);
        }
        if (!AbstractC2894ag3.b((Shader) c0734Hb.c, shaderB)) {
            c0734Hb.m(shaderB);
        }
        if (((Paint) c0734Hb.b).getAlpha() / 255.0f == f) {
            return;
        }
        c0734Hb.g(f);
    }

    public abstract Shader b(long j);
}
