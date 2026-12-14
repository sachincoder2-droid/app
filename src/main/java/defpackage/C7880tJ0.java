package defpackage;

import java.util.List;

/* JADX INFO: renamed from: tJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7880tJ0 {
    public final int a;
    public final C7612sJ0[] b;
    public final C8416vJ0 c;
    public final List d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public C7880tJ0(int i, C7612sJ0[] c7612sJ0Arr, C8416vJ0 c8416vJ0, List list, boolean z, int i2) {
        this.a = i;
        this.b = c7612sJ0Arr;
        this.c = c8416vJ0;
        this.d = list;
        this.e = z;
        this.f = i2;
        int iMax = 0;
        for (C7612sJ0 c7612sJ0 : c7612sJ0Arr) {
            iMax = Math.max(iMax, c7612sJ0.m);
        }
        this.g = iMax;
        int i3 = iMax + this.f;
        this.h = i3 >= 0 ? i3 : 0;
    }

    public final C7612sJ0[] a(int i, int i2, int i3) {
        C7612sJ0[] c7612sJ0Arr = this.b;
        int length = c7612sJ0Arr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            C7612sJ0 c7612sJ0 = c7612sJ0Arr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((C2338Wm0) this.d.get(i5)).a;
            int i9 = this.c.b[i6];
            int i10 = this.a;
            boolean z = this.e;
            c7612sJ0.h(i, i9, i2, i3, z ? i10 : i6, z ? i6 : i10);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return c7612sJ0Arr;
    }
}
