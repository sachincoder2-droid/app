package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: renamed from: hF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4652hF1 implements InterfaceC4116fF1 {
    public static final C4652hF1 a = new C4652hF1();

    @Override // defpackage.InterfaceC4116fF1
    public final boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC4116fF1
    public final InterfaceC3848eF1 b(View view, boolean z, long j, float f, float f2, boolean z2, GY gy, float f3) {
        return new C4384gF1(new Magnifier(view));
    }
}
