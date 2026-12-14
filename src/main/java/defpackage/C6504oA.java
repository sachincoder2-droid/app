package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: oA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6504oA {
    public static final C0358Dl i = new C0358Dl(null, "camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final C0358Dl j = new C0358Dl(null, "camerax.core.captureConfig.jpegQuality", Integer.class);
    public static final C0358Dl k = new C0358Dl(null, "camerax.core.captureConfig.resolvedFrameRate", Range.class);
    public final List a;
    public final LQ b;
    public final int c;
    public final Range d;
    public final List e;
    public final boolean f;
    public final C2464Xr2 g;
    public final InterfaceC5909ly h;

    public C6504oA(ArrayList arrayList, C7239qv1 c7239qv1, int i2, Range range, ArrayList arrayList2, boolean z, C2464Xr2 c2464Xr2, InterfaceC5909ly interfaceC5909ly) {
        this.a = arrayList;
        this.b = c7239qv1;
        this.c = i2;
        this.d = range;
        this.e = Collections.unmodifiableList(arrayList2);
        this.f = z;
        this.g = c2464Xr2;
        this.h = interfaceC5909ly;
    }
}
