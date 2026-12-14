package defpackage;

import android.R;

/* JADX INFO: renamed from: ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8215ua {
    public static final void a(C2979b1 c2979b1, C6477o42 c6477o42) {
        if (V93.h(c6477o42)) {
            C8352v42 c8352v42 = AbstractC4871i42.a;
            C8352v42 c8352v43 = AbstractC4871i42.w;
            C5137j42 c5137j42 = c6477o42.d;
            I0 i0 = (I0) Mh3.c(c5137j42, c8352v43);
            if (i0 != null) {
                c2979b1.a(new V0(R.id.accessibilityActionPageUp, i0.a));
            }
            I0 i1 = (I0) Mh3.c(c5137j42, AbstractC4871i42.y);
            if (i1 != null) {
                c2979b1.a(new V0(R.id.accessibilityActionPageDown, i1.a));
            }
            I0 i2 = (I0) Mh3.c(c5137j42, AbstractC4871i42.x);
            if (i2 != null) {
                c2979b1.a(new V0(R.id.accessibilityActionPageLeft, i2.a));
            }
            I0 i3 = (I0) Mh3.c(c5137j42, AbstractC4871i42.z);
            if (i3 != null) {
                c2979b1.a(new V0(R.id.accessibilityActionPageRight, i3.a));
            }
        }
    }
}
