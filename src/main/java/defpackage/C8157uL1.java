package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: uL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8157uL1 {
    public final C6956pr2 a;
    public final Rect b;
    public final int c;
    public final int d;
    public final Matrix e;
    public final TT1 f;
    public final String g;
    public final ArrayList h = new ArrayList();
    public final InterfaceFutureC7364rO0 i;

    public C8157uL1(C5700lA c5700lA, C6956pr2 c6956pr2, Rect rect, int i, int i2, Matrix matrix, TT1 tt1, C4031ex c4031ex) {
        this.a = c6956pr2;
        this.d = i2;
        this.c = i;
        this.b = rect;
        this.e = matrix;
        this.f = tt1;
        this.g = String.valueOf(c5700lA.hashCode());
        List<BA> list = c5700lA.a;
        Objects.requireNonNull(list);
        for (BA ba : list) {
            ArrayList arrayList = this.h;
            ba.getClass();
            arrayList.add(0);
        }
        this.i = c4031ex;
    }
}
