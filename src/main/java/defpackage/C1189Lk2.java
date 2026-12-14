package defpackage;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* JADX INFO: renamed from: Lk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1189Lk2 {
    public final LinearGradient a;
    public final RadialGradient[] b;
    public final RadialGradient c;

    public C1189Lk2(C1085Kk2 c1085Kk2) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.a = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, c1085Kk2.a, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = new RadialGradient[4];
        for (int i = 0; i < 4; i++) {
            radialGradientArr[i] = a(c1085Kk2.b[i]);
        }
        this.b = radialGradientArr;
        this.c = a(c1085Kk2.c);
    }

    public static RadialGradient a(int i) {
        return new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i, D63.h(0.55f, i), D63.h(0.18f, i), 16777215 & i}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
    }
}
