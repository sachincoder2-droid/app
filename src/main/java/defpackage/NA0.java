package defpackage;

import android.graphics.Bitmap;
import android.media.Image;

/* JADX INFO: loaded from: classes2.dex */
public final class NA0 {
    public volatile Bitmap a;
    public volatile C2659Zo1 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public NA0(Bitmap bitmap) {
        Je3.h(bitmap);
        this.a = bitmap;
        this.c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        b(0);
        this.e = 0;
        this.f = -1;
    }

    public static void b(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        Je3.c("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
    }

    public final Image.Plane[] a() {
        if (this.b == null) {
            return null;
        }
        return ((Image) this.b.P).getPlanes();
    }

    public NA0(Image image, int i, int i2, int i3) {
        this.b = new C2659Zo1(image, 15);
        this.c = i;
        this.d = i2;
        b(i3);
        this.e = i3;
        this.f = 35;
    }
}
