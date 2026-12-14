package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: qB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C7047qB2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C7047qB2.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public G70[] a;

    public final void a(G70 g70) {
        g70.e((H70) this);
        G70[] g70Arr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (g70Arr == null) {
            g70Arr = new G70[4];
            this.a = g70Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= g70Arr.length) {
            g70Arr = (G70[]) Arrays.copyOf(g70Arr, atomicIntegerFieldUpdater.get(this) * 2);
            this.a = g70Arr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        g70Arr[i] = g70;
        g70.P = i;
        while (i > 0) {
            Object[] objArr = this.a;
            int i2 = (i - 1) / 2;
            if (objArr[i2].compareTo(objArr[i]) <= 0) {
                return;
            }
            c(i, i2);
            i = i2;
        }
    }

    public final G70 b(int i) {
        Object[] objArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            c(i, atomicIntegerFieldUpdater.get(this));
            int i2 = (i - 1) / 2;
            if (i <= 0 || objArr[i].compareTo(objArr[i2]) >= 0) {
                while (true) {
                    int i3 = i * 2;
                    int i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                    }
                    Object[] objArr2 = this.a;
                    int i5 = i3 + 2;
                    if (i5 >= atomicIntegerFieldUpdater.get(this) || objArr2[i5].compareTo(objArr2[i4]) >= 0) {
                        i5 = i4;
                    }
                    if (objArr2[i].compareTo(objArr2[i5]) <= 0) {
                        break;
                    }
                    c(i, i5);
                    i = i5;
                }
            } else {
                c(i, i2);
                while (i2 > 0) {
                    Object[] objArr3 = this.a;
                    int i6 = (i2 - 1) / 2;
                    if (objArr3[i6].compareTo(objArr3[i2]) <= 0) {
                        break;
                    }
                    c(i2, i6);
                    i2 = i6;
                }
            }
        }
        G70 g70 = objArr[atomicIntegerFieldUpdater.get(this)];
        g70.e(null);
        g70.P = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return g70;
    }

    public final void c(int i, int i2) {
        G70[] g70Arr = this.a;
        G70 g70 = g70Arr[i2];
        G70 g71 = g70Arr[i];
        g70Arr[i] = g70;
        g70Arr[i2] = g71;
        g70.P = i;
        g71.P = i2;
    }
}
