package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: Co1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0268Co1 {
    public final Bundle a;
    public IconCompat b;
    public final IS1[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final int h;
    public final CharSequence i;
    public final PendingIntent j;
    public final boolean k;

    public C0268Co1(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, IS1[] is1Arr, IS1[] is1Arr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.a;
            if ((i2 == -1 ? AbstractC2582Yv0.c(iconCompat.b) : i2) == 2) {
                this.h = iconCompat.b();
            }
        }
        this.i = C0892Io1.c(charSequence);
        this.j = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = is1Arr;
        this.d = z;
        this.f = i;
        this.e = z2;
        this.g = z3;
        this.k = z4;
    }
}
